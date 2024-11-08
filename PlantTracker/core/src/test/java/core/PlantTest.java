// package core;

// import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertFalse;
// import static org.junit.jupiter.api.Assertions.assertNotEquals;
// import static org.junit.jupiter.api.Assertions.assertNotNull;
// import static org.junit.jupiter.api.Assertions.assertThrows;
// import static org.junit.jupiter.api.Assertions.assertTrue;
// import java.util.UUID;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;

// /**
//  * The {@see core.PlantTest} class contains unit tests for the {@see core.Plant} class.
//  * It ensures that the methods in the {@see core.Plant} behave as expected.
//  */
// public class PlantTest {

//     private Plant plant1;
//     private Plant plant2;
//     private String token1;
//     private String token2;

//     /**
//      * Sets up a new {@see core.Plant} instance before each test.
//      */
//     @BeforeEach
//     public void setup() {
//         plant1 = new Plant("Siri", "Monstera", 0);
//         plant2 = new Plant("Stella", "Orchide", 1);
//         token1 = plant1.getToken();
//         token2 = plant2.getToken();
//     }

//     @Test
//     void testSetName() {
//         assertEquals("Siri", plant1.getName());

//         assertDoesNotThrow(() -> {
//             plant1.setName("Emma");
//         });
//         assertEquals("Emma", plant1.getName());

//         IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
//             plant1.setName("!");
//         });
//         assertEquals("Invalid name.", e.getLocalizedMessage());
//     }

//     @Test
//     void testSetType() {
//         assertEquals("Monstera", plant1.getType());
//         plant1.setType("Palme");
//         assertEquals("Palme", plant1.getType());
//     }

//     @Test
//     void testSetAge() {
//         assertEquals(0, plant1.getAge());

//         assertDoesNotThrow(() -> {
//             plant1.setAge(12);
//         });
//         assertEquals(12, plant1.getAge());

//         IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
//             plant1.setAge(-3);
//         });
//         assertEquals("Invalid age", e.getLocalizedMessage());
//     }

//     @Test
//     void testAddRemoveWateringDay() {
//         assertTrue(plant1.getWateringDays().isEmpty());

//         assertDoesNotThrow(() -> {
//             plant1.addWateringDay("Tuesday");
//         });
//         assertTrue(plant1.getWateringDays().contains("Tuesday"));

//         IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
//             plant1.removeWateringDay("tommorrow");
//         });
//         assertEquals("Watering day is invalid", e.getLocalizedMessage());

//         assertDoesNotThrow(() -> {
//             plant1.removeWateringDay("Monday");
//         });
//         e = assertThrows(IllegalArgumentException.class, () -> {
//             plant1.removeWateringDay("everyday");
//         });
//         assertEquals("Watering day is invalid", e.getLocalizedMessage());
//     }

//     @Test
//     void testCompareToPlant() {
//         Plant plant3 = new Plant("Susan", "Rose", 1);
//         plant3.setToken(token1);
//         assertEquals(0, plant3.compareTo(plant1),
//         "Expected plant1 to be less than plant2");

//         assertNotEquals(0, plant3.compareTo(plant2));
//     }

//     @Test
//     void testSetNewToken() {
//         plant1.setNewToken();
//         String token = plant1.getToken();
//         assertNotNull(token);
//         assertTrue(isValidUUID(token));
//     }

//     @Test
//     void testSetToken() {
//         String validToken = generateTestUUID();
//         plant1.setToken(validToken);
//         assertEquals(validToken, plant1.getToken());

//         //Test with null token:
//         Exception e = assertThrows(IllegalArgumentException.class, () -> {
//             plant1.setToken(null);
//         });
//         assertEquals("token can not be null", e.getMessage());
//     }

//     @Test
//     void testGetToken() {
//         String validToken = generateTestUUID();
//         plant1.setToken(validToken);
//         assertEquals(validToken, plant1.getToken());
//     }

//     @Test
//     void testEquals() {
//         Plant plant3 = new Plant("Susan", "Rose", 1);
//         Plant plant4 = new Plant("Susan", "Rose", 1);

//         while (plant3.getToken().equals(plant4.getToken())) {
//             plant4.setNewToken();
//         }
//         assertTrue(plant1.equals(plant1));
//         assertFalse(plant1.equals(plant2));
//         assertFalse(plant4.equals(plant3));
//     }

//     @Test
//     void testHashcode() {
//         Plant plant3 = new Plant("Siri", "Monstera", 0);
//         plant3.setToken(token1);
//         assertEquals(plant3.hashCode(), plant1.hashCode());
//         assertNotEquals(plant1.hashCode(), plant2.hashCode());
//     }

//     @Test
//     void testAddWateringDay() {
//         plant1.addWateringDay("Friday");
//         assertTrue(plant1.getWateringDays().contains("Friday"));
//         assertEquals(1, plant1.getWateringDays().size());

//         Exception e = assertThrows(IllegalArgumentException.class, () -> {
//             plant1.addWateringDay("invalid");
//         });
//         assertEquals("Watering day is invalid", e.getMessage());

//         assertDoesNotThrow(() -> plant1.addWateringDay("Friday"));
//         assertEquals(1, plant1.getWateringDays().size());
//     }

//     @Test
//     void testRemoveWateringDay() {
//         plant1.addWateringDay("Monday");
//         plant1.removeWateringDay("Monday");
//         assertEquals(0, plant1.getWateringDays().size());
//         assertFalse(plant1.hasWateringDays());

//         Exception e = assertThrows(IllegalArgumentException.class, () -> {
//             plant1.removeWateringDay("invalid");
//         });
//         assertEquals("Watering day is invalid", e.getMessage());

//         assertDoesNotThrow(() -> plant1.removeWateringDay("Friday"));
//     }

//     @Test
//     void testHasWateringDays() {
//         assertFalse(plant1.hasWateringDays());
//         plant1.addWateringDay("Sunday");
//         assertTrue(plant1.hasWateringDays());
//     }

//     //Helper methods:
//     private boolean isValidUUID(String token) {
//         try {
//             UUID.fromString(token);
//             return true;
//         } catch (Exception e) {
//             return false;
//         }
//     }

//     private String generateTestUUID() {
//         return UUID.randomUUID().toString();
//     }

// }
