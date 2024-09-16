package core.PlantTrackerStorage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import core.Profile;

public class CSVPlantTrackerStorage implements PlantTrackerStorage {

  // data will be saved in the format:
  // ProfileName, PlantName,PlantAge, WateringDays (watering days separert med
  // komma;)
  private final Path path;

  public CSVPlantTrackerStorage(Path path) {
    this.path = Objects.requireNonNull(path);
  }

  @Override
  public void saveProfile(Profile profile) throws IOException {

    String firstName = profile.getFirstName();
    String lastName = profile.getLastName();
    int age = profile.getAge();

    try (BufferedWriter writer = Files.newBufferedWriter(this.path, StandardOpenOption.CREATE,
        StandardOpenOption.APPEND)) {
      String line = String.format("%s %s, %s", firstName, lastName, age);
      writer.write(line);
      writer.newLine();
    }
  }

  public ArrayList<Profile> loadAllProfiles() throws IOException {
    try (BufferedReader reader = Files.newBufferedReader(this.path)) {
      return reader.lines().map(line -> {
        
        String[] parts = line.split(",");
        String firstName = parts[0];
        String lastName = parts[1];
        int age = Integer.parseInt(parts[2].trim());

        String wholeName = firstName + " " + lastName;

        return new Profile(wholeName, age);
      }).collect(Collectors.toCollection(ArrayList::new)); // samler alle guesses i en ny liste. Denne listen er
                                                           // spillets totalgame guesses.
    }
  }

  public void changeProfile(Profile profile, String newName) {
    // TODO:

  }

  public void changeProfile(Profile profile, int newAge) {
    // TODO:

  }

}
