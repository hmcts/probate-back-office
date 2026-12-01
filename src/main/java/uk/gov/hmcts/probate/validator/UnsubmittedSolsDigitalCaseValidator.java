package uk.gov.hmcts.probate.validator;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import uk.gov.hmcts.probate.exception.BusinessValidationException;
import uk.gov.hmcts.probate.model.ccd.raw.request.CallbackRequest;
import uk.gov.hmcts.probate.model.ccd.raw.request.CaseData;
import uk.gov.hmcts.probate.model.ccd.raw.request.CaseDetails;

@Slf4j
@Component
public class UnsubmittedSolsDigitalCaseValidator {

    protected static final String USER_MESSAGE = "" +
            "Cannot use \"Payment Successful\" event as application has already been submitted. " +
            "Use \"Reactivate dormant case\" event.";

    public Boolean validate(CallbackRequest callbackRequest) {

        final CaseDetails details = callbackRequest.getCaseDetails();
        final Long id = details.getId();
        final String state = details.getState();

        final CaseData data = details.getData();
        final String submittedDate = data.getApplicationSubmittedDate();

        if (submittedDate != null) {
            final String errMsg = String.format(
                    "Case %d (%s) cannot use solicitor payment success event as applicationSubmissionDate: [%s]",
                    id,
                    state,
                    submittedDate);
            throw new BusinessValidationException(
                    USER_MESSAGE,
                    errMsg);
        }

        return true;
    }
}
