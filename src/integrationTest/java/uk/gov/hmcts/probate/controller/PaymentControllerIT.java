package uk.gov.hmcts.probate.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import uk.gov.hmcts.probate.service.ccd.AuditEventService;
import uk.gov.hmcts.probate.model.ccd.raw.response.AuditEvent;
import uk.gov.hmcts.probate.security.SecurityDTO;
import uk.gov.hmcts.probate.model.ccd.EventId;
import java.util.Optional;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import uk.gov.hmcts.probate.security.SecurityUtils;
import uk.gov.hmcts.probate.service.payments.PaymentsService;
import uk.gov.hmcts.probate.util.TestUtils;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
class PaymentControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TestUtils testUtils;

    @MockitoBean
    private PaymentsService paymentsService;

    @MockitoBean
    private SecurityUtils authS2sUtil;

    @Autowired
    private WebApplicationContext webApplicationContext;


    @MockitoBean
    private AuditEventService auditEventService;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void shouldInvokeSolicitorGrantPaymentCallback() throws Exception {

        String solicitorPaymentCallbackPayload = testUtils.getStringFromFile("solicitorPaymentCallbackPayload.json");
        when(authS2sUtil.checkIfServiceIsAllowed(anyString())).thenReturn(true);

        mockMvc.perform(put("/payment/gor-payment-request-update")
                        .header("ServiceAuthorization", "AUTH_TOKEN")
                        .content(solicitorPaymentCallbackPayload)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void shouldInvokeSolicitorCaveatPaymentCallback() throws Exception {

        String solicitorPaymentCallbackPayload = testUtils.getStringFromFile("solicitorPaymentCallbackPayload.json");
        when(authS2sUtil.checkIfServiceIsAllowed(anyString())).thenReturn(true);

        mockMvc.perform(put("/payment/caveat-payment-request-update")
                        .header("ServiceAuthorization", "AUTH_TOKEN")
                        .content(solicitorPaymentCallbackPayload)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @ParameterizedTest
    @CsvSource({
        "CaseCreated,,CasePrinted,Yes",
        "SolAppUpdated,,SolAppUpdated,Yes",
        "CasePrinted,,CasePrinted,No",
        "BOCaseMatchingExamining,,BOCaseMatchingExamining,No",
        "Dormant,CaseCreated,CasePrinted,Yes",
        "Dormant,SolAppUpdated,SolAppUpdated,No",
        "Dormant,BOCaseMatchingExamining,BOCaseMatchingExamining,No"
    })
    void shouldApplyPaymentStateAndEvidenceRules(String current, String previous,
                                                 String expected, String evidence) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode payload = (ObjectNode) mapper.readTree(testUtils.getStringFromFile("taskListUpdatePayload.json"));
        ObjectNode details = (ObjectNode) payload.get("case_details");
        ObjectNode data = (ObjectNode) details.get("case_data");
        data.put("applicationType", "Solicitor");
        data.put("evidenceHandled", "Yes");
        data.put("paymentTaken", "Yes");
        ObjectNode before = details.deepCopy();
        before.put("state", current);
        payload.set("case_details_before", before);
        details.put("state", "CasePrinted");
        payload.put("event_id", "serviceRequestPaymentSuccess");
        if (previous != null) {
            when(authS2sUtil.getSecurityDTO()).thenReturn(SecurityDTO.builder()
                    .authorisation("user").serviceAuthorisation("service").build());
            when(auditEventService.getPreviousAuditEventOfByEventId(anyString(), eq(EventId.MAKE_CASE_DORMANT),
                    eq("user"), eq("service"))).thenReturn(Optional.of(AuditEvent.builder().stateId(previous).build()));
        }
        mockMvc.perform(post("/payment/update-tasklist")
                        .contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(payload)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.state").value(expected))
                .andExpect(jsonPath("$.data.evidenceHandled").value(evidence));
    }

}
