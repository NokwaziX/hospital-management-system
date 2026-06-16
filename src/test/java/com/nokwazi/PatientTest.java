package za.co.wethinkcode;

import za.co.wethinkcode.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PatientTest {
    private GeneralPatient   general;
    private PrivatePatient   privateP;
    private EmergencyPatient emergency;

    @BeforeEach
    void setUp() {
        general   = new GeneralPatient("Alice",  "Dlamini", "alice@email.com",  "071 000 0001", "P001");
        privateP  = new PrivatePatient("Bob",    "Nkosi",   "bob@email.com",    "071 000 0002", "P002", "Discovery");
        emergency = new EmergencyPatient("Carol","Botha",   "carol@email.com",  "071 000 0003", "P003", 2);
    }

    @Test
    void patientDefaultsAdmittedToTrue() {
        assertTrue(general.isAdmitted());
        assertTrue(privateP.isAdmitted());
        assertTrue(emergency.isAdmitted());
    }

    @Test
    void setAdmittedUpdatesValue() {
        general.setAdmitted(false);
        assertFalse(general.isAdmitted());
        general.setAdmitted(true);
        assertTrue(general.isAdmitted());
    }

    @Test
    void patientIdReturnsCorrectId() {
        assertEquals("P001", general.patientId());
        assertEquals("P002", privateP.patientId());
        assertEquals("P003", emergency.patientId());
    }

    @Test
    void patientIsSubclassOfPerson() {
        assertInstanceOf(Person.class, general);
        assertInstanceOf(Person.class, privateP);
        assertInstanceOf(Person.class, emergency);
    }

    @Test
    void generalPatientDailyRateCorrect() {
        assertEquals(GeneralPatient.DAILY_RATE, general.dailyRate(), 0.001);
    }

    @Test
    void generalPatientWardTypeCorrect() {
        assertEquals("General ward", general.wardType());
    }

    @Test
    void generalPatientRoleCorrect() {
        assertEquals("General Patient", general.role());
    }

    @Test
    void generalPatientToStringContainsRole() {
        assertTrue(general.toString().contains("General Patient"));
    }

    @Test
    void privatePatientDailyRateCorrect() {
        assertEquals(PrivatePatient.DAILY_RATE, privateP.dailyRate(), 0.001);
    }

    @Test
    void privatePatientWardTypeCorrect() {
        assertEquals("Private ward", privateP.wardType());
    }

    @Test
    void privatePatientRoleCorrect() {
        assertEquals("Private Patient", privateP.role());
    }

    @Test
    void privatePatientMedicalAidProviderCorrect() {
        assertEquals("Discovery", privateP.medicalAidProvider());
    }

    @Test
    void privatePatientUpdateMedicalAidProviderUpdatesValue() {
        privateP.updateMedicalAidProvider("Momentum");
        assertEquals("Momentum", privateP.medicalAidProvider());
    }

    @Test
    void privatePatientToStringContainsMedicalAid() {
        assertTrue(privateP.toString().contains("Discovery"));
    }

    @Test
    void emergencyPatientDailyRateCorrect() {
        assertEquals(EmergencyPatient.DAILY_RATE, emergency.dailyRate(), 0.001);
    }

    @Test
    void emergencyPatientWardTypeCorrect() {
        assertEquals("Emergency ward", emergency.wardType());
    }

    @Test
    void emergencyPatientRoleIncludesTriageLevel() {
        assertEquals("Emergency Patient (Triage 2)", emergency.role());
    }

    @Test
    void emergencyPatientTriageLevelCorrect() {
        assertEquals(2, emergency.triageLevel());
    }

    @Test
    void emergencyPatientUpdateTriageLevelUpdatesValue() {
        emergency.updateTriageLevel(4);
        assertEquals(4, emergency.triageLevel());
        assertEquals("Emergency Patient (Triage 4)", emergency.role());
    }

    @Test
    void emergencyPatientTriageLevelThrowsForInvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> emergency.updateTriageLevel(0));
        assertThrows(IllegalArgumentException.class, () -> emergency.updateTriageLevel(6));
    }

    @Test
    void emergencyPatientToStringContainsTriageLevel() {
        assertTrue(emergency.toString().contains("2"));
    }

    @Test
    void dailyRatesAreDistinctAcrossTypes() {
        assertNotEquals(GeneralPatient.DAILY_RATE,   PrivatePatient.DAILY_RATE);
        assertNotEquals(GeneralPatient.DAILY_RATE,   EmergencyPatient.DAILY_RATE);
        assertNotEquals(PrivatePatient.DAILY_RATE,   EmergencyPatient.DAILY_RATE);
    }
}
