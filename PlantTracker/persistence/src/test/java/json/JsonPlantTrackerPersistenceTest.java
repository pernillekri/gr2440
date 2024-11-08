package json;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import core.Plant;
import core.Profile;
import json.JsonPlantTrackerPersistence;

/**
 * Test class for the {@see PlantTrackerPersistence} class.
 * This class has junit tests for methods in the PlantTrackerPersistence class.
 * Its purpose is to verify their correct functionality.
 * {@see PlantTrackerPersistence}
 *
 * @author Emma Ruhcheva
 * @author Pernille Kristensen
 */
public class JsonPlantTrackerPersistenceTest {


  private JsonPlantTrackerPersistence storage;
  private Profile testP1;
  private Profile testP2;
  private Profile testP3;
  private Profile testP4;

  private String profileToken1;
  private String profileToken2;
  private String profileToken3;
  private String profileToken4;

  private Profile nullProfile;

  private Plant p1;
  private Plant p2;
  private Plant p3;

  private String plantToken1;
  private String plantToken2;
  private String plantToken3;

  private Path testFilePath;

  @BeforeEach
  public final void setUp() throws IOException {
    storage = new JsonPlantTrackerPersistence("testFile.json");

    this.testP1 = new Profile("Pernille Kristensen", 20, "per", "p");
    this.testP2 = new Profile("Emma Ruhcheva", 21, "emm", "e");
    this.testP3 = new Profile("Siri Skjorestad", 21, "sir", "s");
    this.testP4 = new Profile("Jessica Liu", 21, "jes", "j");
    this.nullProfile = null;

    this.profileToken1 = testP1.getToken();
    this.profileToken2 = testP2.getToken();
    this.profileToken3 = testP3.getToken();
    this.profileToken4 = testP4.getToken();

    this.p1 = new Plant("Sussy", "orkide", 1);
    this.p2 = new Plant("Ingebord", "kantarell", 2);
    this.p3 = new Plant("Askeladden", "kantarell", 3);

    this.plantToken1 = p1.getToken();
    this.plantToken2 = p2.getToken();
    this.plantToken3 = p3.getToken();

    this.testFilePath = storage.getSaveFilePath();

    if (Files.exists(testFilePath)) {
      Files.delete(testFilePath);
    }
  }

  @AfterEach
  public final void restart() throws IOException {
    if (Files.exists(testFilePath)) {
      Files.delete(testFilePath);
    }
  }

