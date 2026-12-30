package uk.gov.hmcts.probate.service.payments;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uk.gov.hmcts.probate.model.ccd.EventId;
import uk.gov.hmcts.probate.model.ccd.raw.response.AuditEvent;
import uk.gov.hmcts.probate.security.SecurityUtils;
import uk.gov.hmcts.probate.service.ccd.AuditEventService;

import java.util.Set;

import static uk.gov.hmcts.probate.model.StateConstants.STATE_CASE_CREATED;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_CASE_PAYMENT_FAILED;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_CASE_PRINTED;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_DORMANT;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_PA_APP_CREATED;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_PENDING;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_SOL_ADMON_CREATED;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_SOL_APP_CREATED_DECEASED_DTLS;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_SOL_APP_CREATED_SOLICITOR_DTLS;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_SOL_APP_UPDATED;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_SOL_INTESTACY_CREATED;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_SOL_PROBATE_CREATED;

@Service
@RequiredArgsConstructor
public class PaymentTransitionResolver {

    private static final Set<String> DRAFT_STATES = Set.of(
            STATE_PENDING, STATE_CASE_PAYMENT_FAILED, STATE_PA_APP_CREATED,
            STATE_SOL_APP_CREATED_SOLICITOR_DTLS, STATE_SOL_APP_CREATED_DECEASED_DTLS,
            STATE_SOL_APP_UPDATED, STATE_SOL_PROBATE_CREATED, STATE_SOL_INTESTACY_CREATED,
            STATE_SOL_ADMON_CREATED);

    private final AuditEventService auditEventService;
    private final SecurityUtils securityUtils;

    public record Transition(String state, boolean initialSubmission, boolean clearEvidenceHandled) { }

    public Transition resolve(Long caseId, String currentState) {
        if (currentState == null || currentState.isBlank()) {
            throw new IllegalArgumentException("Missing current state for case " + caseId);
        }
        boolean dormant = STATE_DORMANT.equals(currentState);
        String effectiveState = dormant ? previousState(caseId) : currentState;
        if (STATE_CASE_CREATED.equals(effectiveState)) {
            return new Transition(STATE_CASE_PRINTED, true, false);
        }
        return new Transition(effectiveState, false, dormant || !DRAFT_STATES.contains(effectiveState));
    }

    private String previousState(Long caseId) {
        var security = securityUtils.getSecurityDTO();
        return auditEventService.getPreviousAuditEventOfByEventId(caseId.toString(), EventId.MAKE_CASE_DORMANT,
                        security.getAuthorisation(), security.getServiceAuthorisation())
                .map(AuditEvent::getStateId)
                .filter(state -> !state.isBlank() && !STATE_DORMANT.equals(state))
                .orElseThrow(() -> new IllegalStateException("Missing previous Dormant state for case " + caseId));
    }
}
