package uk.gov.hmcts.probate.dmn.initiation;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.dmn.engine.DmnDecisionTableResult;
import org.camunda.bpm.dmn.engine.impl.DmnDecisionTableImpl;
import org.camunda.bpm.engine.variable.VariableMap;
import org.camunda.bpm.engine.variable.impl.VariableMapImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import uk.gov.hmcts.probate.DmnDecisionTableBaseUnitTest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.util.Collections.emptyList;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static uk.gov.hmcts.probate.DmnDecisionTable.WA_TASK_INITIATION_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.CamundaVerifier.resultsMatchUsingNameKey;

@Slf4j
public class CamundaTaskWaInitiationBaseTest extends DmnDecisionTableBaseUnitTest {

    @BeforeAll
    public static void initialization() {
        CURRENT_DMN_DECISION_TABLE = WA_TASK_INITIATION_PROBATE;
    }

    protected static final String defaultHandOffReasonId = "df3be732-2172-49da-80fe-cad8586e4928";
    protected static final String caseTypeVar = "caseType";
    protected static final String evidenceHandledVar = "evidenceHandled";
    protected static final String caseHandedOffToLegacySiteVar = "caseHandedOffToLegacySite";
    protected static final String boHandoffReasonListVar = "boHandoffReasonList";
    protected static final String deBonisNonHandOffReason = "DeBonisNon";
    protected static final String infectedBloodCompensationAuthorityHandOffReason = "IBCA";
    protected static final String doubleProbateHandOffReason = "DoubleProbate";
    protected static final String fiatWillHandOffReason = "FiatWill";
    protected static final String invalidHandOffReason = "OtherReason";
    protected static final String incapacityUnderRule35HandOffReason = "IncapacityRule35";
    protected static final String leadingFollowingGrantsHandOffReason = "LeadingFollowing Grants";
    protected static final String section116HandOffReason = "Section116";
    protected static final String powerOfAttorneyHandOffReason = "POA";
    protected static final String resealForeignGrantHandOffReason = "ResealForeignGrant";
    protected static final String infectedBloodInterimSchemeHandOffReason = "IBIS";
    protected static final String lostWillOrCodicilHandOffReason = "LostWill";
    protected static final String witnessInterviewHandOffReason = "WitnessInterview";
    protected static final String createTaskVar = "createTask";
    protected static final String horizonSchemeCasePrintedHandOffReason = "HorizonScheme";
    protected static final String literaryEstateHandOffReason = "LiteraryEstate";
    protected static final String minorityInterestHandOffReason = "MinorityInterest";
    protected static final String willOrCodicilToBeNotatedHandOffReason = "WillCodicilNotated";
    protected static final String rectifyWillOrCodicilHandOffReason = "RectifyWillCodicil";
    protected static final String windrushSchemeHandOffReason = "WindrushScheme";
    protected static final String fiatWillCasePrintedHandOffReason = "FiatWill";
    protected static final String foreignDomicileCasePrintedHandOffReason = "ForeignDomicile";
    protected static final String trustCorporationHandOffReason = "TrustCorporation";
    protected static final String foreignDomicileHandOffReason = "ForeignDomicile";
    protected static final String proveForeignWillHandOffReason = "ForeignWill";
    protected static final String escalationReasonVar = "registrarEscalateReason";
    protected static final String examineProveForeignWill = "ForeignWill";
    protected static final String waHandoffReasonListVar = "waHandoffReasonList";

    protected static Map<String, Map<String, Object>> additionalData(boolean evidenceHandled,
                                                                     String caseType,
                                                                     boolean caseHandedOffToLegacySite,
                                                                     List<Map<String,Object>> boHandoffReasonList,
                                                                     boolean createTask) {
        return additionalData(evidenceHandled, caseType, caseHandedOffToLegacySite, boHandoffReasonList, createTask,
                "", emptyList());
    }

    protected static Map<String, Map<String, Object>> additionalData(boolean evidenceHandled,
                                                                     String caseType,
                                                                     boolean caseHandedOffToLegacySite,
                                                                     List<Map<String,Object>> boHandoffReasonList,
                                                                     boolean createTask,
                                                                     String escalationReason) {
        return additionalData(evidenceHandled, caseType, caseHandedOffToLegacySite, boHandoffReasonList, createTask,
                escalationReason, emptyList());
    }

    protected static Map<String, Map<String, Object>> additionalData(boolean evidenceHandled,
                                                                     String caseType,
                                                                     boolean caseHandedOffToLegacySite,
                                                                     List<Map<String,Object>> boHandoffReasonList,
                                                                     boolean createTask,
                                                                     List<Map<String,Object>> waHandoffReasonList) {
        return additionalData(evidenceHandled, caseType, caseHandedOffToLegacySite, boHandoffReasonList, createTask,
                "", waHandoffReasonList);
    }


    protected static Map<String, Map<String, Object>> additionalData(boolean evidenceHandled,
                                                                     String caseType,
                                                                     boolean caseHandedOffToLegacySite,
                                                                     List<Map<String,Object>> boHandoffReasonList) {
        return additionalData(evidenceHandled, caseType, caseHandedOffToLegacySite, boHandoffReasonList, false,
                "",emptyList());
    }

