package uk.gov.hmcts.probate.dmn.initiation;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static java.util.Collections.emptyList;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.additionalData;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.additionalDataEvidenceHandledBlank;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.handOffReasonListWithHandOffReason;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.invalidHandOffReason;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_AMEND_CASE_DETAILS_FOR_AWAITING_DOCUMENTATION_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_AMEND_CASE_DETAILS_FOR_READY_TO_ISSUE_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_RESOLVE_STOP_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CASE_PRINTED_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CREATE_CHANGE_STATE_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DEATH_RECORD_VERIFICATION_FAILED_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DEATH_RECORD_VERIFIED_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_INTESTACY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.INTESTACY_TASK_TYPE_NAME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.READY_TO_ISSUE_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_SME_REFERRAL_EVENT;


public class CamundaTaskWaInitiationIntestacyTestProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {

        Map<String,Object> examineDigitalCaseIntestacyTaskAttributes = Map.of(
                "taskId", EXAMINE_DIGITAL_CASE_INTESTACY,
                "name", INTESTACY_TASK_TYPE_NAME,
                "processCategories", "case progression,examineDigitalCaseIntestacy"
        );

        Map<String,Object> examineDigitalCaseIntestacyReadyToIssueTaskAttributes = Map.of(
                "taskId", EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE,
                "name", INTESTACY_TASK_TYPE_NAME,
                "processCategories", "case progression,examineDigitalCaseIntestacyReadyToIssue"
        );

