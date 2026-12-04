package uk.gov.hmcts.probate.dmnutils;

public class TaskAttributeConstants {

    private TaskAttributeConstants() {
    }

    public static final String CASE_NAME = "caseName";
    public static final String CASE_MANAGEMENT_CATEGORY = "caseManagementCategory";
    public static final String REGION = "region";
    public static final String LOCATION = "location";
    public static final String LOCATION_NAME = "locationName";
    public static final String DUE_DATE_NON_WORKING_CALENDAR = "dueDateNonWorkingCalendar";
    public static final String DUE_DATE_WORKING_DAYS_OF_WEEK = "dueDateNonWorkingDaysOfWeek";
    public static final String WORK_TYPE = "workType";
    public static final String ROLE_CATEGORY = "roleCategory";
    public static final String MINOR_PRIORITY = "minorPriority";
    public static final String MAJOR_PRIORITY = "majorPriority";
    public static final String DESCRIPTION = "description";
    public static final String DUE_DATE_INTERVAL_DAYS = "dueDateIntervalDays";
    public static final String DUE_DATE_ORIGIN = "dueDateOrigin";
    public static final String DUE_DATE_TIME = "dueDateTime";
    public static final String DUE_DATE_NON_WORKING_DAYS_OF_WEEK = "dueDateNonWorkingDaysOfWeek";
    public static final String PRIORITY_DATE_ORIGIN_REF = "priorityDateOriginRef";
    public static final String ADDITIONAL_PROPERTIES_ROLE_ASSIGNMENT_ID = "additionalProperties_roleAssignmentId";
    public static final String REGISTRY_LOCATION = "registryLocation";
    public static final String TASK_LOCATION_EPIMMS_ID = "taskLocationEpimmsId";
    public static final String TASK_LOCATION_NAME = "taskLocationName";
    public static final String TASK_REGION = "taskRegion";
    public static final String DECEASED_FORENAMES = "deceasedForenames";
    public static final String DECEASED_SURNAME = "deceasedSurname";
    public static final String CASE_TYPE = "caseType";
    public static final String ASSIGNEE = "assignee";

    public static final String APPLICATIONS_WORK_TYPE_PROBATE = "applications";
    public static final String ROUTINE_WORK_TYPE = "routine_work";
    public static final String HEARING_WORK_TYPE = "hearing_work";
    public static final String PRIORITY_WORK_TYPE = "priority";
    public static final String ACCESS_WORK_TYPE = "access_requests";
    public static final String DECISION_MAKING_WORK_WORK_TYPE = "decision_making_work";
    public static final String REVIEW_CASE_WORK_TYPE = "review_case";
    public static final String STOPPED_APPLICATIONS = "stopped_applications";

    public static final String ROLE_CATEGORY_ADMIN = "ADMIN";
    public static final String ROLE_CATEGORY_LO = "LEGAL_OPERATIONS";
    public static final String ROLE_CATEGORY_JUDICIAL = "JUDICIAL";
    public static final String ROLE_CATEGORY_CTSC = "CTSC";

    public static final String GOP_CASE_TYPE = "gop";
    public static final String ADMON_WILL_CASE_TYPE = "admonWill";
    public static final String INTESTACY_CASE_TYPE = "intestacy";
    public static final String AD_COLLIGENDA_BONA_CASE_TYPE = "adColligendaBona";

    public static final String DEFAULT_MINOR_PRIORITY = "500";
    public static final String DEFAULT_MAJOR_PRIORITY = "5000";
    public static final String URGENT_MAJOR_PRIORITY = "2000";
    public static final String DEFAULT_CASE_MANAGEMENT_CATEGORY = "Criminal Injuries Compensation";
    public static final String DEFAULT_REGION = "1";
    public static final String DEFAULT_LOCATION = "336559";
    public static final String DEFAULT_LOCATION_NAME = "Glasgow Tribunals Centre";
    public static final String DEFAULT_ASSIGNEE = "someIdamId";