    protected static Map<String, Map<String, Object>> additionalData(boolean evidenceHandled,
                                                                     String caseType,
                                                                     boolean caseHandedOffToLegacySite,
                                                                     List<Map<String,Object>> boHandoffReasonList,
                                                                     boolean createTask,
                                                                     String escalationReason,
                                                                     List<Map<String,Object>> waHandoffReasonList) {
        return Map.of(
                "Data", Map.of(
                        evidenceHandledVar, evidenceHandled,
                        caseTypeVar, caseType,
                        caseHandedOffToLegacySiteVar, caseHandedOffToLegacySite,
                        boHandoffReasonListVar, boHandoffReasonList,
                        createTaskVar, createTask,
                        escalationReasonVar, escalationReason,
                        waHandoffReasonListVar, waHandoffReasonList
                )
        );
    }

    protected static Map<String, Map<String, Object>> additionalDataEvidenceHandledBlank(
            String caseType,
            boolean caseHandedOffToLegacySite,
            List<Map<String,Object>> boHandoffReasonList,
            boolean createTask) {
        Map<String, Object> data = new HashMap<>();
        data.put(caseTypeVar, caseType);
        data.put(caseHandedOffToLegacySiteVar, caseHandedOffToLegacySite);
        data.put(boHandoffReasonListVar, boHandoffReasonList);
        data.put(createTaskVar, createTask);
        data.put(escalationReasonVar, "");
        data.put(waHandoffReasonListVar, emptyList());
        return Map.of("Data", data);
    }

    protected static Map<String, Map<String, Object>> additionalDataNoHandOffList() {
        return Map.of(
                "Data", Map.of(
                        evidenceHandledVar, false,
                        caseTypeVar, "",
                        caseHandedOffToLegacySiteVar, true
                )
        );
    }

    protected static Map<String, Map<String, Object>> additionalDataEvidenceHandledBlank(
            String caseType,
            boolean caseHandedOffToLegacySite,
            List<Map<String,Object>> boHandoffReasonList,
            boolean createTask) {
        Map<String, Object> data = new HashMap<>();
        data.put(caseTypeVar, caseType);
        data.put(caseHandedOffToLegacySiteVar, caseHandedOffToLegacySite);
        data.put(boHandoffReasonListVar, boHandoffReasonList);
        data.put(createTaskVar, createTask);
        data.put(escalationReasonVar, "");
        return Map.of("Data", data);
    }

    protected static List<Map<String,Object>> handOffReasonListWithHandOffReason(String handOffReason) {
        return List.of(
                Map.of(
                        "id", defaultHandOffReasonId,
                        "value", Map.of("caseHandoffReason", handOffReason)
                )
        );
    }

    @Test
    void if_this_test_fails_needs_updating_with_your_changes() {
        //The purpose of this test is to prevent adding new rows without being tested
        DmnDecisionTableImpl logic = (DmnDecisionTableImpl) decision.getDecisionLogic();
        assertThat(logic.getInputs().size(), is(11));
        assertThat(logic.getOutputs().size(), is(4));
        assertThat(logic.getRules().size(), is(159));
    }

    @ParameterizedTest(name = "event id: {0} post event state: {1} additionalData: {2} expectation: {3}")
    @ArgumentsSource(CamundaTaskWaInitiationProbateTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationAdmonTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationDeBonisNonTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationIntestacyTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationAdCollingendaTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationDoubleProbateTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationFiatWillTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationIncapacityUnderRule35TestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationInfectedBloodTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationLeadingOrFollowingGrantTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationRectifyWillOrCodicilTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationCodicilMisRecitalTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationInfectedBloodInterimSchemeTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationWindrushTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationSection116TestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationPowerOfAttorneyTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationResealForeignGrantTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationLostWillOrCodicilTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationHorizonSchemePrintedTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationInfectedBloodCompensationAuthorityTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationLiteraryEstateTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationMinorityInterestTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationRectifyQaCaseTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationWillOrCodicilToBeNotatedTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationWitnessInterviewTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationFiatWillCasePrintedTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationForeignDomicileBoReadyToIssueTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationIncapacityUnderRule35CasePrintedTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationTrustCorporationTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationForeignDomicileTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationProveForeignWillTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationReviewSmeReferralTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationResolveRegistrarEscalationReferralsTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationResolveRegistrarEscalationOrdersTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationProveForeignWillPrintedTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationExamineSmeReferralTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationReviewRegistrarDecisionTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationRedeclarationTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationResolveCaseStoppedTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationReviewQaCaseIntestacyTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationReviewQaCaseAdmonTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationReviewQaCaseProbateTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationReviewQaCaseAdColligendaBonaTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationResolveRedeclarationTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationChangeStateCaseMatchingIssueGrantTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationChangeStateReviewQaCaseTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationEvidenceHandledPresentTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationProveForeignWillEvidenceHandledTestProvider.class)
    @ArgumentsSource(CamundaTaskWaInitiationForeignDomicileEvidenceHandledTestProvider.class)
    void given_multiple_event_ids_should_evaluate_dmn_for_probate_scenarios(String eventId,
                                                                            String postEventState,
                                                                            Map<String, Object> additionalData,
                                                                            List<Map<String, Object>> expectation) {
        log.info(
                "event id: {}, post event state: {}, additionalData: {}, expectation: {}",
                eventId, postEventState, additionalData, expectation);

        VariableMap inputVariables = new VariableMapImpl();
        inputVariables.putValue("eventId", eventId);
        inputVariables.putValue("postEventState", postEventState);
        if (additionalData != null) {
            inputVariables.putValue("additionalData", additionalData);
        }
        DmnDecisionTableResult dmnDecisionTableResult = evaluateDmnTable(inputVariables);
        resultsMatchUsingNameKey(dmnDecisionTableResult.getResultList(), expectation);
    }
}