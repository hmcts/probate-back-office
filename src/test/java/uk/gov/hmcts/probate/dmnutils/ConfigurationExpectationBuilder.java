package uk.gov.hmcts.probate.dmnutils;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ACCESS_REQUESTS_WORK_TYPE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ADDITIONAL_PROPERTIES_ROLE_ASSIGNMENT_ID;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ADDITIONAL_PROPERTIES_ROLE_ASSIGNMENT_ID_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.APPLICATIONS_WORK_TYPE_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ASSIGNEE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_MATCHING_ISSUE_GRANT_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_QA_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_STOPPED_AWAIT_REDEC_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_STOPPED_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_CASE_WORKER_ESCALATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_REDEC_NOTIFICATION_SENT_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.BO_REGISTRAR_ESCALATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CASE_MANAGEMENT_CATEGORY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.CASE_NAME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DECISION_MAKING_WORK_TYPE_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DECISION_MAKING_WORK_WORK_TYPE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DEFAULT_ASSIGNEE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_BO_REDECLARATION_COMPLETE_ESCALATE_TO_REGISTER;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_BO_REDECLARATION_SOT_FOR_CASE_STOPPED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_BO_RESOLVE_STOP;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_EXAMINE_DIGITAL_CASE_PROBATE_DEFAULT_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_EXAMINE_OTHER_CASES;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_EXAMINE_SME_REFERRAL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_REGISTRAR_DECISION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_RESOLVE_STOPPED_CASE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_REVIEW_QA_CASE_BO_CASE_MATCHING_ISSUE_GRANT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_REVIEW_QA_CASE_BO_CASE_QA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_REVIEW_QA_CASE_READY_TO_ISSUE_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_REVIEW_REGISTRAR_DECISION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_REVIEW_SME_REFERRAL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DESCRIPTION_SPECIFIC_ACCESS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_INTERVAL_DAYS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_INTERVAL_DAYS_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_NON_WORKING_CALENDAR;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_NON_WORKING_CALENDAR_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_NON_WORKING_DAYS_OF_WEEK;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_NON_WORKING_DAYS_OF_WEEK_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_ORIGIN;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_TIME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_TIME_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.DUE_DATE_WORKING_DAYS_OF_WEEK;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_CODICIL_MIS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DE_BONIS_NON;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_DOUBLE_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FIAT_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_DOMICILE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_FOREIGN_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_HORIZON_SCHEME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBCA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_IBIS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_INCAPACITY_RULE_35;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LEADING_FOLLOWING_GRANTS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LITERARY_ESTATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_LOST_WILL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_MINORITY_INTEREST;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_POA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RECTIFY_WILL_CODICIL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_RESEAL_FOREIGN_GRANT;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_SECTION_116;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_SME_REFERRAL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_TRUST_CORPORATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WILL_CODICIL_NOTATED;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WINDRUSH_SCHEME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.EXAMINE_WITNESS_INTERVIEW;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.LOCATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.LOCATION_NAME;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.LOCATION_NAME_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.LOCATION_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.MAJOR_PRIORITY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.MINOR_PRIORITY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.PRIORITY_DATE_ORIGIN_REF;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.PRIORITY_DATE_ORIGIN_REF_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.READY_TO_ISSUE_STATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RECTIFY_QA_CASE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REDECLARATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REFERENCE_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REGION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REGION_NATIONAL_VALUE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REDECLARATION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REGISTRAR_ESCALATION_ORDERS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_REGISTRAR_ESCALATION_REFERRALS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_STOPPED_CASE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.RESOLVE_STOPPED_CASE_WORK_TYPE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_CASE_WORK_TYPE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_ADMON;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_AD_COLLIGENDA_BONA;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_INTESTACY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_QA_CASE_PROBATE;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_REGISTRAR_DECISION;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SME_REFERRAL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SPECIFIC_ACCESS_REQUEST_ADMIN;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SPECIFIC_ACCESS_REQUEST_CTSC;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SPECIFIC_ACCESS_REQUEST_JUDICIARY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.REVIEW_SPECIFIC_ACCESS_REQUEST_LEGAL_OPS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ROLE_CATEGORY;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ROLE_CATEGORY_ADMIN;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ROLE_CATEGORY_CTSC;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ROLE_CATEGORY_JUDICIAL;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.ROLE_CATEGORY_LO;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.STOPPED_APPLICATIONS;
import static uk.gov.hmcts.probate.dmnutils.TaskAttributeConstants.WORK_TYPE;

