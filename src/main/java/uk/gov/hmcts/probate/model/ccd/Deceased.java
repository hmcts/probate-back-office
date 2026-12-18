package uk.gov.hmcts.probate.model.ccd;

import lombok.Builder;
import lombok.Data;
import uk.gov.hmcts.probate.model.ccd.raw.SolsAddress;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@Builder
public class Deceased implements Serializable {

    private final String firstname;
    private final String lastname;
    private final LocalDate dateOfBirth;
    private final LocalDate dateOfDeath;
    private final SolsAddress address;
    private final String deceasedMaritalStatus;
    private final String deceasedDivorcedInEnglandOrWales;
    private final String deceasedAdoptedIn;
    private final String deceasedAdoptionInEnglandOrWales;
    private final String deceasedAdoptedOut;
    private final String deceasedAnyLivingDescendants;
    private final String deceasedAnyLivingParents;
    private final String dateOfDivorcedCPJudicially;
    private final String applicantSameParentsAsDeceased;
    private final String anyLivingWholeBloodSiblings;
    private final String anyPredeceasedWholeBloodSiblings;
    private final String anyPredeceasedWholeBloodNiecesNephews;
}
