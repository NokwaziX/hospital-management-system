package za.co.wethinkcode;

import za.co.wethinkcode.model.*;
import za.co.wethinkcode.service.HospitalManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HospitalManagerTest {
    private HospitalManager  hospital;
    private GeneralPatient   general;
    private PrivatePatient   privateP;
    private EmergencyPatient emergency;
    private Doctor           doctor;
    private Nurse            nurse;

    @BeforeEach
    void setUp() {
        hospital  = new HospitalManager("WeThinkCode Hospital");
        general   = new GeneralPatient("Alice",  "Dlamini", "alice@email.com",  "071 000 0001", "P001");
        privateP  = new PrivatePatient("Bob",    "Nkosi",   "bob@email.com",    "071 000 0002", "P002", "Discovery");
        emergency = new EmergencyPatient("Carol","Botha",   "carol@email.com",  "071 000 0003", "P003", 2);
        doctor    = new Doctor("Dave", "Sithole", "dave@hospital.com", "071 000 0004", "E001", 5, "Cardiology", "MP123456", "Mon-Fri 08:00-17:00");
        nurse     = new Nurse("Eve",  "Khumalo", "eve@hospital.com",  "071 000 0005", "E002", 3, "ICU", "Night shift");
    }

    @Test
    void hospitalNameReturnsCorrectName() {
        assertEquals("WeThinkCode Hospital", hospital.hospitalName());
    }

    @Test
    void addPatientIncreasesCount() {
        hospital.addPatient(general);
        assertEquals(1, hospital.patients().size());
    }

    @Test
    void patientsReturnsUnmodifiableView() {
        hospital.addPatient(general);
        assertThrows(UnsupportedOperationException.class,
                () -> hospital.patients().add(privateP));
    }

    @Test
    void findPatientReturnsCorrectPatient() {
        hospital.addPatient(general);
        hospital.addPatient(privateP);
        Patient found = hospital.findPatient("P001");
        assertNotNull(found);
        assertEquals("Alice", found.firstName());
    }

    @Test
    void findPatientReturnsNullForUnknownId() {
        assertNull(hospital.findPatient("UNKNOWN"));
    }

    @Test
    void removePatientDecreasesCount() {
        hospital.addPatient(general);
        hospital.addPatient(privateP);
        hospital.removePatient("P001");
        assertEquals(1, hospital.patients().size());
    }

    @Test
    void removePatientThrowsForUnknownId() {
        assertThrows(IllegalArgumentException.class,
                () -> hospital.removePatient("UNKNOWN"));
    }

    @Test
    void admittedPatientsReturnsOnlyAdmitted() {
        hospital.addPatient(general);
        hospital.addPatient(privateP);
        privateP.setAdmitted(false);
        assertEquals(1, hospital.admittedPatients().size());
        assertEquals("P001", hospital.admittedPatients().get(0).patientId());
    }

    @Test
    void admittedPatientsReturnsAllWhenAllAdmitted() {
        hospital.addPatient(general);
        hospital.addPatient(privateP);
        hospital.addPatient(emergency);
        assertEquals(3, hospital.admittedPatients().size());
    }

    @Test
    void addStaffIncreasesCount() {
        hospital.addStaff(doctor);
        assertEquals(1, hospital.staffList().size());
    }

    @Test
    void staffListReturnsUnmodifiableView() {
        hospital.addStaff(doctor);
        assertThrows(UnsupportedOperationException.class,
                () -> hospital.staffList().add(nurse));
    }

    @Test
    void findStaffReturnsCorrectStaff() {
        hospital.addStaff(doctor);
        hospital.addStaff(nurse);
        Staff found = hospital.findStaff("E002");
        assertNotNull(found);
        assertEquals("Eve", found.firstName());
    }

    @Test
    void findStaffReturnsNullForUnknownId() {
        assertNull(hospital.findStaff("UNKNOWN"));
    }

    @Test
    void totalDailyPatientRevenueSumsAdmittedPatients() {
        hospital.addPatient(general);
        hospital.addPatient(privateP);
        hospital.addPatient(emergency);
        double expected = GeneralPatient.DAILY_RATE + PrivatePatient.DAILY_RATE + EmergencyPatient.DAILY_RATE;
        assertEquals(expected, hospital.totalDailyPatientRevenue(), 0.001);
    }

    @Test
    void totalDailyPatientRevenueExcludesDischargedPatients() {
        hospital.addPatient(general);
        hospital.addPatient(privateP);
        privateP.setAdmitted(false);
        assertEquals(GeneralPatient.DAILY_RATE, hospital.totalDailyPatientRevenue(), 0.001);
    }

    @Test
    void totalDailyPatientRevenueIsZeroWithNoPatients() {
        assertEquals(0.0, hospital.totalDailyPatientRevenue(), 0.001);
    }

    @Test
    void totalMonthlyStaffCostSumsAllSalaries() {
        hospital.addStaff(doctor);
        hospital.addStaff(nurse);
        double expected = doctor.monthlySalary() + nurse.monthlySalary();
        assertEquals(expected, hospital.totalMonthlyStaffCost(), 0.001);
    }

    @Test
    void totalMonthlyStaffCostIsZeroWithNoStaff() {
        assertEquals(0.0, hospital.totalMonthlyStaffCost(), 0.001);
    }

    @Test
    void printAllRolesDoesNotThrow() {
        hospital.addPatient(general);
        hospital.addStaff(doctor);
        assertDoesNotThrow(() -> hospital.printAllRoles());
    }
}
