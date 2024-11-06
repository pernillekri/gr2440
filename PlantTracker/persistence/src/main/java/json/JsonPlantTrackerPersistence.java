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
 *
 * <p>
 * It uses the Jackson library for JSON serialization and deserialization.
 * It also manages the reading and writing of data to a specified
 * JSON file.
 * @author Emma Ruhcheva
 * @author Pernille Kristensen
 */
public class JsonPlantTrackerPersistence implements PlantTrackerPersistence {

  private ObjectMapper mapper;
  private Path saveFilePath;
  private String filename;

/**
 * Default constructor for the JsonPlantTrackerPersistence class.
 * Initializes the JSON mapper, sets the filename to "PlantTracker.json",
 * and sets the save file path.
 */
/**
 * Default constructor for the JsonPlantTrackerPersistence class.
 * Initializes the JSON mapper, sets the filename to "PlantTracker.json",
 * and sets the save file path.
 */
  public JsonPlantTrackerPersistence() {
    this.mapper = createObjectMapper();
    this.filename = "PlantTracker.json";
    this.saveFilePath = setSaveFile(filename);
  }

/**
 * Constructor for the JsonPlantTrackerPersistence class that allows
 * specifying a custom filename for the JSON file.
 *
 * @param testFilename the name of the file to be used for saving data.
 */
/**
 * Constructor for the JsonPlantTrackerPersistence class that allows
 * specifying a custom filename for the JSON file.
 *
 * @param testFilename the name of the file to be used for saving data.
 */
  public JsonPlantTrackerPersistence(String testFilename) {
    this.mapper = createObjectMapper();
    this.filename = testFilename;
    this.saveFilePath = setSaveFile(filename);
  }

/**
 * Creates and returns a new Jackson {@link SimpleModule} instance
 * specifically for the PlantTracker application.
 *
 * @return a new instance of {@link SimpleModule}.
 */
/**
 * Creates and returns a new Jackson {@link SimpleModule} instance
 * specifically for the PlantTracker application.
 *
 * @return a new instance of {@link SimpleModule}.
 */
  public static SimpleModule createJacksonModule() {
    return new PlantTrackerModule();
  }

/**
 * Creates and returns a configured {@link ObjectMapper} instance
 * with the necessary modules registered for the PlantTracker application.
 *
 * @return a configured {@link ObjectMapper} instance.
 */
/**
 * Creates and returns a configured {@link ObjectMapper} instance
 * with the necessary modules registered for the PlantTracker application.
 *
 * @return a configured {@link ObjectMapper} instance.
 */
  public static ObjectMapper createObjectMapper() {
    return new ObjectMapper().registerModule(createJacksonModule());
  }

  /**
   * Sets the file path for saving the data based on the provided filename.
   *
   * @param saveFile the name of the file to be saved.
   * @return a Path object for the file path.
   *
   * @param saveFile the name of the file to be saved.
   * @return a Path object for the file path.
   */
  public Path setSaveFile(String saveFile) {
    return Paths.get(System.getProperty("user.home"), saveFile);
  }

/**
 * Retrieves the file path where data is saved.
 *
 * @return a {@link Path} object representing the file path.
 */
/**
 * Retrieves the file path where data is saved.
 *
 * @return a {@link Path} object representing the file path.
 */
  public Path getSaveFilePath() {
    return this.saveFilePath;
  }

  /**
   * Creates the necessary directories and save file if it does not already
   * exist.
   *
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
   * @return a PlantTracker {@see core.PlantTracker}
   *
   * @return a PlantTracker {@see core.PlantTracker}
   */
  public PlantTracker loadTracker() throws IOException {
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
  }

