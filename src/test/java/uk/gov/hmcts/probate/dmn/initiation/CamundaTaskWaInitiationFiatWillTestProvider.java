package uk.gov.hmcts.probate.dmn.initiation;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static java.util.Collections.emptyList;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.additionalData;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.additionalDataNoHandOffList;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.fiatWillHandOffReason;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.handOffReasonListWithHandOffReason;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.invalidHandOffReason;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_AMEND_CASE_DETAILS_FOR_READY_TO_ISSUE_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_RESOLVE_STOP_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CREATE_CHANGE_STATE_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FIAT_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.FIAT_WILL_TASK_TYPE_NAME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.HANDLE_EVIDENCE_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.READY_TO_ISSUE_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_SME_REFERRAL_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_MATCHING_ISSUE_GRANT_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FIAT_WILL_CHANGE_STATE;

public class CamundaTaskWaInitiationFiatWillTestProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {

        Map<String,Object> examineFiatWillTaskAttributes = Map.of(
                "taskId", EXAMINE_FIAT_WILL,
                "name", FIAT_WILL_TASK_TYPE_NAME,
                "processCategories", "case progression,handOffs,examineFiatWill"
        );
        Map<String,Object> examineFiatWillReadyToIssueHandOffsTaskAttributes = Map.of(
                "taskId", EXAMINE_FIAT_WILL,
                "name", FIAT_WILL_TASK_TYPE_NAME,
                "processCategories", "case progression,handOffs,examineFiatWill"
        );

        Map<String,Object> examineFiatWillCaseMatchingIssueGrantTaskAttributes = Map.of(
                "taskId", EXAMINE_FIAT_WILL_CHANGE_STATE,
                "name", FIAT_WILL_TASK_TYPE_NAME,
                "processCategories", "case progression,handOffs,examineFiatWill"
        );


        return Stream.of(
                Arguments.of(
                        HANDLE_EVIDENCE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason)),
                        List.of(examineFiatWillReadyToIssueHandOffsTaskAttributes)
                ),
                Arguments.of(
                        HANDLE_EVIDENCE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",false,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        HANDLE_EVIDENCE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(true, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        HANDLE_EVIDENCE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        HANDLE_EVIDENCE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true, 
                                emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        List.of(examineFiatWillReadyToIssueHandOffsTaskAttributes)
                ),
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",false,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(true, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true, 
                                emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        RESOLVE_SME_REFERRAL_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        List.of(examineFiatWillReadyToIssueHandOffsTaskAttributes)
                ),
                Arguments.of(
                        RESOLVE_SME_REFERRAL_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",false,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        RESOLVE_SME_REFERRAL_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(true, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        RESOLVE_SME_REFERRAL_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        RESOLVE_SME_REFERRAL_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true, 
                                emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        BO_RESOLVE_STOP_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        List.of(examineFiatWillReadyToIssueHandOffsTaskAttributes)
                ),
                Arguments.of(
                        BO_RESOLVE_STOP_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",false,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        BO_RESOLVE_STOP_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        RESOLVE_SME_REFERRAL_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        BO_RESOLVE_STOP_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true, 
                                emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        BO_RESOLVE_STOP_EVENT,
                        READY_TO_ISSUE_STATE,
                        null,
                        emptyList()
                ),
                Arguments.of(
                        BO_RESOLVE_STOP_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalDataNoHandOffList(),
                        emptyList()
                ),
                Arguments.of(
                        BO_AMEND_CASE_DETAILS_FOR_READY_TO_ISSUE_EVENT,
                        READY_TO_ISSUE_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason)),
                        List.of(examineFiatWillReadyToIssueHandOffsTaskAttributes)
                ), //change state event
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        BO_CASE_MATCHING_ISSUE_GRANT_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        List.of(examineFiatWillCaseMatchingIssueGrantTaskAttributes)
                ),
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        BO_CASE_MATCHING_ISSUE_GRANT_STATE,
                        additionalData(false, "",false,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        BO_CASE_MATCHING_ISSUE_GRANT_STATE,
                        additionalData(true, "",true,
                                handOffReasonListWithHandOffReason(fiatWillHandOffReason), false),
                        List.of(examineFiatWillCaseMatchingIssueGrantTaskAttributes)
                ),
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        BO_CASE_MATCHING_ISSUE_GRANT_STATE,
                        additionalData(false, "",true,
                                handOffReasonListWithHandOffReason(invalidHandOffReason), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CHANGE_STATE_EVENT,
                        BO_CASE_MATCHING_ISSUE_GRANT_STATE,
                        additionalData(false, "",true,
                                emptyList(), false),
                        emptyList()
                )
        );
    }

}