        return Stream.of(
            Arguments.of(
                    CREATE_CHANGE_STATE_EVENT,
                    READY_TO_ISSUE_STATE,
                    additionalData(false, "intestacy", false,
                            emptyList(), false),
                    List.of(examineDigitalCaseIntestacyReadyToIssueTaskAttributes)
            ),
            Arguments.of(
                    RESOLVE_SME_REFERRAL_EVENT,
                    READY_TO_ISSUE_STATE,
                    additionalData(false, "intestacy", false,
                            emptyList(), false),
                    List.of(examineDigitalCaseIntestacyReadyToIssueTaskAttributes)
            ),
            Arguments.of(
                    BO_RESOLVE_STOP_EVENT,
                    READY_TO_ISSUE_STATE,
                    additionalData(false, "intestacy", false,
                            emptyList(), false),
                    List.of(examineDigitalCaseIntestacyReadyToIssueTaskAttributes)
            ),
            Arguments.of(
                    BO_AMEND_CASE_DETAILS_FOR_AWAITING_DOCUMENTATION_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(false, "intestacy", false,
                            emptyList(), true),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "someOtherEventId",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "applyforGrantPaperApplicationMan",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "applyforGrantPaperApplicationMan",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "applyforGrantPaperApplicationMan",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "applyforGrantPaperApplicationMan",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "createCaseFromBulkScan",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "createCaseFromBulkScan",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "createCaseFromBulkScan",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "createCaseFromBulkScan",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "handleEvidence",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), true),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "handleEvidence",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "handleEvidence",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "handleEvidence",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "attachScannedDocs",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "attachScannedDocs",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), true),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "attachScannedDocs",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), true),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "attachScannedDocs",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "attachScannedDocs",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "attachScannedDocs",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "boResolveStop",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "boResolveStop",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "boResolveStop",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "boResolveStop",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "resolveCWEscalation",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "resolveCWEscalation",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "resolveCWEscalation",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "resolveCWEscalation",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    CREATE_CHANGE_STATE_EVENT,
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    CREATE_CHANGE_STATE_EVENT,
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    CREATE_CHANGE_STATE_EVENT,
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    CREATE_CHANGE_STATE_EVENT,
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "solicitorPaymentSuccessCase",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "solicitorPaymentSuccessCase",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "solicitorPaymentSuccessCase",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "solicitorPaymentSuccessCase",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "createCase",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "createCase",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "createCase",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "createCase",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "createCasePaymentSuccess",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "createCasePaymentSuccess",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "createCasePaymentSuccess",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "createCasePaymentSuccess",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "serviceRequestPaymentSuccess",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "serviceRequestPaymentSuccess",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "serviceRequestPaymentSuccess",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "serviceRequestPaymentSuccess",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "paymentSuccessApp",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            Arguments.of(
                    "paymentSuccessApp",
                    "CasePrinted",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "paymentSuccessApp",
                    "CasePrinted",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "paymentSuccessApp",
                    "CasePrinted",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            // BOReadyToIssue Tests
            Arguments.of(
                    "someOtherEventId",
                    "BOReadyToIssue",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "handleEvidence",
                    "BOReadyToIssue",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "handleEvidence",
                    "BOReadyToIssue",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "handleEvidence",
                    "BOReadyToIssue",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "boResolveStop",
                    "BOReadyToIssue",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyReadyToIssueTaskAttributes)
            ),
            Arguments.of(
                    "boResolveStop",
                    "BOReadyToIssue",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "boResolveStop",
                    "BOReadyToIssue",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "boResolveStop",
                    "BOReadyToIssue",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "resolveCWEscalation",
                    "BOReadyToIssue",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyReadyToIssueTaskAttributes)
            ),
            Arguments.of(
                    "resolveCWEscalation",
                    "BOReadyToIssue",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "resolveCWEscalation",
                    "BOReadyToIssue",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    "resolveCWEscalation",
                    "BOReadyToIssue",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    CREATE_CHANGE_STATE_EVENT,
                    "BOReadyToIssue",
                    additionalData(false, "intestacy", false,
                            Collections.emptyList(), false),
                    List.of(examineDigitalCaseIntestacyReadyToIssueTaskAttributes)
            ),
            Arguments.of(
                    CREATE_CHANGE_STATE_EVENT,
                    "BOReadyToIssue",
                    additionalData(true, "intestacy", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    CREATE_CHANGE_STATE_EVENT,
                    "BOReadyToIssue",
                    additionalData(false, "other", false,
                            Collections.emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    CREATE_CHANGE_STATE_EVENT,
                    "BOReadyToIssue",
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    BO_AMEND_CASE_DETAILS_FOR_READY_TO_ISSUE_EVENT,
                    READY_TO_ISSUE_STATE,
                    additionalData(false, "intestacy", false,
                            emptyList(), true),
                    List.of(examineDigitalCaseIntestacyReadyToIssueTaskAttributes)
            ),
            // deathRecordVerified / deathRecordVerificationFailed share the handleEvidence / attachScannedDocs rule
            Arguments.of(
                    DEATH_RECORD_VERIFIED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(false, "intestacy", false,
                            emptyList(), true),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            // createTask false: a task already exists, so no duplicate
            Arguments.of(
                    DEATH_RECORD_VERIFIED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(false, "intestacy", false,
                            emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    DEATH_RECORD_VERIFIED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(true, "intestacy", false,
                            emptyList(), true),
                    Collections.emptyList()
            ),
            // evidenceHandled blank
            Arguments.of(
                    DEATH_RECORD_VERIFIED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalDataEvidenceHandledBlank("intestacy", false,
                            emptyList(), true),
                    Collections.emptyList()
            ),
            Arguments.of(
                    DEATH_RECORD_VERIFIED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(false, "other", false,
                            emptyList(), true),
                    Collections.emptyList()
            ),
            // handoff reason present
            Arguments.of(
                    DEATH_RECORD_VERIFIED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), true),
                    Collections.emptyList()
            ),
            Arguments.of(
                    DEATH_RECORD_VERIFICATION_FAILED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(false, "intestacy", false,
                            emptyList(), true),
                    List.of(examineDigitalCaseIntestacyTaskAttributes)
            ),
            // createTask false: a task already exists, so no duplicate
            Arguments.of(
                    DEATH_RECORD_VERIFICATION_FAILED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(false, "intestacy", false,
                            emptyList(), false),
                    Collections.emptyList()
            ),
            Arguments.of(
                    DEATH_RECORD_VERIFICATION_FAILED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(true, "intestacy", false,
                            emptyList(), true),
                    Collections.emptyList()
            ),
            // evidenceHandled blank
            Arguments.of(
                    DEATH_RECORD_VERIFICATION_FAILED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalDataEvidenceHandledBlank("intestacy", false,
                            emptyList(), true),
                    Collections.emptyList()
            ),
            Arguments.of(
                    DEATH_RECORD_VERIFICATION_FAILED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(false, "other", false,
                            emptyList(), true),
                    Collections.emptyList()
            ),
            // handoff reason present
            Arguments.of(
                    DEATH_RECORD_VERIFICATION_FAILED_EVENT,
                    CASE_PRINTED_STATE,
                    additionalData(false, "intestacy", false,
                            handOffReasonListWithHandOffReason(invalidHandOffReason), true),
                    Collections.emptyList()
            )
        );
    }

}
