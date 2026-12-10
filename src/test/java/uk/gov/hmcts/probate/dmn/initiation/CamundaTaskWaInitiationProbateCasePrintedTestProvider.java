package uk.gov.hmcts.probate.dmn.initiation;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static java.util.Collections.emptyList;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.additionalData;
import static uk.gov.hmcts.probate.dmn.initiation.CamundaTaskWaInitiationBaseTest.additionalDataEvidenceHandledBlank;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CASE_PRINTED_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CREATE_CASE_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CREATE_CASE_PAYMENT_SUCCESS_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_PROBATE_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.PAYMENT_SUCCESS_APP_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.PROBATE_TASK_TYPE_NAME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT;

public class CamundaTaskWaInitiationProbateCasePrintedTestProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) {

        Map<String, Object> examineDigitalCaseProbateCasePrintedTaskAttributes = Map.of(
                "taskId", EXAMINE_DIGITAL_CASE_PROBATE_CASE_PRINTED,
                "name", PROBATE_TASK_TYPE_NAME,
                "processCategories", "case progression"
        );

        return Stream.of(
                Arguments.of(
                        SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(false, "gop", false, emptyList(), false),
                        List.of(examineDigitalCaseProbateCasePrintedTaskAttributes)
                ),
                Arguments.of(
                        CREATE_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(false, "gop", false, emptyList(), false),
                        List.of(examineDigitalCaseProbateCasePrintedTaskAttributes)
                ),
                Arguments.of(
                        CREATE_CASE_PAYMENT_SUCCESS_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(false, "gop", false, emptyList(), false),
                        List.of(examineDigitalCaseProbateCasePrintedTaskAttributes)
                ),
                Arguments.of(
                        PAYMENT_SUCCESS_APP_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(false, "gop", false, emptyList(), false),
                        List.of(examineDigitalCaseProbateCasePrintedTaskAttributes)
                ),
                Arguments.of(
                        SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(true, "gop", false, emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(true, "gop", false, emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalDataEvidenceHandledBlank("gop", false, emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalDataEvidenceHandledBlank("gop", false, emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(false, "other", false, emptyList(), false),
                        emptyList()
                )
        );
    }
}
