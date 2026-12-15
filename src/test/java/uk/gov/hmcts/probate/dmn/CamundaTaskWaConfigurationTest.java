package uk.gov.hmcts.probate.dmn;

import org.camunda.bpm.dmn.engine.DmnDecisionTableResult;
import org.camunda.bpm.dmn.engine.impl.DmnDecisionTableImpl;
import org.camunda.bpm.engine.variable.VariableMap;
import org.camunda.bpm.engine.variable.impl.VariableMapImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import uk.gov.hmcts.probate.DmnDecisionTableBaseUnitTest;
import uk.gov.hmcts.probate.dmnutils.CaseDataBuilder;
import uk.gov.hmcts.probate.dmnutils.ConfigurationExpectationBuilder;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Stream;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static uk.gov.hmcts.probate.DmnDecisionTable.WA_TASK_CONFIGURATION_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.CamundaVerifier.resultsMatchUsingNameKey;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_AMEND_CASE_DETAILS_FOR_AWAITING_DOCUMENTATION_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_MATCHING_ISSUE_GRANT_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_QA_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_STOPPED_AWAIT_REDEC_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_STOPPED_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_WORKER_ESCALATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_REDEC_NOTIFICATION_SENT_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_REGISTRAR_ESCALATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_SELECT_FOR_QA_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CASE_PRINTED_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DEFAULT_ASSIGNEE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_CODICIL_MIS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_CODICIL_MIS_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DE_BONIS_NON;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DE_BONIS_NON_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_ADMON;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_INTESTACY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DOUBLE_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DOUBLE_PROBATE_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FIAT_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FIAT_WILL_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_DOMICILE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_WILL_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_HORIZON_SCHEME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_HORIZON_SCHEME_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBCA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBCA_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBIS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBIS_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_INCAPACITY_RULE_35;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LEADING_FOLLOWING_GRANTS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LITERARY_ESTATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LITERARY_ESTATE_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LOST_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LOST_WILL_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_MINORITY_INTEREST;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_MINORITY_INTEREST_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_POA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_POA_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RECTIFY_WILL_CODICIL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RESEAL_FOREIGN_GRANT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_SECTION_116;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_SECTION_116_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_SME_REFERRAL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_TRUST_CORPORATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_TRUST_CORPORATION_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WILL_CODICIL_NOTATED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WINDRUSH_SCHEME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WITNESS_INTERVIEW;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.HANDLE_EVIDENCE_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.READY_TO_ISSUE_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RECTIFY_QA_CASE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REDECLARATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REFERENCE_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REDECLARATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REGISTRAR_ESCALATION_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REGISTRAR_ESCALATION_ORDERS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REGISTRAR_ESCALATION_REFERRALS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_STOPPED_CASE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_ADMON;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_AD_COLLIGENDA_BONA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_INTESTACY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_REGISTRAR_DECISION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_REGISTRAR_DECISION_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SPECIFIC_ACCESS_REQUEST_ADMIN;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SPECIFIC_ACCESS_REQUEST_CTSC;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SPECIFIC_ACCESS_REQUEST_JUDICIARY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SPECIFIC_ACCESS_REQUEST_LEGAL_OPS;

class CamundaTaskWaConfigurationTest extends DmnDecisionTableBaseUnitTest {

    private static final String taskId = UUID.randomUUID().toString();
    private static final String roleAssignmentId = UUID.randomUUID().toString();

    @BeforeAll
    public static void initialization() {
        CURRENT_DMN_DECISION_TABLE = WA_TASK_CONFIGURATION_PROBATE;
    }

