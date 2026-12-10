package uk.gov.hmcts.probate.service.notification;

import uk.gov.hmcts.probate.model.ccd.raw.StopReason;
import uk.gov.hmcts.reform.ccd.client.model.CaseDetails;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CaseStopReasonHelper {
    private CaseStopReasonHelper() {
    }

    private static final String CASE_STOP_REASON_LIST = "boCaseStopReasonList";
    private static final String STOP_REASON_FIELD_NAME = "caseStopReason";
    private static final List<String> CAVEAT_STOP_REASONS =
            List.of("CaveatMatch", "Permanent Caveat");
    private static final List<String> CAVEAT_STOP_REASONS_DORMANT_WARNING =
            List.of("CaveatMatch", "Permanent Caveat", "MatchingApplication");
    private static final String WELSH_TRANSLATION_REQUIRED = "WelshTranslationRequired";

    private static boolean hasStopReason(CaseDetails caseDetails, List<String> validReasons) {
        Object raw = caseDetails.getData().get(CASE_STOP_REASON_LIST);
        if (!(raw instanceof List<?> reasons)) {
            return false;
        }
        return reasons.stream()
                .map(CaseStopReasonHelper::extractCaseStopReason)
                .anyMatch(reason -> reason != null && validReasons.contains(reason));
    }

    public static boolean isCaveatStop(CaseDetails caseDetails) {
        return hasStopReason(caseDetails, CAVEAT_STOP_REASONS);
    }

    public static boolean isCaveatStopDormantWarning(CaseDetails caseDetails) {
        return hasStopReason(caseDetails, CAVEAT_STOP_REASONS_DORMANT_WARNING);
    }

    public static boolean isOnlyWelshRequiredReason(CaseDetails caseDetails) {
        Object raw = caseDetails.getData().get(CASE_STOP_REASON_LIST);
        if (!(raw instanceof List<?> reasons) || reasons.isEmpty()) {
            return false;
        }
        return reasons.stream()
                .map(CaseStopReasonHelper::extractCaseStopReason)
                .allMatch(WELSH_TRANSLATION_REQUIRED::equals);
    }

    public static void removeWelshRequiredStopReason(CaseDetails caseDetails) {
        if (hasStopReason(caseDetails, List.of(WELSH_TRANSLATION_REQUIRED))) {
            removeStopReason(caseDetails, WELSH_TRANSLATION_REQUIRED);
        }
    }

    private static void removeStopReason(CaseDetails caseDetails, String stopReason) {
        Object raw = caseDetails.getData().get(CASE_STOP_REASON_LIST);
        if (!(raw instanceof List<?> reasons)) {
            return;
        }

        List<Object> filteredReasons = new ArrayList<>();
        for (Object reasonItem : reasons) {
            if (!stopReason.equals(extractCaseStopReason(reasonItem))) {
                filteredReasons.add(reasonItem);
            }
        }

        caseDetails.getData().put(CASE_STOP_REASON_LIST, filteredReasons);
    }


    public static String extractCaseStopReason(Object item) {
        if (item instanceof StopReason stopReason) {
            return stopReason.getCaseStopReason();
        } else if (item instanceof Map<?, ?> map) {
            Object reason = ((Map<?, ?>) map.get("value")).get(STOP_REASON_FIELD_NAME);
            return reason != null ? reason.toString() : null;
        }
        return null;
    }
}