  /**
   * Tests the {@link JsonPlantTrackerPersistence#saveProfile()} method for the
   * {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testSaveProfile() throws IOException {
    // Test for profile being null:
    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.saveProfile(nullProfile);
    });
    assertEquals("Profile can not be null", e1.getMessage());

    // Save a valid profile and check the result:
    storage.saveProfile(testP1);
    List<Profile> loadedProfiles = storage.loadAllProfiles();
    assertTrue(loadedProfiles.contains(testP1));
  }

  /**
   * Tests the {@link JsonPlantTrackerPersistence#deleteTestFile()} method for the
   * {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testDeleteTestFile() throws IOException {
    Files.createFile(storage.getSaveFilePath());
    // Check if file exists:
    assertTrue(Files.exists(storage.getSaveFilePath()));
    storage.deleteTestFile();
    // Check that file does not exists.
    assertFalse(Files.exists(storage.getSaveFilePath()));
  }

  /**
   * Tests the {@link JsonPlantTrackerPersistence#loadAllProfiles()} method for the
   * {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testLoadAllProfiles() throws IOException {
    List<Profile> loadedProfiles = storage.loadAllProfiles();
    assertTrue(loadedProfiles.isEmpty());
    assertNotNull(loadedProfiles);

    storage.saveProfile(testP1);
    storage.saveProfile(testP2);
    storage.saveProfile(testP3);

    loadedProfiles = storage.loadAllProfiles();
    assertTrue(loadedProfiles.contains(testP1));
    assertTrue(loadedProfiles.contains(testP2));
    assertTrue(loadedProfiles.contains(testP2));
    assertEquals(3, loadedProfiles.size());
  }

  /**
   * One of the tests for the {@link JsonPlantTrackerPersistence#changeProfileName(Profile profile, String username)}
   * method for the {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testChangeProfileName() throws IOException {
    storage.saveProfile(testP1);

    storage.changeProfileName(testP1, "Bob Bobsen");
    Profile bob = new Profile("Bob Bobsen", 20, "per", "p");
    bob.setToken(profileToken1);
    assertEquals(true, storage.loadAllProfiles().contains(bob));

    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfileName(nullProfile, "Berit Beritsen");
    });
    assertEquals("Inputs can not be null.", e1.getMessage());

    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfileName(testP4, null);
    });
    assertEquals("Inputs can not be null.", e2.getMessage());
  }

  /**
   * The second of the tests for the
   * {@link JsonPlantTrackerPersistence#changeProfileAge(Profile profile, int newAge)}
   * method for the {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testChangeProfileAge() throws IOException {
    storage.saveProfile(testP1);

    storage.changeProfileAge(testP1, 1);
    Profile newAgeP = new Profile("Pernille Kristensen", 1, "per", "p");
    newAgeP.setToken(profileToken1);
    assertEquals(true, storage.loadAllProfiles().contains(newAgeP));

    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfileAge(null, 1);
    });
    assertEquals("Invalid inputs.", e1.getMessage());

    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfileAge(testP1, -1000);
    });
    assertEquals("Invalid inputs.", e2.getMessage());
  }

  /**
   * The second of the tests for the
   * {@link JsonPlantTrackerPersistence#changeProfileUsername(Profile profile, String newUsername)}
   * method for the {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testChangeProfileUsername() throws IOException {
    storage.saveProfile(testP1);
    storage.changeProfileUsername(testP1, "hallaien");
    Profile newUsernameP = new Profile(testP1.getFullName(), testP1.getAge(),
                                    "hallaien", testP1.getPassword());
    newUsernameP.setToken(profileToken1);

    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfileUsername(null, "validUsername");
    });
    assertEquals("Invalid inputs", e1.getMessage());

    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfileUsername(testP2, null);
    });
    assertEquals("Invalid inputs", e2.getMessage());
  }

    /**
   * The second of the tests for the
   * {@link JsonPlantTrackerPersistence#changeProfilePassword(Profile profile, String newPassword)}
   * method for the {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testChangeProfilePassword() throws IOException {
    storage.saveProfile(testP1);
    storage.changeProfilePassword(testP1, "hallaien");
    Profile newPasswordP = new Profile(testP1.getFullName(), testP1.getAge(),
                                    testP1.getUsername(), "hallaien");
    newPasswordP.setToken(profileToken1);

    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfilePassword(null, "validPassword");
    });
    assertEquals("Invalid inputs.", e1.getMessage());

    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfileUsername(testP2, null);
    });
    assertEquals("Invalid inputs", e2.getMessage());
  }

  /**
   * Tests the {@link JsonPlantTrackerPersistence#savePlantToProfile()} method for the
   * {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testSavePlantToProfile() throws IOException {
    storage.saveProfile(testP3);
    storage.savePlantToProfile(p1, testP3.getToken());

    List<Profile> loadedProfiles = storage.loadAllProfiles();

    Profile newProfile = loadedProfiles.stream()
        .filter(p -> p.equalsProfile(testP3))
        .findFirst()
        .orElse(null);
    assertNotNull(newProfile);
    assertTrue(newProfile.hasPlant(p1));

    //Plant already saved:
    IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
      storage.savePlantToProfile(p1, testP3.getToken());
    });
    assertEquals("Profile already contains this plant", e4.getMessage());

    // profile does not exist:
    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.savePlantToProfile(p1, testP1.getToken());
    });
    assertEquals("Profile does not exist", e1.getMessage());

    // invalid inputs:
    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.savePlantToProfile(p1, null);
    });
    assertEquals("Invalid input", e2.getMessage());

    IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
      storage.savePlantToProfile(null, testP1.getToken());
    });
    assertEquals("Invalid input", e3.getMessage());

  }

  /**
   * Another test for the {@link JsonPlantTrackerPersistence#savePlantToProfile()}
   * method for the
   * {@see PlantTrackerPersistence}class.
   *
   * Tests for the instance when the file contains no profiles.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testSavePlantWhenNoProfilesExist() {

    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.savePlantToProfile(p1, testP3.getToken());
    });
    assertEquals("Invalid input", e1.getMessage());
  }

  /**
   * Tests the {@link JsonPlantTrackerPersistence#changePlantName()} method for the
   * {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testChangePlantName() throws IOException {
    storage.saveProfile(testP1);
    storage.savePlantToProfile(p1, testP1.getToken());
    storage.changePlantName(testP1, p1, "Peter");

    List<Profile> loadedProfiles = storage.loadAllProfiles();
    assertFalse(loadedProfiles.isEmpty());

    Profile newProfile = loadedProfiles.stream()
        .filter(p -> p.equalsProfile(testP1))
        .findFirst()
        .orElse(null);
    assertNotNull(newProfile, "profile should be found");
    p1.setName("Peter");

    Plant newPlant2 = storage.loadPlant(profileToken1, plantToken1);
    assertEquals("Peter", newPlant2.getName(), "name should be changed");

    // Edge cases:
    // Null Profile:
    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantName(nullProfile, p1, "NewName");
    });
    assertEquals("Invalid input", e1.getMessage());

    // Null Name:
    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantName(testP1, p1, null);
    });
    assertEquals("Invalid input", e2.getMessage());

    // Null Plant:
    IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantName(testP1, null, "NewName");
    });
    assertEquals("Invalid input", e3.getMessage());

    // Not exiting profile:
    IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantName(testP3, p1, "NewName");
    });
    assertEquals("The provided profile does not exist.", e4.getMessage());

    // Profile does not own the plant:
    IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantName(testP1, p2, "NewName");
    });
    assertEquals("The provided plant does not exist in the profile.", e5.getMessage());
  }

  /**
   * Tests the {@link JsonPlantTrackerPersistence#changePlantAge()} method for the
   * {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testChangePlantAge() throws IOException {
    storage.saveProfile(testP1);
    storage.savePlantToProfile(p1, testP1.getToken());
    storage.changePlantAge(testP1, p1, 5);

    
    Profile newProfile = storage.loadProfile(profileToken1);
    assertNotNull(newProfile);

    Plant newPlant2 = storage.loadPlant(profileToken1, plantToken1);
    assertNotNull(newPlant2);

    // Test that changing works:
    assertEquals(5, newPlant2.getAge());

    // Test edge cases:
    // Profile is null:
    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantAge(null, p1, 6);
    });
    assertEquals("Invalid input", e1.getMessage());

    // Age below zero:
    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantAge(testP1, p1, -5);
    });
    assertEquals("Invalid input", e2.getMessage());

    // Plant is null:
    IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantAge(testP1, null, 10);
    });
    assertEquals("Invalid input", e3.getMessage());

    // The profile does not exist:
    IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantAge(testP3, p1, 10);
    });
    assertEquals("The provided profile does not exist.", e4.getMessage());

    // the provided plant does not exist in the profile
    IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changePlantAge(testP1, p2, 10);
    });
    assertEquals("The provived profile does not contain the provided plant", e5.getMessage());
  }

  /**
   * Tests the {@link JsonPlantTrackerPersistence#deletePlantFromProfile()} method for
   * the
   * {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testDeletePlantFromProfile() throws IOException {
    storage.saveProfile(testP1);
    storage.savePlantToProfile(p1, testP1.getToken());

    List<Profile> loadedProfiles = storage.loadAllProfiles();
    assertNotNull(loadedProfiles);
    assertEquals(false, loadedProfiles.isEmpty());

    Profile savedProfile = loadedProfiles.stream()
        .filter(p -> p.equalsProfile(testP1))
        .findFirst()
        .orElse(null);
    assertNotNull(savedProfile);

    Plant savedPlant = savedProfile.getPlants().stream()
        .filter(p -> p.equals(p1))
        .findFirst()
        .orElse(null);
    assertNotNull(savedPlant);

    storage.deletePlantFromProfile(testP1, p1);
    List<Profile> deleted = storage.loadAllProfiles();
    assertNotNull(deleted);

    Profile updatedProfile = deleted.stream()
        .filter(p -> p.equalsProfile(testP1))
        .findFirst()
        .orElse(null);
    assertNotNull(updatedProfile);

    assertEquals(false, updatedProfile.hasPlant(p1));
  }

  /**
   * Another test the {@link JsonPlantTrackerPersistence#deletePlantFromProfile()} method in
   * the
   * {@see PlantTrackerPersistence}class.
   *
   * This method tests the edge cases where the method is given an invalid input.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testDeletePlantEdgeCase() throws IOException {
    storage.saveProfile(testP3);
    storage.savePlantToProfile(p3, testP3.getToken());

    List<Profile> loadedProfiles = storage.loadAllProfiles();
    assertNotNull(loadedProfiles);
    assertEquals(false, loadedProfiles.isEmpty());

    // Test edge cases:
    // Profile is null:
    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.deletePlantFromProfile(nullProfile, p3);
    });
    assertEquals("Invalid input", e1.getMessage());

    // Plant is null:
    IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
      storage.deletePlantFromProfile(testP3, null);
    });
    assertEquals("Invalid input", e3.getMessage());

    // The profile does not exist:
    IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
      storage.deletePlantFromProfile(testP2, p3);
    });
    assertEquals("The provided profile does not exist.", e4.getMessage());

    // the provided plant does not exist in the profile
    IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, () -> {
      storage.deletePlantFromProfile(testP3, p1);
    });
    assertEquals("The provided plant does not exist in the given profile", e5.getMessage());

    IllegalArgumentException e6 = assertThrows(IllegalArgumentException.class, () -> {
      storage.deletePlantFromProfile(nullProfile, null);
    });
    assertEquals("Invalid input", e6.getMessage());
  }

  /**
   * Tests the {@link JsonPlantTrackerPersistence#addDayToPlant()} method for
   * the
   * {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void addDayToPlant() throws IOException {
    Plant newPlant = p3;
    newPlant.addWateringDay("Monday");

    storage.saveProfile(testP3);
    storage.savePlantToProfile(p3, testP3.getToken());
    storage.addDayToPlant(testP3, p3, "Monday");

    List<Profile> loadedProfiles = storage.loadAllProfiles();
    assertNotNull(loadedProfiles);
    assertEquals(false, loadedProfiles.isEmpty());

    Profile newP = loadedProfiles.stream()
        .filter(p -> p.equalsProfile(testP3))
        .findFirst()
        .orElse(null);
    assertNotNull(newP);

    Plant up = newP.getPlants().stream()
        .filter(p -> p.equals(newPlant))
        .findFirst()
        .orElse(null);
    assertNotNull(up);

    // Test Edge cases:
    // Profile is null:
    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.addDayToPlant(null, p2, "Monday");
    });
    assertEquals("Invalid input", e1.getMessage());

    // Plant is null:
    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.addDayToPlant(testP3, null, "Tuesday");
    });
    assertEquals("Invalid input", e2.getMessage());

    // The profile does not exist:
    IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
      storage.addDayToPlant(testP1, p3, "Friday");
    });
    assertEquals("The provided profile does not exist.", e3.getMessage());

    // Profile and plant is null:
    IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, () -> {
      storage.addDayToPlant(null, null, "Monday");
    });
    assertEquals("Invalid input", e4.getMessage());

    // the provided plant does not exist in the profile
    IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, () -> {
      storage.addDayToPlant(testP3, p2, "Tuesday");
    });
    assertEquals("The provided profile does not exist.", e5.getMessage());
  }

  /**
   * Another test for the {@link JsonPlantTrackerPersistence#addDayToPlant()} method in
   * the
   * {@see PlantTrackerPersistence}class.
   *
   * This method tests the edge case where a wateringDay is to be added
   * to a user, when there are no users present in the file.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testAddDayToPlantEmptyList() throws IOException {

    List<Profile> loadedProfiles = storage.loadAllProfiles();
    assertNotNull(loadedProfiles);

    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.addDayToPlant(testP1, p2, "Monday");
    });
    assertEquals("Invalid input", e1.getMessage());

  }

   /**
   * Tests the {@link JsonPlantTrackerPersistence#removeDayFromPlant()} method for
   * the
   * {@see PlantTrackerPersistence}class.
   *
   * {@see PlantTrackerPersistence}
   */
  @Test
  public void testRemoveDayFromPlant() throws IOException {
    Plant newPlant = p3;
    newPlant.addWateringDay("Monday");

    storage.saveProfile(testP3);
    storage.savePlantToProfile(p3, testP3.getToken());
    storage.addDayToPlant(testP3, p3, "Monday");

    List<Profile> loadedProfiles = storage.loadAllProfiles();
    assertNotNull(loadedProfiles);
    assertEquals(false, loadedProfiles.isEmpty());

    Profile newProfile = loadedProfiles.stream()
        .filter(p -> p.equalsProfile(testP3))
        .findFirst()
        .orElse(null);
    assertNotNull(newProfile);

    Plant newP = newProfile.getPlants().stream()
        .filter(p -> p.equals(newPlant))
        .findFirst()
        .orElse(null);
    assertNotNull(newP);

    // Test Edge cases:
    // Null profile:
    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.addDayToPlant(null, p2, "Monday");
    });
    assertEquals("Invalid input", e1.getMessage());

    // Null plant:
    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.addDayToPlant(testP3, null, "Monday");
    });
    assertEquals("Invalid input", e2.getMessage());

    // Null day:
    IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
      storage.removeDayFromPlant(testP3, p3, null);
    });
    assertEquals("Invalid input", e3.getMessage());
  }

}
