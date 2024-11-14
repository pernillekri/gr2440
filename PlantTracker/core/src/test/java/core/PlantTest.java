package core;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The {@see core.PlantTest} class contains unit tests for the {@see core.Plant} class.
 * It ensures that the methods in the {@see core.Plant} behave as expected.
 */
public class PlantTest {

    private Plant plant1;
    private Plant plant2;
    private String token1;
    private String token2;

    /**
     * Sets up a new {@see core.Plant} instance before each test.
     */
    @BeforeEach
    public void setup() {
        plant1 = new Plant("Siri", "Monstera", 0);
        plant2 = new Plant("Stella", "Orchide", 1);
        token1 = plant1.getToken();
        token2 = plant2.getToken();
    }

    /**
     * Tests the {@link Plant#setName(String)} method to verify name assignment.
     * Ensures valid names are set correctly and invalid names throw exceptions.
     */
    @Test
    void testSetName() {
        assertEquals("Siri", plant1.getName());

        assertDoesNotThrow(() -> {
            plant1.setName("Emma");
        });
        assertEquals("Emma", plant1.getName());

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            plant1.setName("!");
        });
        assertEquals("Invalid name.", e.getLocalizedMessage());
    }

     /**
     * Tests the {@link Plant#setType(String)} method to verify plant type assignment.
     * Ensures the type is set correctly.
     */
    @Test
    void testSetType() {
        assertEquals("Monstera", plant1.getType());
        plant1.setType("Palme");
        assertEquals("Palme", plant1.getType());
    }

    /**
     * Tests the {@link Plant#setAge(int)} method to verify age assignment.
     * Ensures valid ages are set correctly and invalid ages throw exceptions.
     */
    @Test
    void testSetAge() {
        assertEquals(0, plant1.getAge());

        assertDoesNotThrow(() -> {
            plant1.setAge(12);
        });
        assertEquals(12, plant1.getAge());

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            plant1.setAge(-3);
        });
        assertEquals("Invalid age", e.getLocalizedMessage());
    }

    /**
     * Tests the {@link Plant#addWateringDay(String)} and {@link Plant#removeWateringDay(String)}
     * methods.
     * Tests adding and removing watering days for a plant.
     * Verifies that valid watering days are added and removed, and invalid operations throw exceptions.
     */
    @Test
    void testAddRemoveWateringDay() {
        assertTrue(plant1.getWateringDays().isEmpty());

        assertDoesNotThrow(() -> {
            plant1.addWateringDay("Tuesday");
        });
        assertTrue(plant1.getWateringDays().contains("Tuesday"));

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            plant1.removeWateringDay("tommorrow");
        });
        assertEquals("Watering day is invalid", e.getLocalizedMessage());

        assertDoesNotThrow(() -> {
            plant1.removeWateringDay("Monday");
        });
        e = assertThrows(IllegalArgumentException.class, () -> {
            plant1.removeWateringDay("everyday");
        });
        assertEquals("Watering day is invalid", e.getLocalizedMessage());
    }

    /**
     * Tests the {@link Plant#compareTo(Plant)} method to compare two plants.
     * Verifies that plants with the same token are equal, while others are not.
     */
    @Test
    void testCompareToPlant() {
        Plant plant3 = new Plant("Susan", "Rose", 1);
        plant3.setToken(token1);
        assertEquals(0, plant3.compareTo(plant1),
        "Expected plant1 to be less than plant2");

        assertNotEquals(0, plant3.compareTo(plant2));
    }

      /**
     * Tests the {@link Plant#setNewToken()} method to assign a new unique token.
     * Ensures that the generated token is valid and different from the initial one.
     */
    @Test
    void testSetNewToken() {
        plant1.setNewToken();
        String token = plant1.getToken();
        assertNotNull(token);
        assertTrue(isValidUUID(token));
    }

    /**
     * Tests setting a custom token with {@link Plant#setToken(String)}.
     * Verifies valid tokens are set, while invalid tokens throw exceptions.
     */
    @Test
    void testSetToken() {
        String validToken = generateTestUUID();
        plant1.setToken(validToken);
        assertEquals(validToken, plant1.getToken());

        //Test with null token:
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            plant1.setToken(null);
        });
        assertEquals("token can not be null", e.getMessage());
    }

     /**
     * Tests retrieving the token with {@link Plant#getToken()}.
     * Ensures that the correct token is returned.
     */
    @Test
    void testGetToken() {
        String validToken = generateTestUUID();
        plant1.setToken(validToken);
        assertEquals(validToken, plant1.getToken());
    }

    /**
     * Tests the equals method of the Plant class, verifying that two Plant
     * instances with the same properties are equal, and different types or tokens
     * are not considered equal.
     */
    @Test
    void testEquals() {
        Plant plant3 = new Plant("Susan", "Rose", 1);
        Plant plant4 = new Plant("Susan", "Rose", 1);
        Profile test = new Profile("Test Person", 12, "Username", "1234");

        while (plant3.getToken().equals(plant4.getToken())) {
            plant4.setNewToken();
        }
        assertTrue(plant1.equals(plant1));
        assertFalse(plant1.equals(plant2));
        assertFalse(plant4.equals(plant3));
        assertFalse(plant4.equals(test));

        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            plant4.equals(null);
        });
        assertEquals("Invalid input", e.getMessage());
    }

    /**
     * Tests the hashCode method of the Plant class, ensuring that Plant instances
     * with the same properties generate the same hash code.
     */
    @Test
    void testHashcode() {
        Plant plant3 = new Plant("Siri", "Monstera", 0);
        plant3.setToken(token1);
        assertEquals(plant3.hashCode(), plant1.hashCode());
        assertNotEquals(plant1.hashCode(), plant2.hashCode());
    }

    /**
     * Tests adding a watering day to a Plant, ensuring it accepts valid days and
     * throws an exception for invalid days.
     */
    @Test
    void testAddWateringDay() {
        plant1.addWateringDay("Friday");
        assertTrue(plant1.getWateringDays().contains("Friday"));
        assertEquals(1, plant1.getWateringDays().size());

        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            plant1.addWateringDay("invalid");
        });
        assertEquals("Watering day is invalid", e.getMessage());

        assertDoesNotThrow(() -> plant1.addWateringDay("Friday"));
        assertEquals(1, plant1.getWateringDays().size());
    }

    /**
     * Tests removing a watering day from a Plant, ensuring valid days are removed
     * correctly, and an exception is thrown for invalid days.
     */
    @Test
    void testRemoveWateringDay() {
        plant1.addWateringDay("Monday");
        plant1.removeWateringDay("Monday");
        assertEquals(0, plant1.getWateringDays().size());
        assertFalse(plant1.hasWateringDays());

        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            plant1.removeWateringDay("invalid");
        });
        assertEquals("Watering day is invalid", e.getMessage());

        assertDoesNotThrow(() -> plant1.removeWateringDay("Friday"));
    }

    /**
     * Tests the hasWateringDays method of the Plant class to verify that it
     * correctly identifies if there are watering days set.
     */
    @Test
    void testHasWateringDays() {
        assertFalse(plant1.hasWateringDays());
        plant1.addWateringDay("Sunday");
        assertTrue(plant1.hasWateringDays());
    }

    /**
     * Helper method to validate if a string is a properly formatted UUID.
     *
     * @param token the token to validate
     * @return true if the token is a valid UUID, false otherwise
     */
    private boolean isValidUUID(String token) {
        try {
            UUID.fromString(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Helper method to generate a random UUID string for testing purposes.
     *
     * @return a randomly generated UUID as a string
     */
    private String generateTestUUID() {
        return UUID.randomUUID().toString();
    }
}
