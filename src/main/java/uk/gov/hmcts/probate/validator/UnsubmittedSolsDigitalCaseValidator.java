package uk.gov.hmcts.probate.validator;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import uk.gov.hmcts.probate.exception.BusinessValidationException;
import uk.gov.hmcts.probate.model.ApplicationType;
import uk.gov.hmcts.probate.model.ccd.raw.request.CallbackRequest;
import uk.gov.hmcts.probate.model.ccd.raw.request.CaseData;
import uk.gov.hmcts.probate.model.ccd.raw.request.CaseDetails;

import static uk.gov.hmcts.probate.model.Constants.CHANNEL_CHOICE_BULKSCAN;
import static uk.gov.hmcts.probate.model.Constants.CHANNEL_CHOICE_DIGITAL;
import static uk.gov.hmcts.probate.model.Constants.CHANNEL_CHOICE_PAPERFORM;

@Slf4j
@Component
public class UnsubmittedSolsDigitalCaseValidator {

    protected static final String ALREADY_SUBMITTED_USER_MESSAGE =
            "Cannot use \"Payment Successful\" event as application has already been submitted. "
            + "Use \"Reactivate dormant case\" event.";

    protected static final String NOT_SOLS_DIGITAL_USER_MESSAGE =
            "This case is not a digital solicitor application so this \"Payment Successful\" event is inappropriate. "
            + "This case may be inappropriately in the \"Dormant\" state - if necessary raise an incident with the "
            + "probate technical team to investigate further";

    public Boolean validate(CallbackRequest callbackRequest) {

        final CaseDetails details = callbackRequest.getCaseDetails();
        final Long id = details.getId();
        final String state = details.getState();

        final CaseData data = details.getData();
        final String submittedDate = data.getApplicationSubmittedDate();

        if (StringUtils.isNotBlank(submittedDate)) {
            final String errMsg = String.format(
                    "Case %d (%s) cannot use solicitor payment success event as applicationSubmissionDate: [%s]",
                    id,
                    state,
                    submittedDate);
            log.warn(errMsg);
            throw new BusinessValidationException(ALREADY_SUBMITTED_USER_MESSAGE, errMsg);
        }

        final ApplicationType type = data.getApplicationType();
        final String channel = data.getChannelChoice();

        final boolean isSols = switch (type) {
            case SOLICITOR -> true;
            case PERSONAL -> false;
            default -> {
                log.warn("Case {} has unexpected value for application type [{}]", id, type);
                yield false;
            }
        };

        final boolean isDigital = switch (channel) {
            case CHANNEL_CHOICE_DIGITAL -> true;
            case CHANNEL_CHOICE_BULKSCAN -> false;
            case CHANNEL_CHOICE_PAPERFORM -> false;
            case null -> false;
            default -> {
                log.info("Case {} has unexpected value for channelChoice [{}]",
                        id,
                        channel);
                yield false;
            }
        };

        if (isSols && isDigital) {
            return true;
        }

        final String errMsg = String.format(
                "Case %d cannot use solicitor payment success event as one of isSols[%s] or isDigital[%s] is false",
                id,
                isSols,
                isDigital);
        log.warn(errMsg);
        throw new BusinessValidationException(NOT_SOLS_DIGITAL_USER_MESSAGE, errMsg);
    }
}
