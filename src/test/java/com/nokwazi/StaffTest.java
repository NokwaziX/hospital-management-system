package za.co.wethinkcode;

import za.co.wethinkcode.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StaffTest {
    private Doctor doctor;
    private Nurse  nurse;

    @BeforeEach
    void setUp() {
        doctor = new Doctor("Dave", "Sithole", "dave@hospital.com", "071 000 0004",
                "E001", 5, "Cardiology", "MP123456", "Mon-Fri 08:00-17:00");
        nurse  = new Nurse("Eve", "Khumalo", "eve@hospital.com", "071 000 0005",
                "E002", 3, "ICU", "Night shift");
    }

    @Test
    void staffIsSubclassOfPerson() {
        assertInstanceOf(Person.class, doctor);
        assertInstanceOf(Person.class, nurse);
    }

    @Test
    void employeeIdReturnsCorrectId() {
        assertEquals("E001", doctor.employeeId());
        assertEquals("E002", nurse.employeeId());
    }

    @Test
    void yearsOfServiceReturnsCorrectValue() {
        assertEquals(5, doctor.yearsOfService());
        assertEquals(3, nurse.yearsOfService());
    }

    @Test
    void updateYearsOfServiceUpdatesValue() {
        doctor.updateYearsOfService(8);
        assertEquals(8, doctor.yearsOfService());
    }

    @Test
    void updateYearsOfServiceThrowsForNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> doctor.updateYearsOfService(-1));
    }

    @Test
    void updateYearsOfServiceAllowsZero() {
        assertDoesNotThrow(() -> nurse.updateYearsOfService(0));
        assertEquals(0, nurse.yearsOfService());
    }

    @Test
    void staffToStringContainsEmployeeId() {
        assertTrue(doctor.toString().contains("E001"));
    }

    @Test
    void doctorIsSubclassOfStaff() {
        assertInstanceOf(Staff.class, doctor);
    }

    @Test
    void doctorImplementsSchedulable() {
        assertInstanceOf(Schedulable.class, doctor);
    }

    @Test
    void doctorMonthlySalaryIncludesYearsBonus() {
        double expected = Doctor.BASE_SALARY + (5 * Doctor.SALARY_PER_YEAR);
        assertEquals(expected, doctor.monthlySalary(), 0.001);
    }

    @Test
    void doctorMonthlySalaryUpdatesWithYearsOfService() {
        doctor.updateYearsOfService(10);
        double expected = Doctor.BASE_SALARY + (10 * Doctor.SALARY_PER_YEAR);
        assertEquals(expected, doctor.monthlySalary(), 0.001);
    }

    @Test
    void doctorDutiesCorrect() {
        assertEquals("Patient diagnosis, treatment, and ward rounds", doctor.duties());
    }

    @Test
    void doctorRoleIncludesSpecialisation() {
        assertEquals("Doctor (Cardiology)", doctor.role());
    }

    @Test
    void doctorSpecialisationCorrect() {
        assertEquals("Cardiology", doctor.specialisation());
    }

    @Test
    void doctorUpdateSpecialisationUpdatesRole() {
        doctor.updateSpecialisation("Neurology");
        assertEquals("Neurology", doctor.specialisation());
        assertEquals("Doctor (Neurology)", doctor.role());
    }

    @Test
    void doctorLicenseNumberCorrect() {
        assertEquals("MP123456", doctor.medicalLicenseNumber());
    }

    @Test
    void doctorScheduleCorrect() {
        assertEquals("Mon-Fri 08:00-17:00", doctor.getSchedule());
    }

    @Test
    void doctorUpdateScheduleUpdatesValue() {
        doctor.updateSchedule("Mon-Wed 07:00-19:00");
        assertEquals("Mon-Wed 07:00-19:00", doctor.getSchedule());
    }

    @Test
    void doctorToStringContainsSpecialisationAndLicense() {
        String result = doctor.toString();
        assertTrue(result.contains("Cardiology"));
        assertTrue(result.contains("MP123456"));
    }

    @Test
    void nurseIsSubclassOfStaff() {
        assertInstanceOf(Staff.class, nurse);
    }

    @Test
    void nurseImplementsSchedulable() {
        assertInstanceOf(Schedulable.class, nurse);
    }

    @Test
    void nurseMonthlySalaryIncludesYearsBonus() {
        double expected = Nurse.BASE_SALARY + (3 * Nurse.SALARY_PER_YEAR);
        assertEquals(expected, nurse.monthlySalary(), 0.001);
    }

    @Test
    void nurseDutiesCorrect() {
        assertEquals("Patient care, medication administration, and vital monitoring",
                nurse.duties());
    }

    @Test
    void nurseRoleIncludesWard() {
        assertEquals("Nurse (ICU ward)", nurse.role());
    }

    @Test
    void nurseWardCorrect() {
        assertEquals("ICU", nurse.ward());
    }

    @Test
    void nurseUpdateWardUpdatesRole() {
        nurse.updateWard("Maternity");
        assertEquals("Maternity", nurse.ward());
        assertEquals("Nurse (Maternity ward)", nurse.role());
    }

    @Test
    void nurseScheduleCorrect() {
        assertEquals("Night shift", nurse.getSchedule());
    }

    @Test
    void nurseUpdateScheduleUpdatesValue() {
        nurse.updateSchedule("Day shift");
        assertEquals("Day shift", nurse.getSchedule());
    }

    @Test
    void nurseToStringContainsWard() {
        assertTrue(nurse.toString().contains("ICU"));
    }

    @Test
    void salariesAreDifferentAcrossTypes() {
        assertNotEquals(doctor.monthlySalary(), nurse.monthlySalary());
    }
}