    public static final String EXAMINE_DIGITAL_CASE_PROBATE = "ExamineDigitalCaseProbate";
    public static final String EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE = "ExamineDigitalCaseProbateReadyToIssue";
    public static final String EXAMINE_DIGITAL_CASE_ADMON = "ExamineDigitalCaseAdmonWill";
    public static final String EXAMINE_DIGITAL_CASE_ADMON_READY_TO_ISSUE = "ExamineDigitalCaseAdmonWillReadyToIssue";
    public static final String EXAMINE_DIGITAL_CASE_INTESTACY = "ExamineDigitalCaseIntestacy";
    public static final String EXAMINE_DIGITAL_CASE_INTESTACY_READY_TO_ISSUE
            = "ExamineDigitalCaseIntestacyReadyToIssue";
    public static final String EXAMINE_DE_BONIS_NON = "ExamineDeBonisNon";
    public static final String EXAMINE_DE_BONIS_NON_CASE_PRINTED = "ExamineDeBonisNonCasePrinted";
    public static final String EXAMINE_FIAT_WILL = "ExamineFiatWill";
    public static final String EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA_READY_TO_ISSUE
            = "ExamineDigitalCaseAdColligendaBonaReadyToIssue";
    public static final String EXAMINE_IBCA = "ExamineIBCA";
    public static final String EXAMINE_DOUBLE_PROBATE = "ExamineDoubleProbate";
    public static final String EXAMINE_DOUBLE_PROBATE_CASE_PRINTED = "ExamineDoubleProbateCasePrinted";
    public static final String EXAMINE_INCAPACITY_RULE_35 = "ExamineIncapacityRule35";
    public static final String EXAMINE_LEADING_FOLLOWING_GRANTS = "ExamineLeadingFollowing Grants";
    public static final String EXAMINE_LEADING_FOLLOWING_GRANTS_CASE_PRINTED =
            "ExamineLeadingFollowing GrantsCasePrinted";
    public static final String EXAMINE_IBIS_CASE_PRINTED =
            "ExamineIBISCasePrinted";
    public static final String EXAMINE_CODICIL_MIS = "ExamineCodicilMis";
    public static final String EXAMINE_CODICIL_MIS_CASE_PRINTED = "ExamineCodicilMisCasePrinted";
    public static final String EXAMINE_RECTIFY_WILL_CODICIL = "ExamineRectifyWillCodicil";
    public static final String EXAMINE_TRUST_CORPORATION_CASE_PRINTED = "ExamineTrustCorporationCasePrinted";
    public static final String EXAMINE_FOREIGN_DOMICILE_CASE_PRINTED = "ExamineForeignDomicileCasePrinted";

    public static final String EXAMINE_LITERARY_ESTATE = "ExamineLiteraryEstate";
    public static final String EXAMINE_MINORITY_INTEREST = "ExamineMinorityInterest";
    public static final String EXAMINE_WINDRUSH_SCHEME = "ExamineWindrushScheme";
    public static final String EXAMINE_WILL_CODICIL_NOTATED
        = "ExamineWillCodicilNotated";
    public static final String EXAMINE_WITNESS_INTERVIEW
        = "ExamineWitnessInterview";
    public static final String EXAMINE_HORIZON_SCHEME
        = "ExamineHorizonScheme";
    public static final String EXAMINE_DIGITAL_CASE_AD_COLLIGENDA_BONA = "ExamineDigitalCaseAdColligendaBona";
    public static final String EXAMINE_SECTION_116 = "ExamineSection116";
    public static final String EXAMINE_POA = "ExaminePOA";
    public static final String EXAMINE_POA_CASE_PRINTED = "ExaminePOACasePrinted";
    public static final String EXAMINE_RESEAL_FOREIGN_GRANT = "ExamineResealForeignGrant";
    public static final String EXAMINE_IBIS = "ExamineIBIS";
    public static final String EXAMINE_RESEAL_FOREIGN_GRANT_CASE_PRINTED = "ExamineResealForeignGrantCasePrinted";
    public static final String EXAMINE_LITERARY_ESTATE_CASE_PRINTED = "ExamineLiteraryEstateCasePrinted";
    public static final String EXAMINE_MINORITY_INTEREST_CASE_PRINTED = "ExamineMinorityInterestCasePrinted";
    public static final String RECTIFY_QA_CASE = "RectifyQACase";
    public static final String REDECLARATION = "Redeclaration";
    public static final String RESOLVE_REDECLARATION = "ResolveRedeclaration";
    public static final String EXAMINE_LOST_WILL = "ExamineLostWill";
    public static final String EXAMINE_WILL_CODICIL_NOTATED_CASE_PRINTED
        = "ExamineWillCodicilNotatedCasePrinted";
    public static final String EXAMINE_RECTIFY_WILL_CODICIL_CASE_PRINTED
        = "ExamineRectifyWillCodicilCasePrinted";
    public static final String EXAMINE_WINDRUSH_SCHEME_CASE_PRINTED = "ExamineWindrushSchemeCasePrinted";
    public static final String EXAMINE_WITNESS_INTERVIEW_CASE_PRINTED = "ExamineWitnessInterviewCasePrinted";
    public static final String EXAMINE_SECTION_116_CASE_PRINTED = "ExamineSection116CasePrinted";
    public static final String EXAMINE_FOREIGN_WILL = "ExamineForeignWill";
    public static final String EXAMINE_TRUST_CORPORATION = "ExamineTrustCorporation";
    public static final String REVIEW_SME_REFERRAL = "ReviewSMEReferral";
    public static final String EXAMINE_SME_REFERRAL = "ExamineSMEReferral";
    public static final String REVIEW_QA_CASE_PROBATE = "ReviewQACaseProbate";
    public static final String REVIEW_QA_CASE_INTESTACY = "ReviewQACaseIntestacy";
    public static final String REVIEW_QA_CASE_ADMON = "ReviewQACaseAdmon";
    public static final String REVIEW_QA_CASE_AD_COLLIGENDA_BONA = "ReviewQACaseAdColligendaBona";
    // temp variables will be removed before merge
    public static final String EXAMINE_DE_BONIS_NON_CHANGE_STATE = "ExamineDeBonisNon";
    public static final String EXAMINE_WINDRUSH_SCHEME_CHANGE_STATE = "ExamineWindrushScheme";
    public static final String EXAMINE_FIAT_WILL_CHANGE_STATE = "ExamineFiatWill";
    public static final String EXAMINE_INFECTED_BLOOD_COMPENSATION_AUTHORITY_CHANGE_STATE
            = "ExamineIBCA";
    public static final String EXAMINE_WILL_OR_CODICIL_TO_BE_NOTATED_CHANGE_STATE
            = "ExamineWillCodicilNotated";
    public static final String EXAMINE_WITNESS_INTERVIEW_CHANGE_STATE
            = "ExamineWitnessInterview";
    public static final String EXAMINE_HORIZON_SCHEME_CHANGE_STATE
            = "ExamineHorizonScheme";
    public static final String EXAMINE_DOUBLE_PROBATE_CHANGE_STATE = "ExamineDoubleProbate";
    public static final String EXAMINE_INCAPACITY_UNDER_RULE_35_CHANGE_STATE = "ExamineIncapacityRule35";
    public static final String EXAMINE_LEADING_OR_FOLLOWING_GRANTS_CHANGE_STATE = "ExamineLeadingFollowing Grants";
    public static final String EXAMINE_RECTIFY_WILL_OR_CODICIL_CHANGE_STATE = "ExamineRectifyWillCodicil";
    public static final String EXAMINE_CODICIL_MIS_RECITAL_CHANGE_STATE = "ExamineCodicilMis";
    public static final String EXAMINE_SECTION_116_CHANGE_STATE = "ExamineSection116";
    public static final String EXAMINE_POWER_OF_ATTORNEY_CHANGE_STATE = "ExaminePOA";
    public static final String EXAMINE_RESEAL_FOREIGN_GRANT_CHANGE_STATE = "ExamineResealForeignGrant";
    public static final String EXAMINE_INFECTED_BLOOD_INTERIM_SCHEME_CHANGE_STATE
           = "ExamineIBIS";
    public static final String EXAMINE_LITERARY_ESTATE_CHANGE_STATE = "ExamineLiteraryEstate";
    public static final String EXAMINE_LOST_WILL_OR_CODICIL_CHANGE_STATE = "ExamineLostWill";
    public static final String EXAMINE_MINORITY_INTEREST_CHANGE_STATE = "ExamineMinorityInterest";
    public static final String EXAMINE_FOREIGN_DOMICILE_CHANGE_STATE = "ExamineForeignDomicile";
    public static final String EXAMINE_PROVE_FOREIGN_WILL_CHANGE_STATE = "ExamineForeignWill";
    public static final String EXAMINE_TRUST_CORPORATION_CHANGE_STATE = "ExamineTrustCorporation";