public class ConfigurationExpectationBuilder {

    private static final List<String> EXPECTED_PROPERTIES = Arrays.asList(
            CASE_NAME, CASE_MANAGEMENT_CATEGORY, REGION, LOCATION, LOCATION_NAME, MAJOR_PRIORITY, MINOR_PRIORITY,
            DUE_DATE_NON_WORKING_CALENDAR, DUE_DATE_WORKING_DAYS_OF_WEEK, WORK_TYPE, ROLE_CATEGORY,
            DUE_DATE_INTERVAL_DAYS,
            ADDITIONAL_PROPERTIES_ROLE_ASSIGNMENT_ID, DESCRIPTION, PRIORITY_DATE_ORIGIN_REF, DUE_DATE_ORIGIN,
            DUE_DATE_TIME, ASSIGNEE
    );

    private static final List<String> REVIEW_QA_CASE_TASK_TYPES = List.of(
            REVIEW_QA_CASE_INTESTACY,
            REVIEW_QA_CASE_ADMON,
            REVIEW_QA_CASE_PROBATE,
            REVIEW_QA_CASE_AD_COLLIGENDA_BONA
    );

    private final Map<String, Map<String, Object>> expectations = new HashMap<>();

    public static ConfigurationExpectationBuilder defaultExpectations() {
        return new ConfigurationExpectationBuilder();
    }

