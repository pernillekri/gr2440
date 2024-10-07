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

  public Path setSaveFile(String saveFile) {
    return Paths.get(System.getProperty("user.home"), saveFile);
  }

  public Path getSaveFilePath() {
    return this.saveFilePath;
  }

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

  public void saveProfile(Profile profile) throws IOException {
    if (profile == null) {
      throw new IllegalArgumentException("Profile can not be null");
    }
    createFileIfNotExists();
    List<Profile> allProfiles = loadAllProfiles();

    allProfiles.add(profile);
    saveAllProfiles(allProfiles);
  }

  public void deleteTestFile() throws IOException {
    Files.createDirectories(this.getSaveFilePath().getParent());
    Files.deleteIfExists(this.getSaveFilePath());
  }

  public ArrayList<Profile> loadAllProfiles() throws IOException {
    // createFileIfNotExists();

    if (Files.size(saveFilePath) == 0) {
      return new ArrayList<>();
    }

    System.out.println("File size: " + Files.size(saveFilePath));

    try (Reader reader = new FileReader(saveFilePath.toFile(), StandardCharsets.UTF_8)) {

      PlantTracker plantTracker = mapper.readValue(reader, PlantTracker.class);
      System.out.println(plantTracker);
      
      return new ArrayList<>(plantTracker.getProfiles());
    } catch (Exception e) {
      e.printStackTrace();
      throw new IOException("Error loading profiles", e);
    }
  }

  private void saveAllProfiles(List<Profile> profiles) throws IOException {
    PlantTracker plantTracker = new PlantTracker();

    createFileIfNotExists();
    clearFile();
    profiles.stream().forEach(p -> plantTracker.localSaveProfile(p));

    try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
      mapper.writerWithDefaultPrettyPrinter().writeValue(writer, plantTracker);
    }
  }

  public void changeProfile(Profile profile, String newName) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();
    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setFullName(newName);
      }
    }
    saveAllProfiles(allProfiles);
  }

  public void changeProfile(Profile profile, int newAge) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setAge(newAge);
        }
    }
    saveAllProfiles(allProfiles);
  }

  public void savePlantToProfile(Plant plant, Profile profile) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }
    if (!allProfiles.contains(profile)) {
      throw new IllegalArgumentException("Profile non existant in file");
    }

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        if (!p.hasPlant(plant)) {
          throw new IllegalArgumentException("Plant not contained in this profile");
        }
        p.addPlant(plant);
      }
    }
    saveAllProfiles(allProfiles);
  }

  public void changePlantName(Profile profile, Plant plant, String newName) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null || newName == null || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }

    if (!allProfiles.contains(profile)) {
      throw new IllegalArgumentException("Profile non existant in file");
    }

    if (!profile.hasPlant(plant)) {
      throw new IllegalArgumentException("The provided profile does not have the provided plant.");
    }

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.removePlant(plant);
        plant.setName(newName);
        p.addPlant(plant);
      }
    }
    saveAllProfiles(allProfiles);

  }

  public void changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null || newAge < 1 || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }

    if (!allProfiles.contains(profile)) {
      throw new IllegalArgumentException("Profile non existant in file");
    }

    if (!profile.hasPlant(plant)) {
      throw new IllegalArgumentException("The provided profile does not have the provided plant.");
    }

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.removePlant(plant);
        plant.setAge(newAge);
        p.addPlant(plant);
      }
    }
    saveAllProfiles(allProfiles);
  }

  public void deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }

    if (!profile.hasPlant(plant)) {
      throw new IllegalArgumentException("The provided profile does not contain the provided plant");
    }

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.removePlant(plant);
      }
    }
    saveAllProfiles(allProfiles);

  }

  public void removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();
    if (profile == null || plant == null) {
      throw new IllegalArgumentException("Can not alter plant or profile");
    }
    if (allProfiles.isEmpty() || !profile.hasPlant(plant)) {
      throw new IllegalArgumentException("Non existent Profile or Profile does not contain Plant");
    }

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.removePlant(plant);
        plant.removeWateringDay(day);
        p.addPlant(plant);
      }
    }
    saveAllProfiles(allProfiles);

  }

  public void addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null) {
      throw new IllegalArgumentException("Can not alter plant or profile");
    }
    if (allProfiles.isEmpty() || !profile.hasPlant(plant)) {
      throw new IllegalArgumentException("Non existent Profile or Profile does not contain Plant");
    }

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.removePlant(plant);
        plant.addWateringDay(day);
        p.addPlant(plant);
      }
    }
    saveAllProfiles(allProfiles);
  }

  // METHOD FOR TESTING:
  public void clearFile() {

    try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
      writer.write("");
    } catch (IOException ioe) {
      System.out.println("File was not found");
    }
  }

  public static void main(String[] args) {
    PlantTrackerPersistence storage = new PlantTrackerPersistence();

    Profile pernille = new Profile("Pernille Kristensen", 20, "per", "p");
    Profile emma = new Profile("Emma Ruhcheva", 21, "emm", "e");
    Profile siri = new Profile("Siri Skjørestad", 21, "sir", "s");
    Profile jessica = new Profile("Jessica Liu", 21, "jes", "j");

    Profile bella = new Profile("Bella Swan", 17, "bel", "b");
    
    ArrayList<Profile> oss = new ArrayList<Profile>(List.of(pernille, emma, siri, jessica));

    try {
      storage.saveAllProfiles(oss);
      System.out.println(storage.loadAllProfiles());

      System.out.println(storage.loadTracker());

      // storage.changeProfile(pernille, "Valborg Hansen");
      // storage.changeProfile(emma, 100);
      // System.out.println(storage.loadAllProfiles());

    } catch (IOException ioe) {
      System.out.println("feil");
    }

  }
}
