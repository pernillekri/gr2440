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
 * The PlantTrackerPersistence class handles the persistence of profiles
 * {@see core.Profile} and
 * plants {@see core.Plant} for the Plant Tracker {@see core.PlantTracker}
 * application.
 * 
 * <p>
 * It uses the Jackson library for JSON serialization and deserialization.
 * It also manages the reading and writing of data to a specified
 * JSON file.
 * 
 */ 
public class JsonPlantTrackerPersistence implements PlantTrackerPersistence {

  private ObjectMapper mapper;
  private Path saveFilePath;
  private String filename;

  public JsonPlantTrackerPersistence() {
    this.mapper = createObjectMapper();
    this.filename = "PlantTracker.json";
    this.saveFilePath = setSaveFile(filename);
  }

  public JsonPlantTrackerPersistence(String testFilename) {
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
   * <li>@param saveFile the name of the file to be saved.
   * <li>@return a Path object for the file path.
   */
  public Path setSaveFile(String saveFile) {
    return Paths.get(System.getProperty("user.home"), saveFile);
  }

  public Path getSaveFilePath() {
    return this.saveFilePath;
  }

  /**
   * Creates the necessary directories and save file if it does not already
   * exist.
   * 
   * <li>@throws IOException if an I/O error occurs.
   */
  public void createFileIfNotExists() throws IOException {
    Files.createDirectories(this.getSaveFilePath().getParent());
    if (!Files.exists(this.getSaveFilePath())) {
      Files.createFile(this.getSaveFilePath());
    }
  }

  /**
   * Loads a PlantTracker object {@see core.PlantTracker} if there are profiles
   * existing in the users computer.
   * If there is no file it creates a new, empty PlantTracker object
   * {@see core.PlantTracker}.
   * 
   * <li>@return a PlantTracker {@see core.PlantTracker}
   */
  public PlantTracker loadTracker() {
    try {
      Files.createDirectories(this.getSaveFilePath().getParent());
      if (!Files.exists(this.getSaveFilePath())) {
         //System.out.println("loading new tracker:");
        return new PlantTracker();
      } else if (Files.size(this.getSaveFilePath()) == 0) {
         //System.out.println("file found, but empty: loading new tracker");
        return new PlantTracker();
      } else {
         //System.out.println("Fil funnet, leser PlantTracker fra fil");
        try (Reader reader = new FileReader(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
          return mapper.readValue(reader, PlantTracker.class);
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }

  }

  /**
   * Saves the specified Profile object {@see core.Profile} to the JSON file.
   * 
   * @param profile the Profile object to save.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile is null.
   */
  public boolean saveProfile(Profile profile) throws IOException {
    if (profile == null) {
      throw new IllegalArgumentException("Profile can not be null");
    }
    createFileIfNotExists();
    List<Profile> allProfiles = loadAllProfiles();
    allProfiles.add(profile);
    return saveAllProfiles(allProfiles);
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
   * Loads all profiles from the JSON file in a list.
   * 
   * @return a list of Profile objects {@see core.Profile} loaded from the file.
   * @throws IOException if an I/O error occurs.
   */
  public ArrayList<Profile> loadAllProfiles() throws IOException {
    createFileIfNotExists();

    if (Files.size(saveFilePath) == 0) {
      return new ArrayList<>();
    }

    try (Reader reader = new FileReader(saveFilePath.toFile(), StandardCharsets.UTF_8)) {

      PlantTracker plantTracker = mapper.readValue(reader, PlantTracker.class);
      return plantTracker.getProfiles();

    } catch (Exception e) {
      e.printStackTrace();
      throw new IOException("Error loading profiles", e);
    }
  }

  /**
   * Saves all profiles in the list to the JSON file.
   * 
   * @param profiles the list of Profile {@see core.Profile} objects to save.
   * @throws IOException if an I/O error occurs.
   */
  public boolean saveAllProfiles(List<Profile> profiles) throws IOException {
    PlantTracker plantTracker = new PlantTracker();
    try {
      createFileIfNotExists();
      clearFile();
      profiles.stream().forEach(p -> plantTracker.localSaveProfile(p));

      try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
        mapper.writerWithDefaultPrettyPrinter().writeValue(writer, plantTracker);
      }
      return true;
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }

  }

  /**
   * Changes the full name of the specified profile {@see core.Profile} to a new
   * name.
   * 
   * @param profile the Profile object {@see core.Profile} whose name is to be
   *                changed.
   * @param newName the new full name to set.
   * @throws IOException if an I/O error occurs.
   */
  public boolean changeProfile(Profile profile, String newName) throws IOException {
    if (profile == null || newName == null) {
      throw new IllegalArgumentException("Inputs can not be null.");
    }
    List<Profile> allProfiles = loadAllProfiles();
    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setFullName(newName);
      }
    }
    return saveAllProfiles(allProfiles);
  }

  /**
   * Changes the age of the specified profile {@see core.Profile} to a new age.
   * 
   * @param profile the Profile {@see core.Profile} object whose age is to be
   *                changed.
   * @param newAge  the new age to set.
   * @throws IOException if an I/O error occurs.
   */
  public boolean changeProfile(Profile profile, int newAge) throws IOException {
    if (profile == null || newAge < 0) {
      throw new IllegalArgumentException("Invalid inputs.");
    }
    List<Profile> allProfiles = loadAllProfiles();

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setAge(newAge);
      }
    }
    return saveAllProfiles(allProfiles);
  }