    public static final String CREATE_DUE_DATE = "createDueDate";
    public static final String ISSUE_DUE_DATE = "issueDueDate";

    public static final String AUTO_COMPLETE_MODE = "Auto";
    public static final String DEFAULT_NONE_COMPLETE_MODE = "defaultNone";

    public static final String PROCESS_CATEGORY_PROCESSING = "Processing";
    public static final String PROCESS_CATEGORY_HEARING = "Hearing";
    public static final String PROCESS_CATEGORY_DECISION = "Decision";
    public static final String PROCESS_CATEGORY_AMENDMENT = "Amendment";
    public static final String PROCESS_CATEGORY_APPLICATION = "Application";
    public static final String PROCESS_CATEGORY_HEARING_BUNDLE = "HearingBundle";
    public static final String PROCESS_CATEGORY_ISSUE_CASE = "IssueCase";
    public static final String PROCESS_CATEGORY_HEARING_COMPLETION = "HearingCompletion";

    public static final String PROCESS_REINSTATEMENT_DECISION_NOTICE_TASK = "processReinstatementDecisionNotice";

    public static final String REFERENCE_VALUE = "2345011612340987";
    public static final String REGION_VALUE = "London";
    public static final String CASE_TYPE_VALUE = "someCaseType";
    public static final String DECEASED_FORENAMES_VALUE = "someDeceasedForenames";
    public static final String DECEASED_SURNAME_VALUE = "someDeceasedSurname";
    public static final String REGISTRY_LOCATION_VALUE = "Oxford";
    public static final String DUE_DATE_INTERVAL_DAYS_VALUE = "10";
    public static final String DUE_DATE_NON_WORKING_DAYS_OF_WEEK_VALUE = "SATURDAY,SUNDAY";
    public static final String PRIORITY_DATE_ORIGIN_REF_VALUE = "dueDate";
    public static final String DUE_DATE_NON_WORKING_CALENDAR_VALUE =
            "https://www.gov.uk/bank-holidays/england-and-wales.json, "
            + "https://raw.githubusercontent.com/hmcts/probate-back-office/master/src/main/resources/privilege-calendar.json";
    public static final String DUE_DATE_TIME_VALUE = "16:00";
    public static final String DESCRIPTION_EXAMINE_DIGITAL_CASE_PROBATE_DEFAULT_VALUE =
            "[Amend Case Details](/cases/case-details/"
            + "${[CASE_REFERENCE]}/trigger/boAmendCaseDetailsForAwaitingDocumentation)  "
            + "[Escalate to Registrar](/cases/case-details/"
            + "${[CASE_REFERENCE]}/trigger/boEscalateToRegistrar)  "
            + "[Select For QA](/cases/case-details/"
            + "${[CASE_REFERENCE]}/trigger/boSelectForQA)  "
            + "[SME Referral](/cases/case-details/"
            + "${[CASE_REFERENCE]}/trigger/moveToCWEscalation)  "
            + "[Stop Case](/cases/case-details/"
            + "${[CASE_REFERENCE]}/trigger/boStopCaseForCasePrinted)  "
            + "[Generate Grant Preview](/cases/case-details/"
            + "${[CASE_REFERENCE]}/trigger/boGenerateGrantPreviewForExamining)";
    public static final String DESCRIPTION_EXAMINE_DIGITAL_CASE_PROBATE_READY_TO_ISSUE_VALUE =
            "[Amend Case Details](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/boAmendCaseDetailsForReadyToIssue)  "
                    + "[Issue Grant](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/boIssueGrantForCaseMatching)  "
                    + "[Escalate to Registrar](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/boEscalateToRegistrar)  "
                    + "[SME Referral](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/moveToCWEscalation)  "
                    + "[Stop Case](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/boStopCaseForCaseMatchingForExamining)";
    public static final String DESCRIPTION_EXAMINE_DIGITAL_CASE_PROBATE_CASE_MATCHING_ISSUE_GRANT_VALUE =
            "[Amend Case Details](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/boAmendCaseDetailsForCaseMatchingIssueGrant)  "
                    + "[Escalate to Registrar](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/boEscalateToRegistrar)  "
                    + "[Select For QA](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/boSelectForQA)  "
                    + "[SME Referral](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/moveToCWEscalation)  "
                    + "[Stop Case](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/boStopCaseForCaseMatching)  "
                    + "[Issue Grant](/cases/case-details/"
                    + "${[CASE_REFERENCE]}/trigger/boIssueGrantForCaseMatching)";
    public static final String DESCRIPTION_EXAMINE_OTHER_CASES =
            "[Amend Case Details](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boAmendCaseDetailsForReadyToIssue)  "
                    + "[Issue Grant](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boIssueGrantForCaseMatching)  "
                    + "[Escalate to Registrar](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boEscalateToRegistrar)  "
                    + "[SME Referral](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/moveToCWEscalation)  "
                    + "[Stop Case](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boStopCaseForCaseMatchingForExamining)";
    public static final String DESCRIPTION_BO_RESOLVE_STOP =
            "[Resolve Stop](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boResolveStop)";
    public static final String DESCRIPTION_REVIEW_SME_REFERRAL =
            "[Handle Supplementary Evidence](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/handleEvidence)";
    public static final String DESCRIPTION_REGISTRAR_DECISION =
            "[Registrar's Decision](/cases/case-details/${[CASE_REFERENCE]}/trigger/registrarsDecision)";
    public static final String DESCRIPTION_EXAMINE_SME_REFERRAL =
            "[Resolve SME Referral](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/resolveCWEscalation)  "
                    + "[Escalate to Registrar](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boEscalateToRegistrar)";
    public static final String DESCRIPTION_REVIEW_REGISTRAR_DECISION =
            "[Issue Grant](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boIssueGrantForCaseMatching)  "
                    + "[Escalate to Registrar](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boEscalateToRegistrar)  "
                    + "[SME Referral](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/moveToCWEscalation)  "
                    + "[Stop Case](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boStopCaseForRegistrarEscalations)";
    public static final String DESCRIPTION_RESOLVE_STOPPED_CASE =
            "[Issue Grant](/cases/case-details/${[CASE_REFERENCE]}/"
                    + "trigger/boIssueGrantForCaseMatching)  [Resolve stop]"
                    + "(/cases/case-details/${[CASE_REFERENCE]}/trigger/boResolveStop)  "
                    + "[Handle supplementary evidence](/cases/case-details/${[CASE_REFERENCE]}/"
                    + "trigger/handleEvidence)  "
                    + "[Request for Information](/cases/case-details/${[CASE_REFERENCE]}/trigger/"
                    + "boRequestInfoForCaseStopped)  "
                    + "[Assemble letter](/cases/case-details/${[CASE_REFERENCE]}/trigger/assembleLetter)  "
                    + "[Redeclaration Legal Statement](/cases/case-details/${[CASE_REFERENCE]}/trigger/"
                    + "boRedeclarationSoTForCaseStopped)";
    public static final String DESCRIPTION_BO_REDECLARATION_SOT_FOR_CASE_STOPPED =
            "[Send Redec Notification](/cases/case-details/${[CASE_REFERENCE]}/trigger/boNotifyRedeclarationSOT)";
    public static final String DESCRIPTION_REVIEW_QA_CASE =
            "[Issue Grant](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boIssueGrantForCaseMatching)  "
                    + "[Escalate to Registrar](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boEscalateToRegistrar)  "
                    + "[SME Referral](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/moveToCWEscalation)  "
                    + "[Fail QA](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boFailQA)  "
                    + "[Stop Case](/cases/case-details/${[CASE_REFERENCE]}"
                    + "/trigger/boStopCaseForCaseMatching)";
    public static final String DESCRIPTION_BO_REDECLARATION_COMPLETE_ESCALATE_TO_REGISTER =
            "[Redeclaration complete](/cases/case-details/${[CASE_REFERENCE]}/trigger/boRedeclarationComplete) "
                    + "[Escalate to Registrar](/cases/case-details/${[CASE_REFERENCE]}/trigger/boEscalateToRegistrar)";

