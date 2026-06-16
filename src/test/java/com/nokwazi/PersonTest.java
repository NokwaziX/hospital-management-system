// ===== PersonTest.java =====
package za.co.wethinkcode;

import za.co.wethinkcode.model.GeneralPatient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {
    private GeneralPatient person;

    @BeforeEach
    void setUp() {
        person = new GeneralPatient("Alice", "Dlamini", "alice@email.com", "071 000 0001", "P001");
    }

    @Test
    void constructorSetsAllFields() {
        assertEquals("Alice",           person.firstName());
        assertEquals("Dlamini",         person.lastName());
        assertEquals("alice@email.com", person.email());
        assertEquals("071 000 0001",    person.phoneNumber());
    }

    @Test
    void fullNameReturnsCombinedName() {
        assertEquals("Alice Dlamini", person.fullName());
    }

    @Test
    void addEmailUpdatesValue() {
        person.addEmail("new@email.com");
        assertEquals("new@email.com", person.email());
    }

    @Test
    void addPhoneNumberUpdatesValue() {
        person.addPhoneNumber("082 111 2222");
        assertEquals("082 111 2222", person.phoneNumber());
    }

    @Test
    void roleIsImplementedByConcreteClass() {
        assertNotNull(person.role());
        assertFalse(person.role().isBlank());
    }

    @Test
    void toStringContainsFullNameAndEmail() {
        String result = person.toString();
        assertTrue(result.contains("Alice"));
        assertTrue(result.contains("Dlamini"));
        assertTrue(result.contains("alice@email.com"));
    }
}
