// package json;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertFalse;
// import static org.junit.jupiter.api.Assertions.assertNotNull;
// import static org.junit.jupiter.api.Assertions.assertThrows;
// import static org.junit.jupiter.api.Assertions.assertTrue;

// import java.io.IOException;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.nio.file.Paths;
// import java.util.List;

// import org.junit.jupiter.api.AfterEach;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;

// import core.Plant;
// import core.Profile;
// import ui.JsonPlantTrackerPAccess;

// /**
//  * Test class for the {@see PlantTrackerPersistence} class.
//  * This class has junit tests for methods in the PlantTrackerPersistence class.
//  * Its purpose is to verify their correct functionality.
//  * {@see PlantTrackerPersistence}
//  *
//  */
// public class JsonPlantTrackerPersistenceTest {

//   private JsonPlantTrackerPAccess storage;
//   private Profile testP1;
//   private Profile testP2;
//   private Profile testP3;
//   private Profile testP4;
//   private Profile nullProfile;

//   private Plant p1;
//   private Plant p2;
//   private Plant p3;

//   private Path testFilePath;

//   /**
//    * Sets up the test environment before each test.
//    * Initializes the {@link JsonPlantTrackerPAccess} object and test data for {@link Profile}s and {@link Plant}s.
//    * Also ensures that the test file is deleted if it exists before starting the test.
//    *
//    * @throws IOException if an I/O error occurs while setting up the test files
//    */
//   @BeforeEach
//   public final void setUp() throws IOException {
//     storage = new JsonPlantTrackerPAccess("test_profiles.json");

//     this.testP1 = new Profile("Pernille Kristensen", 20, "per", "p");
//     this.testP2 = new Profile("Emma Ruhcheva", 21, "emm", "e");
//     this.testP3 = new Profile("Siri Skjorestad", 21, "sir", "s");
//     this.testP4 = new Profile("Jessica Liu", 21, "jes", "j");
//     this.nullProfile = null;

//     this.p1 = new Plant("Sussy", "orkide", 1);
//     this.p2 = new Plant("Ingebord", "kantarell", 2);
//     this.p3 = new Plant("Askeladden", "kantarell", 3);

//     this.testFilePath = storage.getSaveFilePath();

//     if (Files.exists(testFilePath)) {
//       Files.delete(testFilePath);
//     }
//   }

//   /**
//    * Cleans up the test environment after each test.
//    * Deletes the test file if it exists to ensure that tests do not affect each other.
//    *
//    * @throws IOException if an I/O error occurs while deleting the test files
//    */
//   @AfterEach
//   public final void restart() throws IOException {
//     if (Files.exists(testFilePath)) {
//       Files.delete(testFilePath);
//     }
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#saveProfile()} method for the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testSaveProfile() throws IOException {
//     // Test for profile being null:
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.saveProfile(nullProfile);
//     });
//     assertEquals("Profile can not be null", e1.getMessage());

//     // Save a valid profile and check the result:
//     storage.saveProfile(testP1);
//     List<Profile> loadedProfiles = storage.loadAllProfiles();
//     assertTrue(loadedProfiles.contains(testP1));
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#deleteTestFile()} method for the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testDeleteTestFile() throws IOException {
//     Files.createFile(storage.getSaveFilePath());
//     // Check if file exists:
//     assertTrue(Files.exists(storage.getSaveFilePath()));
//     storage.deleteTestFile();
//     // Check that file does not exists.
//     assertFalse(Files.exists(storage.getSaveFilePath()));
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#createFileIfNotExists()} method
//    * for the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    *
//    * @throws IOException
//    */
//   @Test
//   public void testCreateFileIfNotExists() throws IOException {
//     Files.deleteIfExists(testFilePath);
//     assertFalse(Files.exists(testFilePath));
//     storage.createFileIfNotExists();
//     assertTrue(Files.exists(testFilePath));
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#loadAllProfiles()} method for
//    * the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testLoadAllProfiles() throws IOException {
//     List<Profile> loadedProfiles = storage.loadAllProfiles();
//     assertTrue(loadedProfiles.isEmpty());
//     assertNotNull(loadedProfiles);

//     storage.saveProfile(testP1);
//     storage.saveProfile(testP2);
//     storage.saveProfile(testP3);

//     loadedProfiles = storage.loadAllProfiles();
//     assertTrue(loadedProfiles.contains(testP1));
//     assertTrue(loadedProfiles.contains(testP2));
//     assertTrue(loadedProfiles.contains(testP2));
//     assertEquals(3, loadedProfiles.size());
//   }