    public static final String CASE_PRINTED_STATE = "CasePrinted";
    public static final String READY_TO_ISSUE_STATE = "BOReadyToIssue";
    public static final String BO_CASE_MATCHING_ISSUE_GRANT_STATE = "BOCaseMatchingIssueGrant";
    public static final String BO_CASE_CLOSED = "BOCaseClosed";
    public static final String BO_CASE_STOPPED_STATE = "BOCaseStopped";
    public static final String BO_CASE_WORKER_ESCALATION = "BOCaseWorkerEscalation";
    public static final String BO_REGISTRAR_ESCALATION = "BORegistrarEscalation";
    public static final String BO_CASE_STOPPED_AWAIT_REDEC_STATE = "BOCaseStoppedAwaitRedec";
    public static final String BO_CASE_QA_STATE = "BOCaseQA";
    public static final String BO_REDEC_NOTIFICATION_SENT_STATE = "BORedecNotificationSent";
    public static final String BO_SOT_GENERATED_STATE = "BOSotGenerated";

    public static final String PROBATE_EXAMINE_SKILL_CODE = "SKILL:ABA6:ProbateExamining";
    public static final String ADMON_WILL_EXAMINE_SKILL_CODE = "SKILL:ABA6:AdmonExamining";
    public static final String DE_BONIS_NON_SKILL_CODE = "SKILL:ABA6:DeBonisNon";
    public static final String FIAT_WILL_SKILL_CODE = "SKILL:ABA6:FiatWill";
    public static final String INTESTACY_EXAMINE_SKILL_CODE = "SKILL:ABA6:IntestacyExamining";
    public static final String INFECTED_BLOOD_COMPENSATION_AUTHORITY_SKILL_CODE
        = "SKILL:ABA6:InfectedBloodCompensationAuthority";
    public static final String WINDRUSH_SCHEME_SKILL_CODE = "SKILL:ABA6:WindrushScheme";
    public static final String WILL_OR_CODICIL_TO_BE_NOTATED_SKILL_CODE
        = "SKILL:ABA6:WillOrCodicilToBeNotated";
    public static final String WITNESS_INTERVIEW_SKILL_CODE
        = "SKILL:ABA6:WitnessInterview";
    public static final String HORIZON_SCHEME_SKILL_CODE
        = "SKILL:ABA6:HorizonScheme";
    public static final String AD_COLLIGENDA_BONA_EXAMINE_SKILL_CODE = "SKILL:ABA6:AdColligendaBonaExamining";
    public static final String DOUBLE_PROBATE_EXAMINE_SKILL_CODE = "SKILL:ABA6:DoubleProbate";
    public static final String INCAPACITY_UNDER_RULE_35_EXAMINE_SKILL_CODE = "SKILL:ABA6:IncapacityUnder_Rule35";
    public static final String LEADING_FOLLOWING_GRANTS_EXAMINE_SKILL_CODE = "SKILL:ABA6:LeadingFollowingGrants";
    public static final String INFECTED_BLOOD_INTERIM_SCHEME_SKILL_CODE = "SKILL:ABA6:InfectedBloodInterimScheme";
    public static final String CODICIL_MIS_RECITAL_EXAMINE_SKILL_CODE = "SKILL:ABA6:CodicilMisRecital";
    public static final String EXAMINE_IBCA_CASE_PRINTED =
            "ExamineIBCACasePrinted";
    public static final String EXAMINE_INFECTED_BLOOD_COMPENSATION_AUTHORITY_SKILL_CODE =
            "SKILL:ABA6:InfectedBloodCompensationAuthority";
    public static final String MINORITY_INTEREST_SKILL_CODE = "SKILL:ABA6:MinorityInterest";
    public static final String RECTIFY_WILL_OR_CODICIL_EXAMINE_SKILL_CODE = "SKILL:ABA6:RectifyWillOrCodicil";
    public static final String LITERARY_ESTATE_EXAMINE_SKILL_CODE = "SKILL:ABA6:LiteraryEstate";
    public static final String PROVE_FOREIGN_WILL_SKILL_CODE = "SKILL:ABA6:ProveForeignWill";
    public static final String INTESTACY_QA_SKILL_CODE = "SKILL:ABA6:IntestacyQA";
    public static final String ADMON_QA_SKILL_CODE = "SKILL:ABA6:AdmonQA";
    public static final String PROBATE_QA_SKILL_CODE = "SKILL:ABA6:ProbateQA";
    public static final String AD_COLLIGENDA_BONA_QA_SKILL_CODE = "SKILL:ABA6:AdColligendaBonaQA";