  /**
   * Saves a plant {@see core.Plant} to the specified profile {@see core.Profile}.
   * 
   * @param plant   the Plant {@see core.Plant} object to save.
   * @param profile the Profile {@see core.Profile} object to which the plant is
   *                to be added.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile does not exist or any input
   *                                  is invalid.
   */
  public boolean savePlantToProfile(Plant plant, String token) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (token == null || plant == null || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }
    // boolean profileExists = allProfiles.stream().anyMatch(p -> p.equalsProfile(profile));
    // if (!profileExists) {
    //   throw new IllegalArgumentException("The provided profile does not exist.");
    // }
    
    // for (Profile p : allProfiles) {
    //   if (p.equalsProfile(profile) && !p.hasPlant(plant)) {
    //     p.addPlant(plant);
    //   }
    // }

    Profile profile = allProfiles.stream().filter(p -> p.getToken().equals(token)).findFirst().orElseThrow(() -> new IllegalArgumentException("Profile does not exist"));

    if (profile.hasPlant(plant)) {
      throw new IllegalArgumentException("Profile already contains this plant");
    } else {
      profile.addPlant(plant);
    }

    return saveAllProfiles(allProfiles);
  }

  /**
   * Changes the name of a plant {@see core.Plant} in the specified profile
   * {@see core.Profile} to a new name.
   * 
   * @param profile the Profile object {@see core.Profile}containing the plant.
   * @param plant   the Plant {@see core.Plant} object to rename.
   * @param newName the new name for the plant.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile does not exist or any input
   *                                  is invalid.
   */
  public boolean changePlantName(Profile profile, Plant plant, String newName) throws IOException {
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
    return saveAllProfiles(allProfiles);
  }

  /**
   * Changes the age of a plant {@see core.Plant} in the specified profile
   * {@see core.Profile} to a new age.
   * 
   * @param profile the Profile {@see core.Profile} object that contains the
   *                plant.
   * @param plant   the Plant {@see core.Plant} object whose age is to be changed.
   * @param newAge  the new age for the plant.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile does not exist in the file,
   *                                  any input is
   *                                  invalid, or the provided profile does not
   *                                  contain the provided plant.
   */
  public boolean changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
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
          ;
          break;
        } else {
          throw new IllegalArgumentException("The provived profile does not contain the provided plant");
        }
      }
    }
    return saveAllProfiles(allProfiles);
  }

  /**
   * A method that is used to delete a saved plant object {@see core.Plant} from a
   * saved profile {@see core.Profile}.
   * 
   * @param profile the Profile {@see core.Profile} object that contains the
   *                plant.
   * @param plant   the Plant {@see core.Plant} object that will be deleted from
   *                the profile.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile does not exist in the file or
   *                                  any
   *                                  input is invalid.
   * @throws IllegalArgumentException if the provided plant does not exist in the
   *                                  given profile
   */
  public boolean deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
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

    return saveAllProfiles(allProfiles);
  }

  /**
   * A method that is used to remove a saved watering day from a plant object
   * {@see core.Plant} in a saved profile {@see core.Profile}.
   * 
   * @param profile the Profile {@see core.Profile} object that contains the
   *                plant.
   * @param plant   the Plant {@see core.Plant} object that contains the watering
   *                day that is to be deleted.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile does not exist in the file or
   *                                  any input is invalid.
   * @throws IllegalArgumentException if the provided plant does not exist in the
   *                                  given profile
   */
  public boolean removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null || allProfiles.isEmpty()) {
      throw new IllegalArgumentException("Invalid input");
    }

    if (day == null) {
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

    neededPlant.removeWateringDay(day);
    return saveAllProfiles(allProfiles);

  }

  /**
   * A method that is used to add a watering day to a saved plant object
   * {@see core.Plant} in a saved profile {@see core.Profile} (saved in the JSON
   * file).
   * 
   * <li>@param profile the Profile {@see core.Profile} object that contains the
   * plant.
   * <li>@param plant the Plant {@see core.Plant} object that the watering day
   * will be added to.
   * <li>@throws IOException if an I/O error occurs.
   * <li>@throws IllegalArgumentException if the profile does not exist in the
   * file
   * or any input is invalid.
   * <li>@throws IllegalArgumentException if the provided plant does not exist in
   * the
   * given profile
   */
  public boolean addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profile == null || plant == null) {
      throw new IllegalArgumentException("Invalid input");
    }
    if (allProfiles.isEmpty()) {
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
    return saveAllProfiles(allProfiles);
  }

  @SuppressWarnings("exports")
  @Override
  public Profile loadProfile(String username, String password) throws IOException {
    if (username == null || password == null) {
      throw new IllegalArgumentException("Username and/or password can not be null.");
    }
    List<Profile> allprofiles = loadAllProfiles();

    Profile matchingProfile = allprofiles.stream()
        .filter(p -> p.getUsername().equals(username) && p.getPassword().equals(password))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("The provided profile does not exist."));

    return matchingProfile;
  }
 //TODO: JAVADOCS
  @SuppressWarnings("exports")
  @Override
  public Profile loadProfile(String token) throws IOException {
    if (token == null) {
      throw new IllegalArgumentException("Token can not be null.");
    }

    List<Profile> allProfiles = loadAllProfiles();

    Profile matchingProfile = allProfiles.stream()
        .filter(p -> p.getToken().equals(token))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("The provided profile does not exist."));
    return matchingProfile;
  }

  @Override
  public Plant loadPlant(String plantToken) throws IOException {
    if (plantToken == null) {
          throw new IllegalArgumentException("Token can not be null.");
        }

      List<Profile> allProfiles = loadAllProfiles();

      // Plant matchingPlant = allProfiles.stream()
      //                                 .filter(p -> p.ha);
      return null;
  }

  // //TODO:
  // @SuppressWarnings("exports")
  // @Override
  // public Plant loadPlant(Profile profile, String token) throws IOException {
  //   if (token == null) {
  //     throw new IllegalArgumentException("Token can not be null.");
  //   }

  //   List<Profile> allProfiles = loadAllProfiles();

  //   Profile matchingProfile = allProfiles.stream()
  //       .filter(p -> p.equals(profile))
  //       .findFirst()
  //       .orElseThrow(() -> new IllegalArgumentException("The provided profile does not exist."));

  //   Plant matchingPlant = matchingProfile.getPlants().stream()
  //                  .filter(n -> n.getToken().equals(token))
  //                  .findFirst()
  //                  .orElseThrow(() -> new IllegalArgumentException("The plant does not exist in the profile."));

  //   return matchingPlant;
  // }

  /**
   * A method that is used to clear the existing JSON file's contents.
   * 
   * <li>@throws IOException if the file was not found, ioException occurs.
   */
  public void clearFile() {
    try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
      writer.write("");
    } catch (IOException ioe) {
      System.out.println("File was not found");
    }
  }

  public static void main(String[] args) {
    JsonPlantTrackerPersistence storage = new JsonPlantTrackerPersistence();

    // Instansiering og lagring av profiler:
    Profile pernille = new Profile("Pernille Kristensen", 20, "per", "p");
    Profile emma = new Profile("Emma Ruhcheva", 21, "emm", "e");
    Profile siri = new Profile("Siri Skjørestad", 21, "sir", "s");
    Profile jessica = new Profile("Jessica Liu", 21, "jes", "j");
    ArrayList<Profile> oss = new ArrayList<Profile>(List.of(pernille, emma, siri,
        jessica));

    // Instansiering av planter:
    Plant p1 = new Plant("Sussy", "orkide", 1);
    Plant p2 = new Plant("Ingebord", "kantarell", 2);
    Plant p3 = new Plant("Askeladden", "kantarell", 3);

    try {
      storage.saveAllProfiles(oss);
      System.out.println(storage.loadAllProfiles());

      storage.savePlantToProfile(p1, emma.getToken());
      storage.addDayToPlant(emma, p1, "Monday");
      // storage.addDayToPlant(emma, p1, "Tuesday");

    } catch (IOException ioe) {
      System.out.println("feil");
    }
    // storage.clearFile();
  }

}
