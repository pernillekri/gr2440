package core;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The {@see core.PlantTest} class contains unit tests for the {@see core.Plant} class.
 * It ensures that the methods in the {@see core.Plant} behave as expected.
 */
public class PlantTest {

    private Plant plant;

    /**
     * Sets up a new {@see core.Plant} instance before each test.
     */
    @BeforeEach
    public void setup() {
        plant = new Plant("Siri", "Monstera", 0);
    }

    @Test
    void testSetName() {
        assertEquals("Siri", plant.getName());

        assertDoesNotThrow(() -> {
            plant.setName("Emma");
        });
        assertEquals("Emma", plant.getName());

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            plant.setName("!");
        });
        assertEquals("Invalid name.", e.getLocalizedMessage());
    }

    @Test
    void testSetType() {
        assertEquals("Monstera", plant.getType());
        plant.setType("Palme");
        assertEquals("Palme", plant.getType());
    }

    @Test
    void testSetAge() {
        assertEquals(0, plant.getAge());

        assertDoesNotThrow(() -> {
            plant.setAge(12);
        });
        assertEquals(12, plant.getAge());

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            plant.setAge(-3);
        });
        assertEquals("Invalid age", e.getLocalizedMessage());
    }

    @Test
    void testAddRemoveWateringDay() {
        assertTrue(plant.getWateringDays().isEmpty());

        assertDoesNotThrow(() -> {
            plant.addWateringDay("Tuesday");
        });
        assertTrue(plant.getWateringDays().contains("Tuesday"));

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            plant.removeWateringDay("tommorrow");
        });
        assertEquals("Watering day is invalid", e.getLocalizedMessage());

        assertDoesNotThrow(() -> {
            plant.removeWateringDay("Monday");
        });
        e = assertThrows(IllegalArgumentException.class, () -> {
            plant.removeWateringDay("everyday");
        });
        assertEquals("Watering day is invalid", e.getLocalizedMessage());
    }

}
