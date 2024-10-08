package json;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

import core.Plant;
import core.PlantTracker;
import core.Profile;
import json.internal.PlantTrackerModule;

/**
 * The PlantTrackerPersistence class handles the persistence of profiles and
 * plants
 * for the Plant Tracker application. It utilizes Jackson for JSON serialization
 * and
 * deserialization and manages the reading and writing of data to a specified
 * JSON file.
 */
public class PlantTrackerPersistence {

  private ObjectMapper mapper;
  private Path saveFilePath;
  private String filename;

  public PlantTrackerPersistence() {
    this.mapper = createObjectMapper();
    this.filename = "PlantTracker.json";
    this.saveFilePath = setSaveFile(filename);
  }

  public PlantTrackerPersistence(String testFilename) {
    this.mapper = createObjectMapper();
    this.filename = testFilename;
    this.saveFilePath = setSaveFile(filename);
  }

  public static SimpleModule createJacksonModule() {
    return new PlantTrackerModule();
  }

  public static ObjectMapper createObjectMapper() {
    return new ObjectMapper().registerModule(createJacksonModule());
  }

  /**
   * Sets the file path for saving the data based on the provided filename.
   * 
   * @param saveFile the name of the file to be saved.
   * @return a Path object representing the file path.
   */
  public Path setSaveFile(String saveFile) {
    return Paths.get(System.getProperty("user.home"), saveFile);
  }

  public Path getSaveFilePath() {
    return this.saveFilePath;
  }

  /**
   * Creates the necessary directories and the save file if it does not already
   * exist.
   * 
   * @throws IOException if an I/O error occurs.
   */
  public void createFileIfNotExists() throws IOException {
    Files.createDirectories(this.getSaveFilePath().getParent());
    if (!Files.exists(this.getSaveFilePath())) {
      Files.createFile(this.getSaveFilePath());
    }
  }

  public PlantTracker loadTracker(){
    try{
      Files.createDirectories(this.getSaveFilePath().getParent());
      if (!Files.exists(this.getSaveFilePath())) {
        System.out.println("Save file not found, creating new PlantTracker instance.");
        return new PlantTracker();
      } else {
          Reader reader = new FileReader(saveFilePath.toFile(), StandardCharsets.UTF_8);
          System.out.println("Loading PlantTracker from file.");
          System.out.println(mapper.readValue(reader, PlantTracker.class));
          return mapper.readValue(reader, PlantTracker.class);
      }
    }
    catch(Exception e){
      e.getStackTrace();
      System.out.println("Exception occurred, returning new PlantTracker instance.");
      return new PlantTracker();
    }
  }


  /**
   * Saves the specified profile to the JSON file.
   * 
   * @param profile the Profile object to save.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile is null.
   */
  public void saveProfile(Profile profile) throws IOException {
    if (profile == null) {
      throw new IllegalArgumentException("Profile can not be null");
    }
    createFileIfNotExists();
    List<Profile> allProfiles = loadAllProfiles();

    allProfiles.add(profile);
    saveAllProfiles(allProfiles);
  }

  /**
   * Deletes the test file if it exists.
   * 
   * @throws IOException if an I/O error occurs.
   */
  public void deleteTestFile() throws IOException {
    Files.createDirectories(this.getSaveFilePath().getParent());
    Files.deleteIfExists(this.getSaveFilePath());
  }

  /**
   * Loads all profiles from the JSON file.
   * 
   * @return a list of Profile objects loaded from the file.
   * @throws IOException if an I/O error occurs.
   */
  public ArrayList<Profile> loadAllProfiles() throws IOException {
    createFileIfNotExists();

    if (Files.size(saveFilePath) == 0) {
      return new ArrayList<>();
    }

    try (Reader reader = new FileReader(saveFilePath.toFile(), StandardCharsets.UTF_8)) {

      PlantTracker plantTracker = mapper.readValue(reader, PlantTracker.class);

      return new ArrayList<>(plantTracker.getProfiles());
    } 
  }