    static Stream<Arguments> scenarioProvider() {
        return Stream.of(
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_PROBATE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_PROBATE,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_PROBATE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_PROBATE,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_PROBATE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent()
                                .build(),
                        BO_AMEND_CASE_DETAILS_FOR_AWAITING_DOCUMENTATION_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_PROBATE,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_ADMON,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_INTESTACY,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DE_BONIS_NON,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(READY_TO_ISSUE_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                          Map.of("state", READY_TO_ISSUE_STATE, "taskType", EXAMINE_DE_BONIS_NON)).build()
                ),
                Arguments.of(
                    EXAMINE_FIAT_WILL,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent()
                            .build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_FIAT_WILL, "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_IBCA,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent()
                            .build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_IBCA,
                                "state", READY_TO_ISSUE_STATE)).build()
                ),
               Arguments.of(
                    EXAMINE_WINDRUSH_SCHEME,
                    CaseDataBuilder.defaultWaCase()
                           .setWaCaseState(READY_TO_ISSUE_STATE)
                           .isUrgent()
                           .build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                    Map.of("taskType", EXAMINE_WINDRUSH_SCHEME,
                        "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent()
                            .build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent()
                            .build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder
                            .examineDigitalCaseExpectationsForConditions(
                                    Map.of("state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_WILL_CODICIL_NOTATED,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent()
                            .build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_WILL_CODICIL_NOTATED, "state",
                                    READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_WITNESS_INTERVIEW,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent()
                            .build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_WITNESS_INTERVIEW, "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_HORIZON_SCHEME,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent()
                            .build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_HORIZON_SCHEME, "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(CASE_PRINTED_STATE)
                            .isUrgent()
                            .build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA,
                                    "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder
                            .examineDigitalCaseExpectationsForConditions(
                                    Map.of("state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_DOUBLE_PROBATE,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_DOUBLE_PROBATE,
                                    "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_INCAPACITY_RULE_35,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_INCAPACITY_RULE_35,
                                    "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_LEADING_FOLLOWING_GRANTS,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_LEADING_FOLLOWING_GRANTS,
                                    "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_SECTION_116,
                    CaseDataBuilder.defaultWaCase()
                        .setWaCaseState(READY_TO_ISSUE_STATE)
                        .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_SECTION_116, "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_POA,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_POA, "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_RESEAL_FOREIGN_GRANT,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_RESEAL_FOREIGN_GRANT, "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_IBIS,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_IBIS, "state", READY_TO_ISSUE_STATE))
                            .build()
                ),
                Arguments.of(
                    EXAMINE_CODICIL_MIS,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_CODICIL_MIS,
                                    "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_RECTIFY_WILL_CODICIL,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(READY_TO_ISSUE_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_RECTIFY_WILL_CODICIL,
                                    "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_IBIS_CASE_PRINTED,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(CASE_PRINTED_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_IBIS_CASE_PRINTED,
                                    "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_LOST_WILL_CASE_PRINTED,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(CASE_PRINTED_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_LOST_WILL_CASE_PRINTED,
                                    "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                    EXAMINE_HORIZON_SCHEME_CASE_PRINTED,
                    CaseDataBuilder.defaultWaCase()
                            .setWaCaseState(CASE_PRINTED_STATE)
                            .isUrgent().build(),
                    HANDLE_EVIDENCE_EVENT,
                    ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                            Map.of("taskType", EXAMINE_HORIZON_SCHEME_CASE_PRINTED,
                                    "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_IBCA_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_IBCA_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LITERARY_ESTATE_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_LITERARY_ESTATE_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_MINORITY_INTEREST_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_MINORITY_INTEREST_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_CODICIL_MIS_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_CODICIL_MIS_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DE_BONIS_NON_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DE_BONIS_NON_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        RECTIFY_QA_CASE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_STOPPED_STATE)
                                .isUrgent().setSelectForQAUserIdamId(DEFAULT_ASSIGNEE).build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", RECTIFY_QA_CASE,
                                        "state", BO_CASE_STOPPED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LITERARY_ESTATE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(READY_TO_ISSUE_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_LITERARY_ESTATE, "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LOST_WILL,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(READY_TO_ISSUE_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                        Map.of("taskType", EXAMINE_LOST_WILL, "state", READY_TO_ISSUE_STATE))
                                .build()
                ),
                Arguments.of(
                        EXAMINE_MINORITY_INTEREST,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(READY_TO_ISSUE_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_MINORITY_INTEREST, "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_SECTION_116_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_SECTION_116_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DOUBLE_PROBATE_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DOUBLE_PROBATE_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_POA_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_POA_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FIAT_WILL_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FIAT_WILL_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FOREIGN_DOMICILE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(READY_TO_ISSUE_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FOREIGN_DOMICILE,
                                        "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_TRUST_CORPORATION_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_TRUST_CORPORATION_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FOREIGN_WILL,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(READY_TO_ISSUE_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FOREIGN_WILL,
                                        "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_TRUST_CORPORATION,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(READY_TO_ISSUE_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_TRUST_CORPORATION,
                                        "state", READY_TO_ISSUE_STATE)).build()
                ),
                Arguments.of(
                        REVIEW_SME_REFERRAL,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_WORKER_ESCALATION)
                                .isUrgent().build(),
                        "handleEvidence",
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REVIEW_SME_REFERRAL,
                                        "state", BO_CASE_WORKER_ESCALATION)).build()
                ),
                Arguments.of(
                        RESOLVE_REGISTRAR_ESCALATION_REFERRALS,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_REGISTRAR_ESCALATION)
                                .isUrgent().build(),
                        RESOLVE_REGISTRAR_ESCALATION_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                        Map.of("taskType", RESOLVE_REGISTRAR_ESCALATION_REFERRALS,
                                                "state", BO_REGISTRAR_ESCALATION))
                                .build()
                ),
                Arguments.of(
                        RESOLVE_REGISTRAR_ESCALATION_ORDERS,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_REGISTRAR_ESCALATION)
                                .isUrgent().build(),
                        RESOLVE_REGISTRAR_ESCALATION_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                        Map.of("taskType", RESOLVE_REGISTRAR_ESCALATION_ORDERS,
                                                "state", BO_REGISTRAR_ESCALATION))
                                .build()
                ),
                Arguments.of(
                        EXAMINE_FOREIGN_WILL_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(CASE_PRINTED_STATE)
                                .isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FOREIGN_WILL_CASE_PRINTED,
                                        "state", CASE_PRINTED_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_SME_REFERRAL,
                        CaseDataBuilder.defaultWaCase()
                                .isUrgent()
                                .setWaCaseState(BO_CASE_WORKER_ESCALATION)
                                .setMoveToCWEscalationUserIdamId(DEFAULT_ASSIGNEE)
                                .build(),
                        "handleEvidence",
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_SME_REFERRAL,
                                        "state", BO_CASE_WORKER_ESCALATION)).build()
                ),
                Arguments.of(
                        REVIEW_REGISTRAR_DECISION,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_REGISTRAR_ESCALATION)
                                .isUrgent()
                                .setEscalateToRegistrarUserIdamId(DEFAULT_ASSIGNEE)
                                .build(),
                        REVIEW_REGISTRAR_DECISION_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                        Map.of("taskType", REVIEW_REGISTRAR_DECISION,
                                                "state", BO_REGISTRAR_ESCALATION))
                                .build()
                ),
                Arguments.of(
                        REDECLARATION,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_STOPPED_AWAIT_REDEC_STATE)
                                .isUrgent()
                                .setRedeclarationUserIdamId(DEFAULT_ASSIGNEE)
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REDECLARATION,
                                        "state", BO_CASE_STOPPED_AWAIT_REDEC_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_SME_REFERRAL,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_WORKER_ESCALATION)
                                .isUrgent()
                                .setMoveToCWEscalationUserIdamId(DEFAULT_ASSIGNEE)
                                .build(),
                        "handleEvidence",
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_SME_REFERRAL,
                                        "state", BO_CASE_WORKER_ESCALATION)).build()
                ),
                Arguments.of(
                        RESOLVE_STOPPED_CASE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_STOPPED_STATE)
                                .isUrgent()
                                .setResolveStoppedCaseUserIdamId(DEFAULT_ASSIGNEE)
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", RESOLVE_STOPPED_CASE,
                                        "state", BO_CASE_STOPPED_STATE)).build()
                ),
                Arguments.of(
                        REVIEW_QA_CASE_INTESTACY,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_QA_STATE)
                                .isUrgent()
                                .build(),
                        BO_SELECT_FOR_QA_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REVIEW_QA_CASE_INTESTACY,
                                        "state", BO_CASE_QA_STATE)).build()
                ),
                Arguments.of(
                        REVIEW_QA_CASE_ADMON,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_QA_STATE)
                                .isUrgent()
                                .build(),
                        BO_SELECT_FOR_QA_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REVIEW_QA_CASE_ADMON,
                                        "state", BO_CASE_QA_STATE)).build()
                ),
                Arguments.of(
                        REVIEW_QA_CASE_PROBATE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_QA_STATE)
                                .isUrgent()
                                .build(),
                        BO_SELECT_FOR_QA_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REVIEW_QA_CASE_PROBATE,
                                        "state", BO_CASE_QA_STATE)).build()
                ),
                Arguments.of(
                        REVIEW_QA_CASE_AD_COLLIGENDA_BONA,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_QA_STATE)
                                .isUrgent()
                                .build(),
                        BO_SELECT_FOR_QA_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REVIEW_QA_CASE_AD_COLLIGENDA_BONA,
                                        "state", BO_CASE_QA_STATE)).build()
                ),
                Arguments.of(
                        RESOLVE_REDECLARATION,
                        CaseDataBuilder.defaultWaCase().isUrgent()
                                .setResolveRedeclarationUserIdamId(DEFAULT_ASSIGNEE)
                                .setWaCaseState(BO_REDEC_NOTIFICATION_SENT_STATE)
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", RESOLVE_REDECLARATION,
                                        "state", BO_REDEC_NOTIFICATION_SENT_STATE)).build()
                ),
                Arguments.of(
                        REVIEW_SPECIFIC_ACCESS_REQUEST_CTSC,
                        CaseDataBuilder.defaultWaCase().isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REVIEW_SPECIFIC_ACCESS_REQUEST_CTSC)).build()
                ),
                Arguments.of(
                        REVIEW_SPECIFIC_ACCESS_REQUEST_JUDICIARY,
                        CaseDataBuilder.defaultWaCase().isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REVIEW_SPECIFIC_ACCESS_REQUEST_JUDICIARY)).build()
                ),
                Arguments.of(
                        REVIEW_SPECIFIC_ACCESS_REQUEST_ADMIN,
                        CaseDataBuilder.defaultWaCase().isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REVIEW_SPECIFIC_ACCESS_REQUEST_ADMIN)).build()
                ),
                Arguments.of(
                        REVIEW_SPECIFIC_ACCESS_REQUEST_LEGAL_OPS,
                        CaseDataBuilder.defaultWaCase().isUrgent().build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", REVIEW_SPECIFIC_ACCESS_REQUEST_LEGAL_OPS)).build()
                )
        );
    }

    static Stream<Arguments> scenarioProviderForCaseMatchingIssueGrantState() {
        return Stream.of(
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_PROBATE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_PROBATE,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_ADMON,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_ADMON,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_INTESTACY,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_INTESTACY,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_IBIS_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_IBIS_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LOST_WILL_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_LOST_WILL_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_HORIZON_SCHEME_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_HORIZON_SCHEME_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_IBCA_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_IBCA_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LITERARY_ESTATE_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_LITERARY_ESTATE_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_MINORITY_INTEREST_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_MINORITY_INTEREST_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_CODICIL_MIS_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_CODICIL_MIS_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DE_BONIS_NON_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DE_BONIS_NON_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_SECTION_116_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_SECTION_116_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DOUBLE_PROBATE_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DOUBLE_PROBATE_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_POA_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_POA_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FIAT_WILL_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FIAT_WILL_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_TRUST_CORPORATION_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_TRUST_CORPORATION_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FOREIGN_WILL_CASE_PRINTED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FOREIGN_WILL_CASE_PRINTED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DE_BONIS_NON,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DE_BONIS_NON,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FIAT_WILL,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FIAT_WILL,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_IBCA,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_IBCA,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_WINDRUSH_SCHEME,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_WINDRUSH_SCHEME,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_WILL_CODICIL_NOTATED,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_WILL_CODICIL_NOTATED,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_WITNESS_INTERVIEW,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_WITNESS_INTERVIEW,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_HORIZON_SCHEME,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_HORIZON_SCHEME,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_DOUBLE_PROBATE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_DOUBLE_PROBATE,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_INCAPACITY_RULE_35,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_INCAPACITY_RULE_35,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LEADING_FOLLOWING_GRANTS,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_LEADING_FOLLOWING_GRANTS,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_SECTION_116,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_SECTION_116,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_POA,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_POA,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_RESEAL_FOREIGN_GRANT,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_RESEAL_FOREIGN_GRANT,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_IBIS,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_IBIS,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_CODICIL_MIS,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_CODICIL_MIS,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_RECTIFY_WILL_CODICIL,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_RECTIFY_WILL_CODICIL,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LITERARY_ESTATE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_LITERARY_ESTATE,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_LOST_WILL,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_LOST_WILL,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_MINORITY_INTEREST,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_MINORITY_INTEREST,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FOREIGN_DOMICILE,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FOREIGN_DOMICILE,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_FOREIGN_WILL,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_FOREIGN_WILL,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                ),
                Arguments.of(
                        EXAMINE_TRUST_CORPORATION,
                        CaseDataBuilder.defaultWaCase()
                                .setWaCaseState(BO_CASE_MATCHING_ISSUE_GRANT_STATE)
                                .isUrgent()
                                .build(),
                        HANDLE_EVIDENCE_EVENT,
                        ConfigurationExpectationBuilder.examineDigitalCaseExpectationsForConditions(
                                Map.of("taskType", EXAMINE_TRUST_CORPORATION,
                                        "state", BO_CASE_MATCHING_ISSUE_GRANT_STATE)).build()
                )
        );
    }

    @Test
    void if_this_test_fails_needs_updating_with_your_changes() {
        //The purpose of this test is to prevent adding new rows without being tested
        DmnDecisionTableImpl logic = (DmnDecisionTableImpl) decision.getDecisionLogic();
        assertThat(logic.getInputs().size(), is(2));
        assertThat(logic.getOutputs().size(), is(3));
        assertEquals(40, logic.getRules().size());
    }

    @ParameterizedTest(name = ParameterizedTest.DEFAULT_DISPLAY_NAME)
    @MethodSource({"scenarioProvider", "scenarioProviderForCaseMatchingIssueGrantState"})
    void should_return_correct_configuration_values_for_scenario(
            String taskType, Map<String, Object> caseData,
            String eventId,
            List<Map<String, Object>> expectation) {
        VariableMap inputVariables = new VariableMapImpl();

        Map<String, String> taskAttributes = Map.of(
                "taskType", taskType,
                "roleAssignmentId", roleAssignmentId,
                "taskId", taskId,
                "caseId", REFERENCE_VALUE
        );
        inputVariables.putValue("taskAttributes", taskAttributes);
        inputVariables.putValue("taskType", taskType);
        inputVariables.putValue("caseData", caseData);
        inputVariables.putValue("eventId", eventId);

        DmnDecisionTableResult dmnDecisionTableResult = evaluateDmnTable(inputVariables);
        List<Map<String, Object>> resolvedExpectation = resolveExpectedValues(expectation, inputVariables);

        resultsMatchUsingNameKey(dmnDecisionTableResult.getResultList(), resolvedExpectation);
    }

    private static List<Map<String, Object>> resolveExpectedValues(
            List<Map<String, Object>> expectations,
            VariableMap inputVariables) {

        return expectations.stream()
                .map(expectation -> {
                    Map<String, Object> resolved = new HashMap<>(expectation);

                    Object value = resolved.get("value");
                    if (value instanceof String stringValue) {
                        resolved.put("value", replaceVariables(stringValue, inputVariables));
                    }

                    return resolved;
                })
                .toList();
    }

    private static String replaceVariables(String template, VariableMap variables) {
        String result = template;

        for (String key : variables.keySet()) {
            Object value = variables.get(key);

            if (value instanceof String
                    || value instanceof Number
                    || value instanceof Boolean) {
                result = result.replace("${" + key + "}", String.valueOf(value));
            }

            if (value instanceof Map<?, ?> nestedMap) {
                for (Map.Entry<?, ?> entry : nestedMap.entrySet()) {
                    result = result.replace(
                            "${" + entry.getKey() + "}",
                            String.valueOf(entry.getValue()));
                }
            }
        }

        return result;
    }
}