  /**
   * Saves the specified Profile object {@see core.Profile} to the JSON file.
   *
   *
   * @param profile the Profile object to save.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile is null.
   * @return true if the profile was successfully saved to the file; false otherwise.
   * @return true if the profile was successfully saved to the file; false otherwise.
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
   *
   * @param profiles the list of Profile {@see core.Profile} objects to save.
   * @throws IOException if an I/O error occurs.
   * @return true if the profiles were successfully saved to the file; false otherwise.
   * @return true if the profiles were successfully saved to the file; false otherwise.
   */
  private boolean saveAllProfiles(List<Profile> profiles) throws IOException {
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
   *
   * @param profile the Profile object {@see core.Profile} whose name is to be
   *                changed.
   * @param newName the new full name to set.
   * @throws IOException if an I/O error occurs.
   *  @return true if the profile's name was succesfully changed; false otherwise.
   *  @return true if the profile's name was succesfully changed; false otherwise.
   */
  public boolean changeProfileName(Profile profile, String newName) throws IOException {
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
   *
   * @param profile the Profile {@see core.Profile} object whose age is to be
   *                changed.
   * @param newAge  the new age to set.
   * @throws IOException if an I/O error occurs.
   * @return true if the profile's age was succesfully changed; false otherwise.
   * @return true if the profile's age was succesfully changed; false otherwise.
   */
  public boolean changeProfileAge(Profile profile, int newAge) throws IOException {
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
   * Changes the username of the specified profile {@see core.Profile} to a new username.
   *
   * @param profile the Profile {@see core.Profile} object whose username is to be
   *                changed.
   * @param newUsername  the new username to set.
   * @throws IOException if an I/O error occurs.
   * @return true if the profile's username was succesfully changed; false otherwise.
   */
  public boolean changeProfileUsername(Profile profile, String newUsername) throws IOException {
    if (profile == null || newUsername == null) {
      throw new IllegalArgumentException("Invalid inputs");
    }
    List<Profile> allProfiles = loadAllProfiles();
    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setUsername(newUsername);
      }
    }
    return saveAllProfiles(allProfiles);
  }

    /**
   * Changes the pa swordof the specified profile {@see core.Profile} to a new password.
   *
   * @param profile the Profile {@see core.Profile} object whose password is to be
   *                changed.
   * @param newPassword the new apasswordto set.
   * @throws IOException if an I/O error occurs.
   * @return true if the profile's password was succesfully changed; false otherwise.
   */
  public boolean changeProfilePassword(Profile profile, String newPassword) throws IOException {
    if (profile == null || newPassword == null) {
      throw new IllegalArgumentException("Invalid inputs.");
    }
    List<Profile> allProfiles = loadAllProfiles();
    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setPassword(newPassword);
      }
    }
    return saveAllProfiles(allProfiles);
  }

  /**
   * Saves a plant {@see core.Plant} to the specified profile {@see core.Profile}.
   *
   *
   * @param plant   the Plant {@see core.Plant} object to save.
   * @param profileToken the Profile's token {@see core.Profile} to which the plant is
   *                to be added.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile does not exist or any input
   *                                  is invalid.
   * @return true if the plant was successfully saved to the profile; false otherwise.
   * @return true if the plant was successfully saved to the profile; false otherwise.
   */
  public boolean savePlantToProfile(Plant plant, String profileToken) throws IOException {
  public boolean savePlantToProfile(Plant plant, String profileToken) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    if (profileToken == null || plant == null || allProfiles.isEmpty()) {
    if (profileToken == null || plant == null || allProfiles.isEmpty()) {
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
    Profile profile = allProfiles.stream()
                                  .filter(p -> p.getToken()
                                  .equals(profileToken))
                                  .findFirst()
                                  .orElseThrow(() -> new IllegalArgumentException("Profile does not exist"));
    Profile profile = allProfiles.stream()
                                  .filter(p -> p.getToken()
                                  .equals(profileToken))
                                  .findFirst()
                                  .orElseThrow(() -> new IllegalArgumentException("Profile does not exist"));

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
   *
   * @param profile the Profile object {@see core.Profile}containing the plant.
   * @param plant   the Plant {@see core.Plant} object to rename.
   * @param newName the new name for the plant.
   * @throws IOException              if an I/O error occurs.
   * @throws IllegalArgumentException if the profile does not exist or any input
   *                                  is invalid.
   * @return true if the profile's name was changed successfully; false otherwise.
   * @return true if the profile's name was changed successfully; false otherwise.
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
   * @return true if the profile's age was changed succesfully, false otherwise.
   * @return true if the profile's age was changed succesfully, false otherwise.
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
   * @return true if the plant was successfully deleted; false otherwise.
   * @return true if the plant was successfully deleted; false otherwise.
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
   *  @return true if the watering day was successfully removed; false otherwise.
   *  @return true if the watering day was successfully removed; false otherwise.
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
   * @param profile the Profile {@see core.Profile} object that contains the
   *
   * @param profile the Profile {@see core.Profile} object that contains the
   * plant.
   * @param plant the Plant {@see core.Plant} object that the watering day
   * @param plant the Plant {@see core.Plant} object that the watering day
   * will be added to.
   * @param day the day to be added to the profile.
   * @param day the day to be added to the profile.
   * <li>@throws IOException if an I/O error occurs.
   * <li>@throws IllegalArgumentException if the profile does not exist in the
   * file
   * or any input is invalid.
   * <li>@throws IllegalArgumentException if the provided plant does not exist in
   * the
   * given profile
   * @return true if the day was succesfully saved to the profile; false otherwise.
   * @return true if the day was succesfully saved to the profile; false otherwise.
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

/**
 * Loads a Profile {@see core.Profile} by the provided username and password.
 *
 * Searches for a matching Profile among all saved profiles,
 * and returns it if it is found.
 *
 * @param username the username of the Profile
 * @param password the password of the Profile
 * @return the matching Profile if found
 * @throws IllegalArgumentException if the username or password is null,
 *                                  or if no matching Profile exists
 * @throws IOException if there is an error during loading profiles
 */
/**
 * Loads a Profile {@see core.Profile} by the provided username and password.
 *
 * Searches for a matching Profile among all saved profiles,
 * and returns it if it is found.
 *
 * @param username the username of the Profile
 * @param password the password of the Profile
 * @return the matching Profile if found
 * @throws IllegalArgumentException if the username or password is null,
 *                                  or if no matching Profile exists
 * @throws IOException if there is an error during loading profiles
 */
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


/**
 * Loads a Profile {@see core.Profile} by the provided token.
 *
 * Searches for a Profile that matches the specified token.
 * Throws an exception if the token is null or if no matching Profile is found.
 *
 * @param token the token of the Profile
 * @return the matching Profile if found
 * @throws IllegalArgumentException if the token is null or if no matching Profile exists
 * @throws IOException if there is an error during loading profiles
 */


/**
 * Loads a Profile {@see core.Profile} by the provided token.
 *
 * Searches for a Profile that matches the specified token.
 * Throws an exception if the token is null or if no matching Profile is found.
 *
 * @param token the token of the Profile
 * @return the matching Profile if found
 * @throws IllegalArgumentException if the token is null or if no matching Profile exists
 * @throws IOException if there is an error during loading profiles
 */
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

/**
 * Loads a Plant {@see core.Plant} by the provided token, and the token for the {@link core.Profile} to which it belongs.
 *
 * Searches for and returns a Plant among all saved profiles associated with the specified token.
 * Throws an exception if the token is null or if the Plant does not exist.
 *
 * @param plantToken the token of the Plant
 * @param profileToken the token of the Profile
 * @return the matching Plant if found
 * @throws IllegalArgumentException if the plant token is null or if the
 *                                  plant does not exist in any profile
 * @throws IOException if there is an error during loading profiles
 */
  @Override
  public Plant loadPlant(String profileToken, String plantToken) throws IOException {
    if (plantToken == null) {
          throw new IllegalArgumentException("Token can not be null.");
        }

      List<Profile> allProfiles = loadAllProfiles();

      Profile matchingProfile = allProfiles.stream()
                                .filter(p -> p.hasPlant(plantToken))
                                .findFirst().orElseThrow(() ->
                                 new IllegalArgumentException("The plant does not exist in any profile."));
      Profile matchingProfile = allProfiles.stream()
                                .filter(p -> p.hasPlant(plantToken))
                                .findFirst().orElseThrow(() ->
                                 new IllegalArgumentException("The plant does not exist in any profile."));

      Plant plant = matchingProfile.getPlants().stream()
                                  .filter(p -> p.getToken().equals(plantToken))
                                  .findFirst().orElseThrow(() ->
                                  new IllegalArgumentException("The plant does not exist in any profile."));
      return plant;
  }
      Plant plant = matchingProfile.getPlants().stream()
                                  .filter(p -> p.getToken().equals(plantToken))
                                  .findFirst().orElseThrow(() ->
                                  new IllegalArgumentException("The plant does not exist in any profile."));
      return plant;
  }

  /**
   * A method that is used to clear the existing JSON file's contents.
   *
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

  // public static void main(String[] args) {
  //   JsonPlantTrackerPersistence storage = new JsonPlantTrackerPersistence();

  //   // Instansiering og lagring av profiler:
  //   Profile pernille = new Profile("Pernille Kristensen", 20, "per", "p");
  //   Profile emma = new Profile("Emma Ruhcheva", 21, "emm", "e");
  //   Profile siri = new Profile("Siri Skjørestad", 21, "sir", "s");
  //   Profile jessica = new Profile("Jessica Liu", 21, "jes", "j");
  //   ArrayList<Profile> oss = new ArrayList<Profile>(List.of(pernille, emma, siri,
  //       jessica));

  //   // Instansiering av planter:
  //   Plant p1 = new Plant("Sussy", "orkide", 1);
  //   Plant p2 = new Plant("Ingebord", "kantarell", 2);
  //   Plant p3 = new Plant("Askeladden", "kantarell", 3);

  //   try {
  //     storage.saveAllProfiles(oss);
  //     System.out.println(storage.loadAllProfiles());

  //     storage.savePlantToProfile(p1, emma.getToken());
  //     storage.addDayToPlant(emma, p1, "Monday");
  //     // storage.addDayToPlant(emma, p1, "Tuesday");

  //   } catch (IOException ioe) {
  //     System.out.println("feil");
  //   }
  //   // storage.clearFile();
  // }
}