  /**
   * Saves all profiles to the JSON file.
   * 
   * @param profiles the list of Profile objects to save.
   * @throws IOException if an I/O error occurs.
   */
  public void saveAllProfiles(List<Profile> profiles) throws IOException {
    PlantTracker plantTracker = new PlantTracker();

    createFileIfNotExists();
    clearFile();
    profiles.stream().forEach(p -> plantTracker.localSaveProfile(p));

    try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
      mapper.writerWithDefaultPrettyPrinter().writeValue(writer, plantTracker);
    }
  }

  /**
   * Changes the full name of the specified profile to a new name.
   * 
   * @param profile the Profile object whose name is to be changed.
   * @param newName the new full name to set.
   * @throws IOException if an I/O error occurs.
   */
  public void changeProfile(Profile profile, String newName) throws IOException {
    if(profile == null || newName == null){
      throw new IllegalArgumentException("Inputs can not be null.");
    }
    List<Profile> allProfiles = loadAllProfiles();
    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setFullName(newName);
      }
    }
    saveAllProfiles(allProfiles);
  }

  /**
   * Changes the age of the specified profile to a new age.
   * 
   * @param profile the Profile object whose age is to be changed.
   * @param newAge  the new age to set.
   * @throws IOException if an I/O error occurs.
   */
  public void changeProfile(Profile profile, int newAge) throws IOException {
    if(profile == null || newAge < 0){
      throw new IllegalArgumentException("Invalid inputs.");
    }
    List<Profile> allProfiles = loadAllProfiles();

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setAge(newAge);
      }
    }
    saveAllProfiles(allProfiles);
  }

  /**
     * Saves a plant to the specified profile.
     * 
     * @param plant   the Plant object to save.
     * @param profile the Profile object to which the plant is to be added.
     * @throws IOException              if an I/O error occurs.
     * @throws IllegalArgumentException if any input is invalid or if the profile
     *                                  does not exist.
     */
    public void savePlantToProfile(Plant plant, Profile profile) throws IOException {
      List<Profile> allProfiles = loadAllProfiles();

      if (profile == null || plant == null || allProfiles.isEmpty()) {
        throw new IllegalArgumentException("Invalid input");
      }
      boolean profileExists = allProfiles.stream().anyMatch(p -> p.equalsProfile(profile));
      if (!profileExists) {
        throw new IllegalArgumentException("The provided profile does not exist.");
      }

      for (Profile p : allProfiles) {
        if (p.equalsProfile(profile) && !p.hasPlant(plant)) {
          p.addPlant(plant);
        }else{
          throw new IllegalArgumentException("Plant already contained to profile.");
        }
      }
      saveAllProfiles(allProfiles);
    }

  /**
   * Changes the name of a plant in the specified profile to a new name.
   * 
   * @param profile the Profile object containing the plant.
   * @param plant   the Plant object to rename.
   * @param newName the new name for the plant.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if any input is invalid or if the plant does
   *                                  not exist in the profile.
   */
  public void changePlantName(Profile profile, Plant plant, String newName) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null || newName == null || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }

    boolean profileExists = allProfiles.stream().anyMatch(p -> p.equalsProfile(profile));
    if (!profileExists) {
      throw new IllegalArgumentException("The provided profile does not exist.");
    }

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {

        p.getPlants().stream()
            .filter(s -> s.compareTo(plant) == 0)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("The provided plant does not exist in the profile."))
            .setName(newName);
        break;
      }
    }
    saveAllProfiles(allProfiles);
  }

  /**
   * Changes the age of a plant in the specified profile to a new age.
   * 
   * @param profile the Profile object containing the plant.
   * @param plant   the Plant object whose age is to be changed.
   * @param newAge  the new age for the plant.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if any input is invalid or if the plant does
   *                                  not exist in the profile.
   */
  public void changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null || newAge < 1 || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }

    boolean profileExists = allProfiles.stream().anyMatch(p -> p.equalsProfile(profile));
    if (!profileExists) {
      throw new IllegalArgumentException("The provided profile does not exist.");
    }

    for (Profile profile2 : allProfiles) {
      if (profile2.equalsProfile(profile)) {
        if (profile2.hasPlant(plant)) {

          profile2.getPlants().stream()
              .filter(p -> p.compareTo(plant) == 0)
              .findFirst()
              .orElseThrow(() -> new IllegalArgumentException("The provided plant does not exist in the profile."))
              .setAge(newAge);
          break;
        } else {
          throw new IllegalArgumentException("The provived profile does not contain the provided plant");
        }
      }
    }
    saveAllProfiles(allProfiles);
  }

  public void deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }

    Profile matchedProfile = allProfiles.stream()
        .filter(p -> p.equalsProfile(profile))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("The provided profile does not exist."));

    Plant plantToRemove = matchedProfile.getPlants().stream()
        .filter(p -> p.compareTo(plant) == 0)
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("The provided plant does not exist in the given profile"));

    matchedProfile.removePlant(plantToRemove);

    saveAllProfiles(allProfiles);
  }

  public void removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }

    if(day == null){
      throw new IllegalArgumentException("Invalid input");
    }

    Profile matchingProfile = allProfiles.stream()
        .filter(p -> p.equalsProfile(profile))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("The provided profile does not exist."));

    Plant neededPlant = matchingProfile.getPlants().stream()
        .filter(p -> p.compareTo(plant) == 0)
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("The provided profile does not exist."));

    neededPlant.removeWateringDay(day);
    saveAllProfiles(allProfiles);

  }

  public void addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null) {
      throw new IllegalArgumentException("Invalid input");
    }
    if( allProfiles.isEmpty()){
      throw new IllegalArgumentException("Invalid input");
    }

    Profile matchingProfile = allProfiles.stream()
        .filter(p -> p.equalsProfile(profile))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("The provided profile does not exist."));

    Plant neededPlant = matchingProfile.getPlants().stream()
        .filter(p -> p.compareTo(plant) == 0)
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("The provided plant does not exist in the profile."));

    neededPlant.addWateringDay(day);
    saveAllProfiles(allProfiles);
  }

  public void clearFile() {

    try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
      writer.write("");
    } catch (IOException ioe) {
      System.out.println("File was not found");
    }
  }

  // public static void main(String[] args) {
  //   PlantTrackerPersistence storage = new PlantTrackerPersistence();

  //   // Instansiering og lagring av profiler:
  //   Profile pernille = new Profile("Pernille Kristensen", 20, "per", "p");
  //   Profile emma = new Profile("Emma Ruhcheva", 21, "emm", "e");
  //   Profile siri = new Profile("Siri Skjørestad", 21, "sir", "s");
  //   Profile jessica = new Profile("Jessica Liu", 21, "jes", "j");
  //   ArrayList<Profile> oss = new ArrayList<Profile>(List.of(pernille, emma, siri, jessica));

  //   // Instansiering av planter:
  //   Plant p1 = new Plant("Sussy", "orkide", 1);
  //   Plant p2 = new Plant("Ingebord", "kantarell", 2);
  //   Plant p3 = new Plant("Askeladden", "kantarell", 3);

  //   try {
  //     storage.saveAllProfiles(oss);
  //     System.out.println(storage.loadAllProfiles());

  //     storage.savePlantToProfile(p1, emma);
  //     // storage.addDayToPlant(emma, p1, "Monday");
  //     // storage.addDayToPlant(emma, p1, "Tuesday");
  //     // storage.removeDayFromPlant(emma, p1, "Monday");
  //     // storage.deletePlantFromProfile(emma, p1);
  //     // storage.changePlantName(emma, p1, "Veronika");

  //   } catch (IOException ioe) {
  //     System.out.println("feil");
  //   }

  // }
}
