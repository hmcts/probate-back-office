package uk.gov.hmcts.probate.service.payments;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import uk.gov.hmcts.probate.model.ccd.EventId;
import uk.gov.hmcts.probate.model.ccd.raw.response.AuditEvent;
import uk.gov.hmcts.probate.security.SecurityDTO;
import uk.gov.hmcts.probate.security.SecurityUtils;
import uk.gov.hmcts.probate.service.ccd.AuditEventService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class PaymentTransitionResolverTest {
    private final AuditEventService audit = mock(AuditEventService.class);
    private final SecurityUtils security = mock(SecurityUtils.class);
    private final PaymentTransitionResolver resolver = new PaymentTransitionResolver(audit, security);

    @ParameterizedTest
    @CsvSource({
        "CaseCreated,CasePrinted,true,false",
        "Pending,Pending,false,false",
        "CasePaymentFailed,CasePaymentFailed,false,false",
        "PAAppCreated,PAAppCreated,false,false",
        "SolAppCreatedSolicitorDtls,SolAppCreatedSolicitorDtls,false,false",
        "SolAppCreatedDeceasedDtls,SolAppCreatedDeceasedDtls,false,false",
        "SolAppUpdated,SolAppUpdated,false,false",
        "SolProbateCreated,SolProbateCreated,false,false",
        "SolIntestacyCreated,SolIntestacyCreated,false,false",
        "SolAdmonCreated,SolAdmonCreated,false,false",
        "CasePrinted,CasePrinted,false,true",
        "BOCaseMatchingExamining,BOCaseMatchingExamining,false,true",
        "BOCaseStopped,BOCaseStopped,false,true",
        "BOGrantIssued,BOGrantIssued,false,true"
    })
    void resolvesActiveState(String current, String expected, boolean initial, boolean clear) {
        assertEquals(new PaymentTransitionResolver.Transition(expected, initial, clear),
                resolver.resolve(1L, current));
        verifyNoInteractions(audit, security);
    }

    @ParameterizedTest
    @CsvSource({
        "CaseCreated,CasePrinted,true,false",
        "SolAppUpdated,SolAppUpdated,false,true",
        "CasePrinted,CasePrinted,false,true",
        "BOCaseMatchingExamining,BOCaseMatchingExamining,false,true",
        "BOCaseStopped,BOCaseStopped,false,true"
    })
    void restoresDormantState(String previous, String expected, boolean initial, boolean clear) {
        stubHistory(Optional.of(AuditEvent.builder().stateId(previous).build()));
        assertEquals(new PaymentTransitionResolver.Transition(expected, initial, clear),
                resolver.resolve(1L, "Dormant"));
    }

    @Test
    void rejectsMissingDormantHistory() {
        stubHistory(Optional.empty());
        assertThrows(IllegalStateException.class, () -> resolver.resolve(1L, "Dormant"));
    }

    private void stubHistory(Optional<AuditEvent> event) {
        when(security.getSecurityDTO()).thenReturn(SecurityDTO.builder()
                .authorisation("user").serviceAuthorisation("service").build());
        when(audit.getPreviousAuditEventOfByEventId("1", EventId.MAKE_CASE_DORMANT, "user", "service"))
                .thenReturn(event);
    }
}
