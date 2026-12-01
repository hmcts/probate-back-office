package uk.gov.hmcts.probate.validator;

import org.junit.jupiter.api.Test;
import org.mockito.MockMakers;
import uk.gov.hmcts.probate.exception.BusinessValidationException;
import uk.gov.hmcts.probate.model.ccd.raw.request.CallbackRequest;
import uk.gov.hmcts.probate.model.ccd.raw.request.CaseData;
import uk.gov.hmcts.probate.model.ccd.raw.request.CaseDetails;

import static org.hamcrest.MatcherAssert.assertThat;
import static  org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.sameInstance;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.withSettings;

class UnsubmittedSolsDigitalCaseValidatorTest {

    UnsubmittedSolsDigitalCaseValidator validator = new UnsubmittedSolsDigitalCaseValidator();

    @Test
    void validateMissingApplicationSubmittedDateReturnsTrue() {
        final CallbackRequest requestMock = mock();
        final CaseDetails detailsMock = mock();
        final CaseData dataMock = mock(withSettings().mockMaker(MockMakers.SUBCLASS));

        when(requestMock.getCaseDetails())
                .thenReturn(detailsMock);

        when(detailsMock.getData())
                .thenReturn(dataMock);
        when(detailsMock.getId())
                .thenReturn(1L);
        when(detailsMock.getState())
                .thenReturn("SomeState");

        final Boolean actual = validator.validate(requestMock);

        assertAll(
                () -> assertThat(actual, is(true)),
                () -> verify(dataMock).getApplicationSubmittedDate());
    }

    @Test
    void validateWithApplicationSubmittedDateThrows() {
        final CallbackRequest requestMock = mock();
        final CaseDetails detailsMock = mock();
        final CaseData dataMock = mock(withSettings().mockMaker(MockMakers.SUBCLASS));

        when(requestMock.getCaseDetails())
                .thenReturn(detailsMock);

        when(detailsMock.getData())
                .thenReturn(dataMock);
        when(detailsMock.getId())
                .thenReturn(1L);
        when(detailsMock.getState())
                .thenReturn("SomeState");

        when(dataMock.getApplicationSubmittedDate())
                .thenReturn("SomeDate");

        final BusinessValidationException actual = assertThrows(
                BusinessValidationException.class,
                () -> validator.validate(requestMock));

        assertAll(
                () -> assertThat(actual.getUserMessage(), sameInstance(UnsubmittedSolsDigitalCaseValidator.USER_MESSAGE)),
                () -> verify(dataMock).getApplicationSubmittedDate());
    }

}
