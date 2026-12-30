package uk.gov.hmcts.probate.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import uk.gov.hmcts.probate.exception.model.InvalidTokenException;
import uk.gov.hmcts.probate.model.ccd.CcdCaseType;
import uk.gov.hmcts.probate.model.ccd.raw.request.CallbackRequest;
import uk.gov.hmcts.probate.model.ccd.raw.response.CallbackResponse;
import uk.gov.hmcts.probate.model.payments.PaymentStatusReponse;
import uk.gov.hmcts.probate.model.payments.servicerequest.ServiceRequestUpdateResponseDto;
import uk.gov.hmcts.probate.security.SecurityUtils;
import uk.gov.hmcts.probate.service.payments.PaymentsService;
import uk.gov.hmcts.probate.service.payments.PaymentTransitionResolver;
import uk.gov.hmcts.probate.model.ccd.raw.request.CaseDetails;
import uk.gov.hmcts.probate.transformer.CallbackResponseTransformer;
import uk.gov.hmcts.probate.transformer.CaseDataTransformer;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class PaymentControllerUnitTest {

    @Mock
    private PaymentsService paymentsServiceMock;

    @Mock
    private CallbackResponseTransformer callbackResponseTransformerMock;

    @Mock
    private ServiceRequestUpdateResponseDto serviceRequestUpdateResponseDtoMock;

    @Mock
    private CaseDataTransformer caseDataTransformerMock;

    @Mock
    private CallbackRequest request;

    @Mock
    private CallbackResponse callbackResponse;
    @Mock
    private SecurityUtils authS2sUtil;

    @Mock
    private PaymentTransitionResolver paymentTransitionResolver;

    @InjectMocks
    private PaymentController underTest;

    private static final String s2sAuthToken = "s2sAuthToken";

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldDoGorServiceRequestUpdate() throws InvalidTokenException {
        when(authS2sUtil.checkIfServiceIsAllowed(s2sAuthToken)).thenReturn(true);
        ResponseEntity<PaymentStatusReponse> response = underTest
                                                        .doGorServiceRequestUpdate(s2sAuthToken,
                                                                serviceRequestUpdateResponseDtoMock);
        verify(paymentsServiceMock)
                .updateCaseFromServiceRequest(serviceRequestUpdateResponseDtoMock, CcdCaseType.GRANT_OF_REPRESENTATION);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("success", response.getBody().status);
    }

    @Test
    void shouldDoCaveatServiceRequestUpdate() throws InvalidTokenException {
        when(authS2sUtil.checkIfServiceIsAllowed(s2sAuthToken)).thenReturn(true);
        ResponseEntity<PaymentStatusReponse> response = underTest
                .doCaveatServiceRequestUpdate(s2sAuthToken, serviceRequestUpdateResponseDtoMock);
        verify(paymentsServiceMock)
                .updateCaseFromServiceRequest(serviceRequestUpdateResponseDtoMock, CcdCaseType.CAVEAT);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("success", response.getBody().status);
    }

    @Test
    void shouldUpdateTaskList() {
        when(request.getEventId()).thenReturn("anotherEvent");

        when(callbackResponseTransformerMock
                .updateTaskList(request, Optional.empty()))
                .thenReturn(callbackResponse);

        ResponseEntity<CallbackResponse> response =
                underTest.updateTaskList(request);

        verify(callbackResponseTransformerMock).updateTaskList(request, Optional.empty());
        verifyNoInteractions(caseDataTransformerMock, paymentTransitionResolver);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(callbackResponse, response.getBody());
    }

    @Test
    void shouldUseOriginalStateForSuccessfulPayment() {
        var before = new CaseDetails(null, null, 1L);
        before.setState("BOCaseMatchingExamining");

        var after = new CaseDetails(null, null, 1L);
        after.setState("CasePrinted");

        var transition = new PaymentTransitionResolver.Transition(
                "BOCaseMatchingExamining", false, true);

        when(request.getEventId())
                .thenReturn("serviceRequestPaymentSuccess");

        when(request.getCaseDetailsBefore()).thenReturn(before);
        when(request.getCaseDetails()).thenReturn(after);

        when(paymentTransitionResolver.resolve(1L, before.getState()))
                .thenReturn(transition);

        var result = CallbackResponse.builder().build();

        when(callbackResponseTransformerMock
                .updateTaskList(request, Optional.empty()))
                .thenReturn(result);

        var response = underTest.updateTaskList(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());

        assertEquals("BOCaseMatchingExamining", after.getState());

        verify(paymentTransitionResolver)
                .resolve(1L, "BOCaseMatchingExamining");

        verify(caseDataTransformerMock)
                .transformCaseDataForServiceRequestCallback(
                        request, transition);

        verify(callbackResponseTransformerMock)
                .updateTaskList(request, Optional.empty());
    }

    @Test
    void shouldReturnForbiddenWhenServiceNotAllowedAndGorServiceRequest() throws InvalidTokenException {
        when(authS2sUtil.checkIfServiceIsAllowed(s2sAuthToken)).thenReturn(false);
        ResponseEntity<PaymentStatusReponse> response = underTest
                .doGorServiceRequestUpdate(s2sAuthToken,
                        serviceRequestUpdateResponseDtoMock);
        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
    }

    @Test
    void shouldReturnForbiddenWhenServiceNotAllowedAndCaveatServiceRequest() throws InvalidTokenException {
        when(authS2sUtil.checkIfServiceIsAllowed(s2sAuthToken)).thenReturn(false);
        ResponseEntity<PaymentStatusReponse> response = underTest
                .doCaveatServiceRequestUpdate(s2sAuthToken,
                        serviceRequestUpdateResponseDtoMock);
        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
    }

    @Test
    void shouldThrowWhenS2sTokenIsMissingOrInvalidWithGorServiceRequest() {
        when(underTest.doGorServiceRequestUpdate(s2sAuthToken,
                        serviceRequestUpdateResponseDtoMock)).thenThrow(InvalidTokenException.class);
        ResponseEntity<PaymentStatusReponse> response = underTest
                .doGorServiceRequestUpdate(s2sAuthToken,
                        serviceRequestUpdateResponseDtoMock);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void shouldThrowWhenS2sTokenIsMissingOrInvalidWithCaveatServiceRequest() {
        when(underTest.doCaveatServiceRequestUpdate(s2sAuthToken,
                serviceRequestUpdateResponseDtoMock)).thenThrow(InvalidTokenException.class);
        ResponseEntity<PaymentStatusReponse> response = underTest
                .doCaveatServiceRequestUpdate(s2sAuthToken,
                        serviceRequestUpdateResponseDtoMock);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }
}