    public static final String PROBATE_TASK_TYPE_NAME = "Examine Digital Case - Probate";
    public static final String ADMON_TASK_TYPE_NAME = "Examine Digital Case - Admon";
    public static final String INTESTACY_TASK_TYPE_NAME = "Examine Digital Case - Intestacy";
    public static final String DE_BONIS_NON_TASK_TYPE_NAME = "Examine - De Bonis Non";
    public static final String FIAT_WILL_TASK_TYPE_NAME = "Examine - Fiat Will";
    public static final String AD_COLLIGENDA_BONA_TASK_TYPE_NAME = "Examine Digital Case - Ad Colligenda Bona";
    public static final String INFECTED_BLOOD_COMPENSATION_AUTHORITY_TASK_TYPE_NAME
            = "Examine - Infected Blood Compensation Authority";
    public static final String EXAMINE_DOUBLE_PROBATE_TASK_TYPE_NAME = "Examine - Double Probate";
    public static final String EXAMINE_INCAPACITY_RULE_35_TASK_TYPE_NAME = "Examine - Incapacity rule 35";
    public static final String EXAMINE_LEADING_OR_FOLLOWING_GRANTS_TASK_TYPE_NAME
            = "Examine - Leading or following Grants";
    public static final String EXAMINE_WINDRUSH_SCHEME_TASK_TYPE_NAME = "Examine - Windrush Scheme";
    public static final String EXAMINE_SECTION_116_TASK_TYPE_NAME = "Examine - Section 116";
    public static final String EXAMINE_POWER_OF_ATTORNEY_TASK_TYPE_NAME = "Examine - Power of Attorney (POA)";
    public static final String EXAMINE_RESEAL_FOREIGN_GRANT_TASK_TYPE_NAME = "Examine - Reseal Foreign Grant";
    public static final String EXAMINE_INFECTED_BLOOD_INTERIM_SCHEME_TASK_TYPE_NAME
            = "Examine - Infected Blood Interim Scheme";
    public static final String EXAMINE_LITERARY_ESTATE_TASK_TYPE_NAME = "Examine - Literary Estate";
    public static final String EXAMINE_RECTIFY_WILL_OR_CODICIL_TASK_TYPE_NAME
            = "Examine - Rectify a Will or Codicil";
    public static final String EXAMINE_CODICIL_MIS_RECITAL_TASK_TYPE_NAME
            = "Examine - Codicil Mis-Recital";
    public static final String EXAMINE_MINORITY_INTEREST_TASK_TYPE_NAME = "Examine - Minority Interest";
    public static final String RECTIFY_QA_CASE_TASK_TYPE_NAME = "Rectify QA Case";
    public static final String REDECLARATION_TASK_TYPE_NAME = "Redeclaration";
    public static final String RESOLVE_REDECLARATION_TASK_TYPE_NAME = "Resolve Redeclaration";
    public static final String EXAMINE_LOST_WILL_OR_CODICIL_TASK_TYPE_NAME = "Examine - Lost Will or Codicil";
    public static final String EXAMINE_WILL_OR_CODICIL_TO_BE_NOTATED_TASK_TYPE_NAME
            = "Examine - Will or Codicil to be Notated";
    public static final String EXAMINE_WITNESS_INTERVIEW_TASK_TYPE_NAME = "Examine - Witness Interview";
    public static final String EXAMINE_TRUST_CORPORATION_TASK_TYPE_NAME = "Examine - Trust Corporation";
    public static final String EXAMINE_PROVE_FOREIGN_WILL_TASK_TYPE_NAME = "Examine - Prove a foreign will";
    public static final String REVIEW_SME_REFERRAL_TASK_TYPE_NAME = "Review SME Referral";
    public static final String EXAMINE_SME_REFERRAL_TASK_TYPE_NAME = "Examine SME Referral";
    public static final String REVIEW_QA_CASE_PROBATE_TASK_TYPE_NAME = "Review QA Case - Probate";
    public static final String REVIEW_QA_CASE_INTESTACY_TASK_TYPE_NAME = "Review QA Case - Intestacy";
    public static final String REVIEW_QA_CASE_ADMON_TASK_TYPE_NAME = "Review QA Case - Admon";
    public static final String REVIEW_QA_CASE_AD_COLLIGENDA_BONA_TASK_TYPE_NAME = "Review QA Case - Ad Colligenda Bona";