//   /**
//    * One of the tests for the
//    * {@link JsonPlantTrackerPAccess#changeProfileName(Profile profile, String newName)}
//    * method for the {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testChangeProfileName() throws IOException {
//     storage.saveProfile(testP1);

//     storage.changeProfileName(testP1, "Bob Bobsen");
//     Profile bob = new Profile("Bob Bobsen", 20, "per", "p");
//     bob.setToken(testP1.getToken());
//     assertEquals(true, storage.loadAllProfiles().contains(bob));

//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changeProfileName(null, "Berit Beritsen");
//     });
//     assertEquals("Inputs can not be null.", e1.getMessage());

//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changeProfileName(testP4, null);
//     });
//     assertEquals("Inputs can not be null.", e2.getMessage());
//   }

//   /**
//    * The second of the tests for the
//    * {@link JsonPlantTrackerPAccess#changeProfileAge(Profile profile, int newAge)}
//    * method for the {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testChangeProfileAge() throws IOException {
//     storage.saveProfile(testP1);
//     storage.changeProfileAge(testP1, 1);
//     Profile newAgeP = new Profile("Pernille Kristensen", 1, "per", "p");
//     assertEquals(true, storage.loadAllProfiles().contains(newAgeP));

//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changeProfileAge(null, 1);
//     });
//     assertEquals("Invalid inputs.", e1.getMessage());

//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changeProfileAge(testP1, - 1000);
//     });
//     assertEquals("Invalid inputs.", e2.getMessage());
//   }

//   /**
//    * The second of the tests for the
//    * {@link JsonPlantTrackerPAccess#changeProfileUsername(Profile profile, String newUsername)}
//    * method for the {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testChangeProfileUsername() throws IOException {
//     storage.saveProfile(testP1);
//     storage.changeProfileUsername(testP1, "betterUsername");
//     Profile test = new Profile("Pernille Kristensen", 20, "betterUsername", "p");
//     test.setToken(testP1.getToken());
//     assertEquals(true, storage.loadAllProfiles().contains(test));

//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changeProfileUsername(testP2, null);
//     });
//     assertEquals("Invalid inputs", e1.getMessage());

//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changeProfileUsername(null, "superiourUser");
//     });
//     assertEquals("Invalid inputs", e2.getMessage());
//   }

//   /**
//    * The second of the tests for the
//    * {@link JsonPlantTrackerPAccess#changeProfilePassword(Profile profile, String newPassword)}
//    * method for the {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testChangeProfilePassword() throws IOException {
//     storage.saveProfile(testP1);
//     storage.changeProfilePassword(testP1, "topSecret");
//     Profile test = new Profile(testP1.getFullName(), testP1.getAge(), testP1.getUsername(), "topSecret");
//     test.setToken(testP1.getToken());
//     assertEquals(true, storage.loadAllProfiles().contains(test));

//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changeProfilePassword(testP2, null);
//     });
//     assertEquals("Invalid inputs.", e1.getMessage());

//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changeProfilePassword(null, "shhhh");
//     });
//     assertEquals("Invalid inputs.", e2.getMessage());
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#savePlantToProfile()} method for
//    * the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testSavePlantToProfile() throws IOException {
//     storage.saveProfile(testP3);
//     storage.savePlantToProfile(p1, testP3.getToken());

//     List<Profile> loadedProfiles = storage.loadAllProfiles();

//     Profile newProfile = loadedProfiles.stream()
//         .filter(p -> p.equalsProfile(testP3))
//         .findFirst()
//         .orElse(null);
//     assertNotNull(newProfile);
//     assertTrue(newProfile.hasPlant(p1));

//     // profile does not exist:
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.savePlantToProfile(p1, testP1.getToken());
//     });
//     assertEquals("Profile does not exist", e1.getMessage());

//     // invalid inputs:
//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.savePlantToProfile(p1, null);
//     });
//     assertEquals("Invalid input", e2.getMessage());

//     IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.savePlantToProfile(null, testP1.getToken());
//     });
//     assertEquals("Invalid input", e3.getMessage());

//     IllegalStateException e4 = assertThrows(IllegalStateException.class, () -> {
//       storage.savePlantToProfile(p1, testP3.getToken());
//     });
//     assertEquals("Profile already contains this plant", e4.getMessage());

//   }

//   /**
//    * Another test for the {@link JsonPlantTrackerPAccess#savePlantToProfile()}
//    * method for the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * Tests for the instance when the file contains no profiles.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testSavePlantWhenNoProfilesExist() {
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.savePlantToProfile(p1, testP3.getToken());
//     });
//     assertEquals("Invalid input", e1.getMessage());
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#changePlantName()} method for
//    * the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testChangePlantName() throws IOException {
//     storage.saveProfile(testP1);
//     storage.savePlantToProfile(p1, testP1.getToken());
//     storage.changePlantName(testP1, p1, "Peter");

