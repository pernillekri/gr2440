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
    createFileIfNotExists();

    if (Files.size(saveFilePath) == 0) {
      return new ArrayList<>();
    }

    System.out.println("File size: " + Files.size(saveFilePath));

    try (Reader reader = new FileReader(saveFilePath.toFile(), StandardCharsets.UTF_8)) {

      PlantTracker plantTracker = mapper.readValue(reader, PlantTracker.class);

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
    boolean profileExists = allProfiles.stream().anyMatch(p -> p.equalsProfile(profile));
    if (!profileExists) {
      throw new IllegalArgumentException("The provided profile does not exist.");
    }

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile) && !p.hasPlant(plant)) {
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
              .setAge(newAge);;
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

    if (profile == null || plant == null || allProfiles.isEmpty()) {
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

  public static void main(String[] args) {
    PlantTrackerPersistence storage = new PlantTrackerPersistence();

    // Instansiering og lagring av profiler:
    Profile pernille = new Profile("Pernille Kristensen", 20, "per", "p");
    Profile emma = new Profile("Emma Ruhcheva", 21, "emm", "e");
    Profile siri = new Profile("Siri Skjørestad", 21, "sir", "s");
    Profile jessica = new Profile("Jessica Liu", 21, "jes", "j");
    ArrayList<Profile> oss = new ArrayList<Profile>(List.of(pernille, emma, siri, jessica));

    // Instansiering av planter:
    Plant p1 = new Plant("Sussy", "orkide", 1);
    Plant p2 = new Plant("Ingebord", "kantarell", 2);
    Plant p3 = new Plant("Askeladden", "kantarell", 3);

    try {
      storage.saveAllProfiles(oss);
      System.out.println(storage.loadAllProfiles());

      storage.savePlantToProfile(p1, emma);
      storage.addDayToPlant(emma, p1, "Monday");
      storage.addDayToPlant(emma, p1, "Tuesday");
      storage.removeDayFromPlant(emma, p1, "Monday");
      // storage.deletePlantFromProfile(emma, p1);
      // storage.changePlantName(emma, p1, "Veronika");

    } catch (IOException ioe) {
      System.out.println("feil");
    }

  }
}
