package uk.gov.hmcts.probate.service.notification;

import lombok.Setter;
import org.springframework.stereotype.Service;
import uk.gov.hmcts.probate.model.NotificationType;
import uk.gov.hmcts.probate.model.ccd.EventId;
import uk.gov.hmcts.probate.model.ccd.raw.Document;
import uk.gov.hmcts.probate.service.NotificationService;
import uk.gov.hmcts.reform.ccd.client.model.CaseDetails;
import uk.gov.service.notify.NotificationClientException;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.function.Predicate;

import static uk.gov.hmcts.probate.model.Constants.NO;
import static uk.gov.hmcts.probate.model.NotificationType.HSE_REMINDER;
import static uk.gov.hmcts.probate.model.StateConstants.STATE_CASE_PRINTED;

@Service
public class HseReminderNotification implements NotificationStrategy {
    private static final String EVENT_DESCRIPTION = "HSE Reminder";
    private static final String EVENT_SUMMARY = "HSE Reminder";
    private static final String HSE_REMINDER_FAILURE_EVENT_DESCRIPTION = "Failed to send HSE reminder";
    private static final String HSE_REMINDER_FAILURE_EVENT_SUMMARY = "Failed to send HSE reminder";
    private static final String HSE_ES_QUERY_PATH = "templates/elasticsearch/caseMatching/hse_reminder_query.json";
    private static final String EVIDENCE_HANDLED_DATE = "evidenceHandledDate";
    private static final String EVIDENCE_HANDLED = "evidenceHandled";
    private final NotificationService notificationService;

    @Setter
    private LocalDate referenceDate;

    public HseReminderNotification(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Override
    public String getQueryTemplate() {
        return HSE_ES_QUERY_PATH;
    }

    @Override
    public boolean matchesType(NotificationType type) {
        return type == HSE_REMINDER;
    }

    @Override
    public Document sendNotification(CaseDetails caseDetails) throws NotificationClientException {
        return notificationService.sendHseReminderEmail(caseDetails);
    }

    @Override
    public String getEventSummary() {
        return EVENT_SUMMARY;
    }

    @Override
    public String getEventDescription() {
        return EVENT_DESCRIPTION;
    }

    @Override
    public String getFailureEventDescription() {
        return HSE_REMINDER_FAILURE_EVENT_DESCRIPTION;
    }

    @Override
    public String getFailureEventSummary() {
        return HSE_REMINDER_FAILURE_EVENT_SUMMARY;
    }

    @Override
    public EventId getEventId() {
        return EventId.AUTO_NOTIFICATION_HSE_REMINDER;
    }

    @Override
    public NotificationType getType() {
        return HSE_REMINDER;
    }

    @Override
    public Predicate<CaseDetails> accepts() {
        return cd -> cd != null
                && cd.getData() != null
                && referenceDate != null
                && STATE_CASE_PRINTED.equals(cd.getState())
                && !NO.equals(cd.getData().get(EVIDENCE_HANDLED))
                && hasEvidenceHandledOnReferenceDate(cd)
                && !CaseStopReasonHelper.isCaveatStop(cd);
    }

    @SuppressWarnings("checkstyle:CatchParameterName")
    private boolean hasEvidenceHandledOnReferenceDate(CaseDetails cd) {
        Object date = cd.getData().get(EVIDENCE_HANDLED_DATE);
        if (date == null) {
            return false;
        }
        try {
            return referenceDate.equals(LocalDate.parse(date.toString()));
        } catch (DateTimeParseException _) {
            return false;
        }
    }

}