//     Profile matchingProfile = storage.loadProfile(testP1.getToken());
//     System.out.println(matchingProfile);
//     assertNotNull(matchingProfile);
//     Plant changedPlant = storage.loadPlant(testP1.getToken(), p1.getToken());
//     assertNotNull(changedPlant);

//     assertEquals("Peter", changedPlant.getName());

//     // // Edge cases:
//     // // Null Profile:
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changePlantName(null, p1, "NewName");
//     });
//     assertEquals("Invalid input", e1.getMessage());

//     // // Null Name:
//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changePlantName(testP1, p1, null);
//     });
//     assertEquals("Invalid input", e2.getMessage());

//     // // Null Plant:
//     IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changePlantName(testP1, null, "NewName");
//     });
//     assertEquals("Invalid input", e3.getMessage());

//     // // Not exiting profile:
//     IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changePlantName(testP3, p1, "NewName");
//     });
//     assertEquals("The provided profile does not exist.", e4.getMessage());

//     // // Profile does not own the plant:
//     IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changePlantName(testP1, p2, "NewName");
//     });
//     assertEquals("The provided plant does not exist in the profile.", e5.getMessage());
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#changePlantAge()} method for the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testChangePlantAge() throws IOException {

//     storage.saveProfile(testP1);
//     storage.savePlantToProfile(p1, testP1.getToken());
//     storage.changePlantAge(testP1, p1, 5);

//     List<Profile> loadedProfiles = storage.loadAllProfiles();
//     assertEquals(false, loadedProfiles.isEmpty());

//     Profile newProfile = storage.loadProfile(testP1.getToken());
//     assertNotNull(newProfile);

//     Plant newPlant2 = storage.loadPlant(testP1.getToken(), p1.getToken());
//     assertNotNull(newPlant2);

//     // Test that changing works:
//     assertEquals(5, newPlant2.getAge());

//     // Test edge cases:
//     // Profile is null:
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changePlantAge(null, p1, 6);
//     });
//     assertEquals("Invalid input", e1.getMessage());

//     // Age below zero:
//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changePlantAge(testP1, p1, -5);
//     });
//     assertEquals("Invalid input", e2.getMessage());

//     // Plant is null:
//     IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changePlantAge(testP1, null, 10);
//     });
//     assertEquals("Invalid input", e3.getMessage());

//     // The profile does not exist:
//     IllegalStateException e4 = assertThrows(IllegalStateException.class, () -> {
//       storage.changePlantAge(testP3, p1, 10);
//     });
//     assertEquals("The provided profile does not exist.", e4.getMessage());

//     // the provided plant does not exist in the profile
//     IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.changePlantAge(testP1, p2, 10);
//     });
//     assertEquals("The provided profile does not contain the specified plant.", e5.getMessage());
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#deletePlantFromProfile()} method
//    * for
//    * the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testDeletePlantFromProfile() throws IOException {
//     storage.saveProfile(testP1);
//     storage.savePlantToProfile(p1, testP1.getToken());

//     List<Profile> loadedProfiles = storage.loadAllProfiles();
//     assertNotNull(loadedProfiles);
//     assertEquals(false, loadedProfiles.isEmpty());

//     Profile savedProfile = loadedProfiles.stream()
//         .filter(p -> p.equalsProfile(testP1))
//         .findFirst()
//         .orElse(null);
//     assertNotNull(savedProfile);

//     Plant savedPlant = savedProfile.getPlants().stream()
//         .filter(p -> p.equals(p1))
//         .findFirst()
//         .orElse(null);
//     assertNotNull(savedPlant);

//     storage.deletePlantFromProfile(testP1, p1);
//     List<Profile> deleted = storage.loadAllProfiles();
//     assertNotNull(deleted);

//     Profile updatedProfile = deleted.stream()
//         .filter(p -> p.equalsProfile(testP1))
//         .findFirst()
//         .orElse(null);
//     assertNotNull(updatedProfile);

//     assertEquals(false, updatedProfile.hasPlant(p1));
//   }

//   /**
//    * Another test the {@link JsonPlantTrackerPAccess#deletePlantFromProfile()}
//    * method in
//    * the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * This method tests the edge cases where the method is given an invalid input.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testDeletePlantEdgeCase() throws IOException {
//     storage.saveProfile(testP3);
//     storage.savePlantToProfile(p3, testP3.getToken());

