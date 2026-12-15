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
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ADMON_TASK_TYPE_NAME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CASE_PRINTED_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CREATE_CASE_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CREATE_CASE_PAYMENT_SUCCESS_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DIGITAL_CASE_ADMON_CASE_PRINTED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.PAYMENT_SUCCESS_APP_EVENT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT;

public class CamundaTaskWaInitiationAdmonCasePrintedTestProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) {

        Map<String, Object> examineDigitalCaseAdmonCasePrintedTaskAttributes = Map.of(
                "taskId", EXAMINE_DIGITAL_CASE_ADMON_CASE_PRINTED,
                "name", ADMON_TASK_TYPE_NAME,
                "processCategories", "case progression"
        );

        return Stream.of(
                Arguments.of(
                        SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(false, "admonWill", false, emptyList(), false),
                        List.of(examineDigitalCaseAdmonCasePrintedTaskAttributes)
                ),
                Arguments.of(
                        CREATE_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(false, "admonWill", false, emptyList(), false),
                        List.of(examineDigitalCaseAdmonCasePrintedTaskAttributes)
                ),
                Arguments.of(
                        CREATE_CASE_PAYMENT_SUCCESS_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(false, "admonWill", false, emptyList(), false),
                        List.of(examineDigitalCaseAdmonCasePrintedTaskAttributes)
                ),
                Arguments.of(
                        PAYMENT_SUCCESS_APP_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(false, "admonWill", false, emptyList(), false),
                        List.of(examineDigitalCaseAdmonCasePrintedTaskAttributes)
                ),
                Arguments.of(
                        SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(true, "admonWill", false, emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalData(true, "admonWill", false, emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalDataEvidenceHandledBlank("admonWill", false, emptyList(), false),
                        emptyList()
                ),
                Arguments.of(
                        CREATE_CASE_EVENT,
                        CASE_PRINTED_STATE,
                        additionalDataEvidenceHandledBlank("admonWill", false, emptyList(), false),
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
