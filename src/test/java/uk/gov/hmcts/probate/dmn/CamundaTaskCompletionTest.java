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

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static uk.gov.hmcts.probate.DmnDecisionTable.WA_TASK_COMPLETION_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.AUTO_COMPLETE_MODE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_CODICIL_MIS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DE_BONIS_NON;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_CODICIL_MIS_CASE_PRINTED;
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
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FIAT_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FIAT_WILL_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_DOMICILE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_HORIZON_SCHEME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_HORIZON_SCHEME_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_INCAPACITY_RULE_35;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBCA_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LEADING_FOLLOWING_GRANTS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBCA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBIS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LOST_WILL_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBIS_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_POA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_WILL_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RECTIFY_WILL_CODICIL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RESEAL_FOREIGN_GRANT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_SECTION_116;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_SME_REFERRAL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WILL_CODICIL_NOTATED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WINDRUSH_SCHEME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LITERARY_ESTATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LOST_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_MINORITY_INTEREST;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WITNESS_INTERVIEW;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LITERARY_ESTATE_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_MINORITY_INTEREST_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RECTIFY_QA_CASE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_SECTION_116_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DOUBLE_PROBATE_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_POA_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_TRUST_CORPORATION_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_TRUST_CORPORATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_REGISTRAR_DECISION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL_INTESTACY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL_ADMON_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL_AD_COLLIGENDA_BONA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REGISTRAR_ESCALATION_ORDERS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REGISTRAR_ESCALATION_REFERRALS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REDECLARATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_STOPPED_CASE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_AD_COLLIGENDA_BONA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_INTESTACY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_ADMON;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REDECLARATION;

class CamundaTaskCompletionTest extends DmnDecisionTableBaseUnitTest {

    @BeforeAll
    public static void initialization() {
        CURRENT_DMN_DECISION_TABLE = WA_TASK_COMPLETION_PROBATE;
    }