//     List<Profile> loadedProfiles = storage.loadAllProfiles();
//     assertNotNull(loadedProfiles);
//     assertEquals(false, loadedProfiles.isEmpty());

//     // Test edge cases:
//     // Profile is null:
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.deletePlantFromProfile(nullProfile, p3);
//     });
//     assertEquals("Invalid input", e1.getMessage());

//     // Plant is null:
//     IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.deletePlantFromProfile(testP3, null);
//     });
//     assertEquals("Invalid input", e3.getMessage());

//     // The profile does not exist:
//     IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.deletePlantFromProfile(testP2, p3);
//     });
//     assertEquals("The provided profile does not exist.", e4.getMessage());

//     // the provided plant does not exist in the profile
//     IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.deletePlantFromProfile(testP3, p1);
//     });
//     assertEquals("The provided plant does not exist in the given profile", e5.getMessage());

//     IllegalArgumentException e6 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.deletePlantFromProfile(nullProfile, null);
//     });
//     assertEquals("Invalid input", e6.getMessage());
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#addDayToPlant()} method for
//    * the
//    * {@see PlantTrackerPersistence}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void addDayToPlant() throws IOException {
//     Plant newPlant = p3;
//     newPlant.addWateringDay("Monday");

//     storage.saveProfile(testP3);
//     storage.savePlantToProfile(p3, testP3.getToken());
//     storage.addDayToPlant(testP3, p3, "Monday");

//     List<Profile> loadedProfiles = storage.loadAllProfiles();
//     assertNotNull(loadedProfiles);
//     assertEquals(false, loadedProfiles.isEmpty());

//     Profile newP = loadedProfiles.stream()
//         .filter(p -> p.equalsProfile(testP3))
//         .findFirst()
//         .orElse(null);
//     assertNotNull(newP);

//     Plant up = newP.getPlants().stream()
//         .filter(p -> p.equals(newPlant))
//         .findFirst()
//         .orElse(null);
//     assertNotNull(up);

//     // Test Edge cases:
//     // Profile is null:
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.addDayToPlant(null, p2, "Monday");
//     });
//     assertEquals("Invalid input", e1.getMessage());

//     // Plant is null:
//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.addDayToPlant(testP3, null, "Tuesday");
//     });
//     assertEquals("Invalid input", e2.getMessage());

//     // The profile does not exist:
//     IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.addDayToPlant(testP1, p3, "Friday");
//     });
//     assertEquals("The provided profile does not exist.", e3.getMessage());

//     // Profile and plant is null:
//     IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.addDayToPlant(null, null, "Monday");
//     });
//     assertEquals("Invalid input", e4.getMessage());

//     // the provided plant does not exist in the profile
//     IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.addDayToPlant(testP3, p2, "Tuesday");
//     });
//     assertEquals("The provided profile does not exist.", e5.getMessage());
//   }

//   /**
//    * Another test for the {@link JsonPlantTrackerPAccess#addDayToPlant()}
//    * method in
//    * the
//    * {@link PlantTrackerAccess}class.
//    *
//    * This method tests the edge case where a wateringDay is to be added
//    * to a user, when there are no users present in the file.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testAddDayToPlantEmptyList() throws IOException {
//     List<Profile> loadedProfiles = storage.loadAllProfiles();
//     assertNotNull(loadedProfiles);

//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.addDayToPlant(testP1, p2, "Monday");
//     });
//     assertEquals("Invalid input", e1.getMessage());

//     storage.saveProfile(testP3);

//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.addDayToPlant(testP3, p2, "Monday");
//     });
//     assertEquals("No plants available in the profile.", e2.getMessage());
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#removeDayFromPlant()} method for
//    * the
//    * {@link PlantTrackerAccess}class.
//    *
//    * {@see PlantTrackerPersistence}
//    */
//   @Test
//   public void testRemoveDayFromPlant() throws IOException {
//     storage.saveProfile(testP3);
//     storage.savePlantToProfile(p3, testP3.getToken());
//     storage.addDayToPlant(testP3, p3, "Monday");

//     // Test Edge cases:
//     // Null profile:
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.removeDayFromPlant(null, p3, "Monday");
//     });
//     assertEquals("Invalid input", e1.getMessage());

//     // Null plant:
//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.removeDayFromPlant(testP3, null, "Monday");
//     });
//     assertEquals("Invalid input", e2.getMessage());

//     // Null day:
//     IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.removeDayFromPlant(testP3, p3, null);
//     });
//     assertEquals("Invalid input", e3.getMessage());