    public static ConfigurationExpectationBuilder examineDigitalCaseExpectationsForConditions(
            Map<String, String> conditions) {
        ConfigurationExpectationBuilder builder = new ConfigurationExpectationBuilder();
        boolean isReviewQaCase = conditions.containsKey("taskType")
                && REVIEW_QA_CASE_TASK_TYPES.contains(conditions.get("taskType"));

        builder.expectedValue(WORK_TYPE, APPLICATIONS_WORK_TYPE_PROBATE, null)
                .expectedValue(CASE_MANAGEMENT_CATEGORY, "Probate", null)
                .expectedValue(CASE_NAME, REFERENCE_VALUE, true)
                .expectedValue(REGION, REGION_NATIONAL_VALUE, true)
                .expectedValue(ROLE_CATEGORY, ROLE_CATEGORY_CTSC, null)
                .expectedValue(LOCATION, LOCATION_VALUE, true)
                .expectedValue(LOCATION_NAME, LOCATION_NAME_VALUE, true)
                .expectedValue(DUE_DATE_NON_WORKING_CALENDAR, DUE_DATE_NON_WORKING_CALENDAR_VALUE, null)
                .expectedValue(DUE_DATE_TIME, DUE_DATE_TIME_VALUE, null)
                .expectedValue(DUE_DATE_INTERVAL_DAYS, DUE_DATE_INTERVAL_DAYS_VALUE, null)
                .expectedValue(DUE_DATE_NON_WORKING_DAYS_OF_WEEK,
                        DUE_DATE_NON_WORKING_DAYS_OF_WEEK_VALUE, null)
                .expectedValue(PRIORITY_DATE_ORIGIN_REF, PRIORITY_DATE_ORIGIN_REF_VALUE, null)
                .expectedValue(DUE_DATE_ORIGIN, LocalDate.now(), null);

        if (isReviewQaCase) {
            if (conditions.containsValue(BO_CASE_QA_STATE)) {
                builder.expectedValue(DESCRIPTION, DESCRIPTION_REVIEW_QA_CASE_BO_CASE_QA, true)
                        .expectedValue(WORK_TYPE, REVIEW_CASE_WORK_TYPE, null);
            } else if (conditions.containsValue(READY_TO_ISSUE_STATE)) {
                builder.expectedValue(DESCRIPTION, DESCRIPTION_REVIEW_QA_CASE_READY_TO_ISSUE_STATE, true)
                        .expectedValue(WORK_TYPE, REVIEW_CASE_WORK_TYPE, null);
            } else if (conditions.containsValue(BO_CASE_MATCHING_ISSUE_GRANT_STATE)) {
                builder.expectedValue(DESCRIPTION, DESCRIPTION_REVIEW_QA_CASE_BO_CASE_MATCHING_ISSUE_GRANT, true)
                        .expectedValue(WORK_TYPE, REVIEW_CASE_WORK_TYPE, null);
            }
        } else if (conditions.containsValue(READY_TO_ISSUE_STATE)
                && conditions.containsKey("taskType")
                && (conditions.get("taskType").equals(EXAMINE_DE_BONIS_NON)
                || conditions.get("taskType").equals(EXAMINE_FIAT_WILL)
                || conditions.get("taskType").equals(EXAMINE_IBCA)
                || conditions.get("taskType").equals(EXAMINE_DOUBLE_PROBATE)
                || conditions.get("taskType").equals(EXAMINE_INCAPACITY_RULE_35)
                || conditions.get("taskType").equals(EXAMINE_LEADING_FOLLOWING_GRANTS)
                || conditions.get("taskType").equals(EXAMINE_CODICIL_MIS)
                || conditions.get("taskType").equals(EXAMINE_RECTIFY_WILL_CODICIL)
                || conditions.get("taskType").equals(EXAMINE_WINDRUSH_SCHEME)
                || conditions.get("taskType").equals(EXAMINE_WILL_CODICIL_NOTATED)
                || conditions.get("taskType").equals(EXAMINE_WITNESS_INTERVIEW)
                || conditions.get("taskType").equals(EXAMINE_HORIZON_SCHEME)
                || conditions.get("taskType").equals(EXAMINE_SECTION_116)
                || conditions.get("taskType").equals(EXAMINE_POA)
                || conditions.get("taskType").equals(EXAMINE_RESEAL_FOREIGN_GRANT)
                || conditions.get("taskType").equals(EXAMINE_IBIS)
                || conditions.get("taskType").equals(EXAMINE_LITERARY_ESTATE)
                || conditions.get("taskType").equals(EXAMINE_LOST_WILL)
                || conditions.get("taskType").equals(EXAMINE_MINORITY_INTEREST)
                || conditions.get("taskType").equals(EXAMINE_FOREIGN_DOMICILE)
                || conditions.get("taskType").equals(EXAMINE_FOREIGN_WILL)
                || conditions.get("taskType").equals(EXAMINE_TRUST_CORPORATION)
            )) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_EXAMINE_OTHER_CASES, true);
        } else if (conditions.containsValue(BO_CASE_WORKER_ESCALATION) && conditions.containsKey("taskType")
                && conditions.get("taskType").equals(REVIEW_SME_REFERRAL)) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_REVIEW_SME_REFERRAL, null)
                    .expectedValue(WORK_TYPE, DECISION_MAKING_WORK_WORK_TYPE, null);
        } else if (conditions.containsValue(BO_CASE_WORKER_ESCALATION) && conditions.containsKey("taskType")
                && conditions.get("taskType").equals(EXAMINE_SME_REFERRAL)) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_EXAMINE_SME_REFERRAL, null);
        } else if (conditions.containsValue(READY_TO_ISSUE_STATE)) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE_VALUE, true);
        } else if (conditions.containsValue(BO_CASE_STOPPED_STATE) && conditions.containsKey("taskType")
                && conditions.get("taskType").equals(RECTIFY_QA_CASE)) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_BO_RESOLVE_STOP, null);
        } else if (conditions.containsValue(BO_REGISTRAR_ESCALATION) && conditions.containsKey("taskType")
                && (conditions.get("taskType").equals(RESOLVE_REGISTRAR_ESCALATION_REFERRALS)
                || conditions.get("taskType").equals(RESOLVE_REGISTRAR_ESCALATION_ORDERS))) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_REGISTRAR_DECISION, null);
            builder.expectedValue(WORK_TYPE, DECISION_MAKING_WORK_TYPE_PROBATE, null);
            builder.expectedValue(ROLE_CATEGORY, ROLE_CATEGORY_LO, null);
        } else if (conditions.containsValue(BO_REGISTRAR_ESCALATION) && conditions.containsKey("taskType")
                && conditions.get("taskType").equals(REVIEW_REGISTRAR_DECISION)) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_REVIEW_REGISTRAR_DECISION, null);
            builder.expectedValue(WORK_TYPE, APPLICATIONS_WORK_TYPE_PROBATE, null);
            builder.expectedValue(ASSIGNEE, DEFAULT_ASSIGNEE, true);
        } else if (conditions.containsValue(BO_CASE_STOPPED_AWAIT_REDEC_STATE) && conditions.containsKey("taskType")
                && conditions.get("taskType").equals(REDECLARATION)) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_BO_REDECLARATION_SOT_FOR_CASE_STOPPED, null);
            builder.expectedValue(ASSIGNEE, DEFAULT_ASSIGNEE, true);
        } else if (conditions.containsValue(BO_CASE_STOPPED_STATE) && conditions.containsKey("taskType")
                && conditions.get("taskType").equals(RESOLVE_STOPPED_CASE)) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_RESOLVE_STOPPED_CASE, null);
            builder.expectedValue(WORK_TYPE, RESOLVE_STOPPED_CASE_WORK_TYPE, null);
            builder.expectedValue(ASSIGNEE, DEFAULT_ASSIGNEE, true);
        } else if (conditions.containsValue(BO_REDEC_NOTIFICATION_SENT_STATE) && conditions.containsKey("taskType")
                && conditions.get("taskType").equals(RESOLVE_REDECLARATION)) {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_BO_REDECLARATION_COMPLETE_ESCALATE_TO_REGISTER, null)
                    .expectedValue(WORK_TYPE, STOPPED_APPLICATIONS, null);
            builder.expectedValue(ASSIGNEE, DEFAULT_ASSIGNEE, true);
        } else if (conditions.containsValue(REVIEW_SPECIFIC_ACCESS_REQUEST_CTSC)
                || conditions.containsValue(REVIEW_SPECIFIC_ACCESS_REQUEST_ADMIN)
                || conditions.containsValue(REVIEW_SPECIFIC_ACCESS_REQUEST_JUDICIARY)
                || conditions.containsValue(REVIEW_SPECIFIC_ACCESS_REQUEST_LEGAL_OPS)) {
            builder.expectedValue(WORK_TYPE, ACCESS_REQUESTS_WORK_TYPE);
            builder.expectedValue(DESCRIPTION, DESCRIPTION_SPECIFIC_ACCESS);
            builder.expectedValue(ADDITIONAL_PROPERTIES_ROLE_ASSIGNMENT_ID,
                    ADDITIONAL_PROPERTIES_ROLE_ASSIGNMENT_ID_VALUE);
            builder.expectedValue(ROLE_CATEGORY, setRoleCategory(conditions.get("taskType")));
        } else {
            builder.expectedValue(DESCRIPTION, DESCRIPTION_EXAMINE_DIGITAL_CASE_PROBATE_DEFAULT_VALUE, true);
        }

        if (conditions.containsValue(BO_CASE_STOPPED_STATE) && conditions.containsKey("taskType")
                && (conditions.get("taskType").equals(RECTIFY_QA_CASE))) {
            builder.expectedValue(ASSIGNEE, DEFAULT_ASSIGNEE, true);
        }

        if (conditions.containsValue(BO_CASE_WORKER_ESCALATION) && conditions.containsKey("taskType")
                && (conditions.get("taskType").equals(EXAMINE_SME_REFERRAL))) {
            builder.expectedValue(ASSIGNEE, DEFAULT_ASSIGNEE, true);
        }

        return builder;
    }

    public List<Map<String, Object>> build() {
        return EXPECTED_PROPERTIES.stream()
                .filter(expectations::containsKey)
                .map(expectations::get)
                .collect(Collectors.toList());
    }

    public ConfigurationExpectationBuilder expectedValue(String name, Object value, Boolean canReconfigure) {
        Map<String, Object> expectation = HashMap.newHashMap(3);
        expectation.put("name", name);
        expectation.put("value", value);
        expectation.put("canReconfigure", canReconfigure);

        expectations.put(name, expectation);
        return this;
    }

    public ConfigurationExpectationBuilder expectedValue(String name, Object value) {
        expectations.put(name, Map.of(
                "name", name,
                "value", value
        ));
        return this;
    }

    private static String setRoleCategory(String name) {
        if (REVIEW_SPECIFIC_ACCESS_REQUEST_JUDICIARY.equalsIgnoreCase(name)) {
            return ROLE_CATEGORY_JUDICIAL;
        } else if (REVIEW_SPECIFIC_ACCESS_REQUEST_LEGAL_OPS.equalsIgnoreCase(name)) {
            return ROLE_CATEGORY_LO;
        } else if (REVIEW_SPECIFIC_ACCESS_REQUEST_ADMIN.equalsIgnoreCase(name)) {
            return ROLE_CATEGORY_ADMIN;
        } else if (REVIEW_SPECIFIC_ACCESS_REQUEST_CTSC.equalsIgnoreCase(name)) {
            return ROLE_CATEGORY_CTSC;
        }
        return null;
    }
}