    public static final String HANDLE_EVIDENCE_EVENT = "handleEvidence";
    public static final String CREATE_CASE_EVENT = "createCase";
    public static final String CREATE_CASE_PAYMENT_SUCCESS_EVENT = "createCasePaymentSuccess";
    public static final String PAYMENT_SUCCESS_APP_EVENT = "paymentSuccessApp";
    public static final String SOLICITOR_PAYMENT_SUCCESS_CASE_EVENT = "solicitorPaymentSuccessCase";
    public static final String BO_AMEND_CASE_DETAILS_FOR_AWAITING_DOCUMENTATION_EVENT
            = "boAmendCaseDetailsForAwaitingDocumentation";
    public static final String BO_AMEND_CASE_DETAILS_FOR_READY_TO_ISSUE_EVENT
            = "boAmendCaseDetailsForReadyToIssue";
    public static final String APPLY_FOR_GRANT_PAPER_APPLICATION_MAN_EVENT = "applyforGrantPaperApplicationMan";
    public static final String ATTACH_SCANNED_DOCS_EVENT = "attachScannedDocs";
    public static final String BO_RESOLVE_STOP_EVENT = "boResolveStop";
    public static final String CREATE_CHANGE_STATE_EVENT = "createChangeState";
    public static final String CANCEL_CHANGE_STATE_EVENT = "cancelChangeState";
    public static final String RESOLVE_SME_REFERRAL_EVENT = "resolveCWEscalation";
    public static final String CREATE_CASE_FROM_BULK_SCAN_EVENT = "createCaseFromBulkScan";
    public static final String BO_FAIL_QA_EVENT = "boFailQA";
    public static final String BO_REDECLARATION_SOT_FOR_CASE_STOPPED_EVENT = "boRedeclarationSoTForCaseStopped";
    public static final String BO_SELECT_FOR_QA_EVENT = "boSelectForQA";
    public static final String AUTO_SELECT_FOR_QA_CREATE_TASK_EVENT = "autoSelectForQACreateTask";
    public static final String SERVIVE_REQUEST_PAYMENT_SUCCESS_EVENT = "serviceRequestPaymentSuccess";
    public static final String BO_GENERATE_GRANT_PREVIEW_FOR_EXAMINING_EVENT = "boGenerateGrantPreviewForExamining";