//     // Provided profile does not exist:
//     IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.removeDayFromPlant(testP4, p3, "Friday");
//     });
//     assertEquals("The provided profile does not exist.", e4.getMessage());
//     // Plant does not exist in profile
//     IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.removeDayFromPlant(testP3, p1, "Friday");
//     });
//     assertEquals("The provided plant does not exist in the profile.", e5.getMessage());

//     storage.removeDayFromPlant(testP3, p3, "Monday");

//     List<Profile> loadedProfiles = storage.loadAllProfiles();
//     assertNotNull(loadedProfiles);
//     assertEquals(false, loadedProfiles.isEmpty());

//     Profile newProfile = storage.loadProfile(testP3.getToken());
//     assertNotNull(newProfile);

//     Plant newP = storage.loadPlant(testP3.getToken(), p3.getToken());
//     assertNotNull(newP);
//     assertFalse(newP.hasWateringDays());
//   }

//   /**
//    * Tests the
//    * {@link JsonPlantTrackerPAccess#loadProfile(String username, String password)}
//    * method for
//    * the
//    * {@link PlantTrackerAccess}class.
//    *
//    * {@link PlantTrackerAccess}
//    *
//    * @throws IOException
//    */
//   @Test
//   public void testLoadProfile() throws IOException {
//     storage.saveProfile(testP1);

//     Profile p = storage.loadProfile(testP1.getUsername(), testP1.getPassword());
//     assertTrue(p.equals(testP1));

//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.loadProfile(testP3.getUsername(), testP3.getPassword());
//     });
//     assertEquals("The provided profile does not exist.", e1.getMessage());

//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.loadProfile(null, "password");
//     });
//     assertEquals("Username and/or password can not be null.", e2.getMessage());

//     IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.loadProfile("username", null);
//     });
//     assertEquals("Username and/or password can not be null.", e3.getMessage());

//     IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.loadProfile(null, null);
//     });
//     assertEquals("Username and/or password can not be null.", e4.getMessage());
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#loadProfile(String token)}
//    * method for
//    * the
//    * {@link PlantTrackerAccess}class.
//    *
//    * {@see PlantTrackerPersistence}
//    *
//    * @throws IOException
//    */
//   @Test
//   public void testLoadProfileToken() throws IOException {
//     storage.saveProfile(testP1);

//     Profile p = storage.loadProfile(testP1.getToken());
//     assertTrue(p.equals(testP1));

//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.loadProfile(testP3.getToken());
//     });
//     assertEquals("The provided profile does not exist.", e1.getMessage());

//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       storage.loadProfile(null);
//     });
//     assertEquals("Token can not be null.", e2.getMessage());
//   }

//   /**
//    * Tests the {@link JsonPlantTrackerPAccess#profileExists(String username)}
//    * method for
//    * the
//    * {@link PlantTrackerAccess}class.
//    *
//    * {@see PlantTrackerPersistence}
//    *
//    * @throws IOException
//    */
//     @Test
//     public void testProfileExists() throws IOException {
//       storage.saveProfile(testP4);
//       assertTrue(storage.profileExists(testP4.getUsername()));
//       assertFalse(storage.profileExists(testP2.getUsername()));

//       IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//         storage.profileExists(null);
//       });
//       assertEquals("Username can not be null.", e1.getMessage());
//     }

//      /**
//    * Tests the {@link JsonPlantTrackerPAccess#loadPlant(String profileToken, String plantToken)}
//    * method for
//    * the
//    * {@link PlantTrackerAccess}class.
//    *
//    * {@see PlantTrackerPersistence}
//    *
//    * @throws IOException
//    */
//     @Test
//     public void testLoadPlant() throws IOException {
//       storage.saveProfile(testP1);
//       storage.savePlantToProfile(p1, testP1.getToken());
//       storage.savePlantToProfile(p2, testP1.getToken());

//       Plant loadedPlant = storage.loadPlant(testP1.getToken(), p1.getToken());
//       assertTrue(loadedPlant.equals(p1));

//       //Null checks:
//       IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//         storage.loadPlant(null, null);
//       });
//       assertEquals("Token/s can not be null.", e1.getMessage());

//       IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//         storage.loadPlant(null, p2.getToken());
//       });
//       assertEquals("Token/s can not be null.", e2.getMessage());

//       IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
//         storage.loadPlant(testP1.getToken(), null);
//       });
//       assertEquals("Token/s can not be null.", e3.getMessage());

//       IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
//         storage.loadPlant(testP1.getToken(), p3.getToken());
//       });
//       assertEquals("The plant does not exist in any profile.", e4.getMessage());
//     }
// }