    static Stream<Arguments> scenarioProvider() {

        return Stream.of(
                Arguments.of(
                        "boSelectForQA",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_HORIZON_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBCA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FIAT_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL_CASE_PRINTED
                                )
                        )
                ),
                Arguments.of(
                        "boStopCaseForCasePrinted",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_HORIZON_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBCA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FIAT_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL_CASE_PRINTED
                                )
                        )
                ),
                Arguments.of(
                        "boStopCaseForCaseMatchingForExamining",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_FIAT_WILL
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_IBCA
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WINDRUSH_SCHEME
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WILL_CODICIL_NOTATED
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WITNESS_INTERVIEW
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_HORIZON_SCHEME
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_HORIZON_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBCA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FIAT_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL_CASE_PRINTED
                                ),
                                Map.of()
                        )
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FIAT_WILL
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_IBCA
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WINDRUSH_SCHEME
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WILL_CODICIL_NOTATED
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WITNESS_INTERVIEW
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_HORIZON_SCHEME
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_HORIZON_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBCA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FIAT_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_REGISTRAR_DECISION
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_AD_COLLIGENDA_BONA
                                )
                        )
                ),
                Arguments.of(
                       "boEscalateToRegistrar",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_FIAT_WILL
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_IBCA
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WINDRUSH_SCHEME
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WILL_CODICIL_NOTATED
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WITNESS_INTERVIEW
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_HORIZON_SCHEME
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_HORIZON_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBCA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FIAT_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SME_REFERRAL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_REGISTRAR_DECISION
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_AD_COLLIGENDA_BONA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_REDECLARATION
                                )
                        )
                ),
                Arguments.of(
                        "boIssueGrantForCaseMatching",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_FIAT_WILL
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_IBCA
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WINDRUSH_SCHEME
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WILL_CODICIL_NOTATED
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_WITNESS_INTERVIEW
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_HORIZON_SCHEME
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE
                                ),
                                Map.of(
                                    "completionMode", AUTO_COMPLETE_MODE,
                                    "taskType", EXAMINE_DOUBLE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_HORIZON_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBCA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FIAT_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_REGISTRAR_DECISION
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_STOPPED_CASE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_AD_COLLIGENDA_BONA
                                )
                        )
                ),
                Arguments.of(
                        "otherEventId",
                        Collections.emptyList()
                ),
                Arguments.of(
                        "boAmendCaseDetailsForAwaitingDocumentation",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_HORIZON_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBCA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FIAT_WILL_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL_CASE_PRINTED
                                ),
                                Map.of()
                        )
                ),
                Arguments.of(
                        "boResolveStop",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RECTIFY_QA_CASE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_STOPPED_CASE
                                )
                        )
                ),
                Arguments.of(
                        "boAmendCaseDetailsForReadyToIssue",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DE_BONIS_NON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FIAT_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WINDRUSH_SCHEME
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBCA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WILL_CODICIL_NOTATED
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_WITNESS_INTERVIEW
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_HORIZON_SCHEME
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_DOUBLE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_INCAPACITY_RULE_35
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LEADING_FOLLOWING_GRANTS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RECTIFY_WILL_CODICIL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_CODICIL_MIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SECTION_116
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_POA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_RESEAL_FOREIGN_GRANT
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_IBIS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LITERARY_ESTATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_LOST_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_MINORITY_INTEREST
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_DOMICILE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_FOREIGN_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_TRUST_CORPORATION
                                ),
                                Map.of()
                        )
                ),
                Arguments.of(
                        "handleEvidence",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_SME_REFERRAL_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_SME_REFERRAL_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_SME_REFERRAL_ADMON_WILL
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_SME_REFERRAL_AD_COLLIGENDA_BONA
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_STOPPED_CASE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_REDECLARATION
                                ),
                                Map.of()
                        )
                ),
                Arguments.of(
                        "registrarsDecision",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_REGISTRAR_ESCALATION_REFERRALS
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_REGISTRAR_ESCALATION_ORDERS
                                )
                        )
                ),
                Arguments.of(
                        "resolveCWEscalation",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", EXAMINE_SME_REFERRAL
                                )
                        )
                ),
                Arguments.of(
                        "boNotifyRedeclarationSOT",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REDECLARATION
                                )
                        )
                ),
                Arguments.of(
                        "boRequestInfoForCaseStopped",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_STOPPED_CASE
                                )
                        )
                ),
                Arguments.of(
                        "assembleLetter",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_STOPPED_CASE
                                )
                        )
                ),
                Arguments.of(
                        "boRedeclarationSoTForCaseStopped",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_STOPPED_CASE
                                )
                        )
                ),
                Arguments.of(
                        "boFailQA",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_AD_COLLIGENDA_BONA
                                )
                        )
                ),
                Arguments.of(
                        "boStopCaseForCaseMatching",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_INTESTACY
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_ADMON
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_PROBATE
                                ),
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", REVIEW_QA_CASE_AD_COLLIGENDA_BONA
                                )
                        )
                ),
                Arguments.of(
                        "boRedeclarationComplete",
                        List.of(
                                Map.of(
                                        "completionMode", AUTO_COMPLETE_MODE,
                                        "taskType", RESOLVE_REDECLARATION
                                )
                        )
                )
        );
    }

    @Test
    void if_this_test_fails_needs_updating_with_your_changes() {
        //The purpose of this test is to prevent adding new rows without being tested
        DmnDecisionTableImpl logic = (DmnDecisionTableImpl) decision.getDecisionLogic();
        assertThat(logic.getInputs().size(), is(1));
        assertThat(logic.getOutputs().size(), is(2));
        assertThat(logic.getRules().size(), is(69));
    }

    @ParameterizedTest(name = "event id: {0}")
    @MethodSource("scenarioProvider")
    void given_event_ids_should_evaluate_dmn(String eventId, List<Map<String, Object>> expectation) {

        VariableMap inputVariables = new VariableMapImpl();
        inputVariables.putValue("eventId", eventId);

        DmnDecisionTableResult dmnDecisionTableResult = evaluateDmnTable(inputVariables);
        assertThat(dmnDecisionTableResult.getResultList(), containsInAnyOrder(
                expectation.toArray()
        ));
    }
}