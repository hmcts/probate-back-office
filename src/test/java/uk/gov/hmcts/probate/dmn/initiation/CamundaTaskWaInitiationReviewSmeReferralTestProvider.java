package uk.gov.hmcts.probate.dmn.initiation;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.additionalData;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.handOffReasonListWithHandOffReason;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.invalidHandOffReason;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ADMON_WILL_CASE_TYPE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.AD_COLLIGENDA_BONA_CASE_TYPE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.GOP_CASE_TYPE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.INTESTACY_CASE_TYPE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL_INTESTACY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL_ADMON_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL_AD_COLLIGENDA_BONA;

public class CamundaTaskWaInitiationReviewSmeReferralTestProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
        Map<String,Object> reviewSMEReferralProbateTaskAttributes = Map.of(
                "taskId", REVIEW_SME_REFERRAL_PROBATE,
                "name", "Review SME Referral",
                "processCategories", "case progression"
        );

        Map<String,Object> reviewSMEReferralIntestacyTaskAttributes = Map.of(
                "taskId", REVIEW_SME_REFERRAL_INTESTACY,
                "name", "Review SME Referral",
                "processCategories", "case progression"
        );

        Map<String,Object> reviewSMEReferralAdmonWillTaskAttributes = Map.of(
                "taskId", REVIEW_SME_REFERRAL_ADMON_WILL,
                "name", "Review SME Referral",
                "processCategories", "case progression"
        );

        Map<String,Object> reviewSMEReferralAdColligendaBonaTaskAttributes = Map.of(
                "taskId", REVIEW_SME_REFERRAL_AD_COLLIGENDA_BONA,
                "name", "Review SME Referral",
                "processCategories", "case progression"
        );

        return Stream.of(
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(false, "",true, handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(true, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(true, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(true, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(false, GOP_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(true, GOP_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(true, GOP_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        List.of(reviewSMEReferralProbateTaskAttributes)
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(false, GOP_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        List.of(reviewSMEReferralProbateTaskAttributes)
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(true, GOP_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(false, GOP_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(false, ADMON_WILL_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(true, ADMON_WILL_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(true, ADMON_WILL_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        List.of(reviewSMEReferralAdmonWillTaskAttributes)
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(false, ADMON_WILL_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        List.of(reviewSMEReferralAdmonWillTaskAttributes)
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(true, ADMON_WILL_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(false, ADMON_WILL_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(false, INTESTACY_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(true, INTESTACY_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(true, INTESTACY_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        List.of(reviewSMEReferralIntestacyTaskAttributes)
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(false, INTESTACY_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        List.of(reviewSMEReferralIntestacyTaskAttributes)
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(true, INTESTACY_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(false, INTESTACY_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(false, AD_COLLIGENDA_BONA_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "someOtherEventId",
                        "BOCaseWorkerEscalation",
                        additionalData(true, AD_COLLIGENDA_BONA_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(true, AD_COLLIGENDA_BONA_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        List.of(reviewSMEReferralAdColligendaBonaTaskAttributes)
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "BOCaseWorkerEscalation",
                        additionalData(false, AD_COLLIGENDA_BONA_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        List.of(reviewSMEReferralAdColligendaBonaTaskAttributes)
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(true, AD_COLLIGENDA_BONA_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                ),
                Arguments.of(
                        "moveToCWEscalation",
                        "SomeOtherState",
                        additionalData(false, AD_COLLIGENDA_BONA_CASE_TYPE,true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        Collections.emptyList()
                )
        );
    }

}