    public static final String SECTION_116_SKILL_CODE = "SKILL:ABA6:Section116";
    public static final String POWER_OF_ATTORNEY_SKILL_CODE = "SKILL:ABA6:PowerOfAttorney";
    public static final String RESEAL_FOREIGN_GRANT_SKILL_CODE = "SKILL:ABA6:ResealForeignGrant";
    public static final String TRUST_CORPORATION_SKILL_CODE = "SKILL:ABA6:TrustCorporation";
    public static final String FOREIGN_DOMICILE_SKILL_CODE = "SKILL:ABA6:ForeignDomicile";

    public static final String SERVICE_REQUEST_PAYMENT_SUCCESS = "serviceRequestPaymentSuccess";

    public static final String EXAMINE_LOST_WILL_CASE_PRINTED =
            "ExamineLostWillCasePrinted";
    public static final String EXAMINE_LOST_WILL_OR_CODICIL_SKILL_CODE = "SKILL:ABA6:LostWillCodicil";

    public static final String EXAMINE_HORIZON_SCHEME_CASE_PRINTED = "ExamineHorizonSchemeCasePrinted";
    public static final String LITERARY_ESTATE_SKILL_CODE = "SKILL:ABA6:LiteraryEstate";
    public static final String LOST_WILL_CODICIL_SKILL_CODE = "SKILL:ABA6:LostWillCodicil";
    public static final String EXAMINE_HORIZON_SCHEME_TASK_TYPE_NAME = "Examine - Horizon Scheme";
    public static final String EXAMINE_HORIZON_SCHEME_SKILL_CODE = "SKILL:ABA6:HorizonScheme";

    public static final String EXAMINE_FIAT_WILL_CASE_PRINTED = "ExamineFiatWillCasePrinted";
    public static final String EXAMINE_FIAT_WILL_TASK_TYPE_NAME = "Examine - Fiat Will";
    public static final String EXAMINE_FIAT_WILL_SKILL_CODE = "SKILL:ABA6:FiatWill";

    public static final String EXAMINE_FOREIGN_DOMICILE = "ExamineForeignDomicile";
    public static final String EXAMINE_FOREIGN_DOMICILE_TASK_TYPE_NAME = "Examine - Foreign Domicile";
    public static final String EXAMINE_FOREIGN_DOMICILE_SKILL_CODE = "SKILL:ABA6:ForeignDomicile";

    public static final String EXAMINE_INCAPACITY_RULE_35_CASE_PRINTED
            = "ExamineIncapacityRule35CasePrinted";
    public static final String PROBATE_SME_SKILL_CODE = "SKILL:ABA6:ProbateSME";

