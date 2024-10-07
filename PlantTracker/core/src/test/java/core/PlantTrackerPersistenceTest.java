package core;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import json.PlantTrackerPersistence;

public class PlantTrackerPersistenceTest {

  private PlantTrackerPersistence storage;
  private Profile testP1;
  private Profile testP2;
  private Profile testP3;
  private Profile testP4;
  private Profile nullProfile;
  private ArrayList<Profile> allProfiles;

  private Plant p1;
  private Plant p2;
  private Plant p3;

  private Path TEST_FILE_PATH;

  @BeforeEach
  public void setUp() throws IOException {
    storage = new PlantTrackerPersistence("testFile.json");

    this.testP1 = new Profile("Pernille Kristensen", 20, "per", "p");
    this.testP2 = new Profile("Emma Ruhcheva", 21, "emm", "e");
    this.testP3 = new Profile("Siri Skjørestad", 21, "sir", "s");
    this.testP4 = new Profile("Jessica Liu", 21, "jes", "j");
    this.nullProfile = null;

    this.allProfiles = new ArrayList<Profile>(List.of(testP1, testP2, testP3, testP4));

    this.p1 = new Plant("Sussy", "orkide", 1);
    this.p2 = new Plant("Ingebord", "kantarell", 2);
    this.p3 = new Plant("Askeladden", "kantarell", 3);

    this.TEST_FILE_PATH = storage.getSaveFilePath();

    if (Files.exists(TEST_FILE_PATH)) {
      Files.delete(TEST_FILE_PATH);
    }
  }

  @AfterEach
  public void tearDown() throws IOException {
    if (Files.exists(TEST_FILE_PATH)) {
      Files.delete(TEST_FILE_PATH);
    }
  }

  @Test
  public void testSaveProfile() throws IOException {
    // Test for profile being null:
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      storage.saveProfile(nullProfile);
    });
    assertEquals("Profile can not be null", exception.getMessage());

    // Save a valid profile and check the result:
    storage.saveProfile(testP1);
    List<Profile> loadedProfiles = storage.loadAllProfiles();
    assertTrue(loadedProfiles.contains(testP1));
  }

  @Test
  public void testDeleteTestFile() throws IOException {
    Files.createFile(storage.getSaveFilePath());
    // Check if file exists:
    assertTrue(Files.exists(storage.getSaveFilePath()), "The test file should exist before deletion");
    storage.deleteTestFile();
    // Check that file does not exists.
    assertFalse(Files.exists(storage.getSaveFilePath()), "The test file should be deleted");
  }

  @Test
  public void testLoadAllProfiles() {
    // TODO:
  }

  @Test
  public void testChangeProfileName() throws IOException {

    storage.saveProfile(testP1);

    storage.changeProfile(testP1, "Bob Bobsen");
    Profile bob = new Profile("Bob Bobsen", 20, "per", "p");
    assertEquals(true, storage.loadAllProfiles().contains(bob));

    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfile(nullProfile, "Berit Beritsen");
    });
    assertEquals("Inputs can not be null.", e1.getMessage());

    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfile(testP4, null);
    });
    assertEquals("Inputs can not be null.", e2.getMessage());
  }

  @Test
  public void testChangeProfileAge() throws IOException {
    // TODO:
    storage.saveProfile(testP1);

    storage.changeProfile(testP1, 10);
    Profile newAgeP = new Profile("Pernille Kristensen", 10, "per", "p");
    assertEquals(true, storage.loadAllProfiles().contains(newAgeP));

    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfile(nullProfile, 1);
    });
    assertEquals("Invalid inputs.", e1.getMessage());

    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
      storage.changeProfile(testP1, -1);
    });
    assertEquals("Invalid inputs.", e2.getMessage());
  }

  @Test
  public void testSavePlantToProfile() throws IOException {
    storage.saveProfile(testP3);
    storage.savePlantToProfile(p1, testP3);

    List<Profile> loadedProfiles = storage.loadAllProfiles();

    Profile updatedProfile = loadedProfiles.stream()
        .filter(p -> p.equalsProfile(testP3))
        .findFirst()
        .orElse(null);
    assertNotNull(updatedProfile, "Profile should exist after loading.");
    assertTrue(updatedProfile.hasPlant(p1));

    // Test profile does not exist:
    Profile nonExistentP = new Profile("nonExistent non", 30, "non", "existent");
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      storage.savePlantToProfile(p1, nonExistentP);
    });
    assertEquals("The provided profile does not exist.", exception.getMessage());

    // Test invalid inputs:
    IllegalArgumentException nullProfileException = assertThrows(IllegalArgumentException.class, () -> {
      storage.savePlantToProfile(p1, nullProfile);
    });
    assertEquals("Invalid input", nullProfileException.getMessage());

    IllegalArgumentException nullPlantException = assertThrows(IllegalArgumentException.class, () -> {
      storage.savePlantToProfile(null, testP1);
    });
    assertEquals("Invalid input", nullPlantException.getMessage());
  }

  @Test
  public void testSavePlantWhenNoProfilesExist(){
   
    IllegalArgumentException nullProfileException = assertThrows(IllegalArgumentException.class, () -> {
       storage.savePlantToProfile(p1, testP3);
    });
    assertEquals("Invalid input", nullProfileException.getMessage());
  }

}