    public static final String DECISION_MAKING_WORK_TYPE_PROBATE = "decision_making_work";
    public static final String RESOLVE_REGISTRAR_ESCALATION_EVENT = "boEscalateToRegistrar";
    public static final String RESOLVE_REGISTRAR_ESCALATION_REFERRALS = "ResolveRegistrarEscalationReferrals";
    public static final String RESOLVE_REGISTRAR_ESCALATION_ORDERS = "ResolveRegistrarEscalationOrders";
    public static final String RESOLVE_REGISTRAR_ESCALATION_REFERRALS_TASK_TYPE_NAME =
            "Resolve Registrar Escalation - Referrals";
    public static final String RESOLVE_REGISTRAR_ESCALATION_ORDERS_TASK_TYPE_NAME =
            "Resolve Registrar Escalation - Orders";
    public static final String REGISTRAR_ESCALATION_REASON_REFERRALS = "referrals";
    public static final String REGISTRAR_ESCALATION_REASON_ORDERS = "orders";

    public static final String EXAMINE_FOREIGN_WILL_CASE_PRINTED = "ExamineForeignWillCasePrinted";
    public static final String EXAMINE_FOREIGN_WILL_CASE_PRINTED_TASK_TYPE_NAME =
            "Examine - Prove a Foreign Will";

    public static final String REVIEW_REGISTRAR_DECISION_EVENT = "registrarsDecision";
    public static final String REVIEW_REGISTRAR_DECISION = "ReviewRegistrarDecision";
    public static final String REVIEW_REGISTRAR_DECISION_TASK_TYPE_NAME = "Review Registrar's Decision";

    public static final String RESOLVE_STOPPED_CASE = "ResolveStoppedCase";
    public static final String RESOLVE_STOPPED_CASE_TASK_TYPE_NAME = "Resolve Stopped Case";
    public static final String BO_REDECLARATION_SOT = "boWithdrawForRedeclarationSOT";
    public static final String CITIZEN_HUB_RESPONSE = "citizenHubResponse";
    public static final String BO_REDECLARATION_COMPLETE = "boRedeclarationComplete";
    public static final String BO_STOP_CASE_FOR_CASE_MATCHING_FOR_EXAMINING = "boStopCaseForCaseMatchingForExamining";
    public static final String BO_STOP_CASE_FOR_REGISTRAR_ESCALATIONS = "boStopCaseForRegistrarEscalations";
    public static final String BO_STOP_CASE_FOR_CASE_PRINTED = "boStopCaseForCasePrinted";
    public static final String RESOLVE_STOPPED_CASE_WORK_TYPE = "stopped_applications";
    public static final String REGION_NATIONAL_VALUE = "12";
    public static final String LOCATION_VALUE = "371016";
    public static final String LOCATION_NAME_VALUE = "Oxford";

    public static final String REVIEW_SPECIFIC_ACCESS_REQUEST_JUDICIARY = "reviewSpecificAccessRequestJudiciary";
    public static final String SPECIFIC_ACCESS_JUDICIARY = "specific-access-approver-judiciary";
    public static final String REVIEW_SPECIFIC_ACCESS_REQUEST_LEGAL_OPS = "reviewSpecificAccessRequestLegalOps";
    public static final String SPECIFIC_ACCESS_LEGAL_OPS = "specific-access-approver-legal-ops";
    public static final String REVIEW_SPECIFIC_ACCESS_REQUEST_ADMIN = "reviewSpecificAccessRequestAdmin";
    public static final String SPECIFIC_ACCESS_ADMIN = "specific-access-approver-admin";
    public static final String REVIEW_SPECIFIC_ACCESS_REQUEST_CTSC = "reviewSpecificAccessRequestCTSC";
    public static final String SPECIFIC_ACCESS_CTSC = "specific-access-approver-ctsc";
    public static final String REVIEW_SPECIFIC_ACCESS_REQUEST_JUDICIARY_TASK_TYPE_NAME =
            "Review Specific Access Request - Judiciary";
    public static final String REVIEW_SPECIFIC_ACCESS_REQUEST_LEGAL_OPS_TASK_TYPE_NAME =
            "Review Specific Access Request - Legal Ops";
    public static final String REVIEW_SPECIFIC_ACCESS_REQUEST_ADMIN_TASK_TYPE_NAME =
            "Review Specific Access Request - Admin";
    public static final String REVIEW_SPECIFIC_ACCESS_REQUEST_CTSC_TASK_TYPE_NAME =
            "Review Specific Access Request - CTSC";
    public static final String ACCESS_REQUESTS_WORK_TYPE = "access_requests";
    public static final String ADDITIONAL_PROPERTIES_ROLE_ASSIGNMENT_ID_VALUE = "${roleAssignmentId}";
    public static final String DESCRIPTION_SPECIFIC_ACCESS = "[Review Access Request](/role-access/${taskId}"
            + "/assignment/${roleAssignmentId}/specific-access)";
}
