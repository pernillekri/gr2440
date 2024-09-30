package core.PlantTrackerStorage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import core.Profile;

public class JSONPlantTrackerStorage implements PlantTrackerStorage {

  private String directoryPath;
  private String filename;
  private Path path;
  private ObjectMapper objectMapper;

  public JSONPlantTrackerStorage() {

    this.directoryPath = "/core/src/main/java/core/PlantTrackerStorage";
    this.filename = "Profiles.json";
    this.path = getPath();
    this.objectMapper = new ObjectMapper();
  }

  public Path getPath() {
    return Paths.get(directoryPath, filename);
  }

  public void createFileIfNotExists() throws IOException {
    Files.createDirectories(path.getParent());
    if (!Files.exists(path)) {
      Files.createFile(path);
    }
  }

  // Storing profiles:
  @Override
  public void saveProfile(Profile profile) throws IOException {
    createFileIfNotExists();

    ObjectNode node = objectMapper.createObjectNode();

    String firstName = profile.getFirstName();
    String lastName = profile.getLastName();
    String age = Integer.toString(profile.getAge());


    node.put("name", firstName + " " + lastName);
    node.put("age", age);


    // try (BufferedWriter writer = Files.newBufferedWriter(this.path,
    //     StandardOpenOption.APPEND)) {
    //   String line = firstName + "," + lastName + "," + age;
    //   writer.write(line);
    //   writer.newLine();
    // }
  }


  @Override
  public void changeProfile(Profile profile, String newName) throws IOException {

    List<Profile> allProfiles = loadAllProfiles();

    String[] nameParts = newName.split(" ");
    String newFirstName = nameParts[0];
    String newLastName = nameParts[1];

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setFirstName(newFirstName);
        p.setLastName(newLastName);
      }
    }
    saveAllProfiles(allProfiles);
  }

  @Override
  public void changeProfile(Profile profile, int newAge) throws IOException {

    List<Profile> allProfiles = loadAllProfiles();

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setAge(newAge);
      }
    }
    saveAllProfiles(allProfiles);
  }

  // Helper method:
  private void saveAllProfiles(List<Profile> profiles) throws IOException {
    createFileIfNotExists();

    try (BufferedWriter writer = Files.newBufferedWriter(this.path, StandardOpenOption.TRUNCATE_EXISTING)) {
      objectMapper.writeValue(writer, profiles); 
    }

    // try (BufferedWriter writer = Files.newBufferedWriter(this.path,
    //     StandardOpenOption.TRUNCATE_EXISTING)) {
    //   for (Profile profile : profiles) {
    //     String line = String.format("%s %s, %s", profile.getFirstName(), profile.getLastName(), profile.getAge());
    //     writer.write(line);
    //     writer.newLine();
    //   }
    // }

  }
  // Loading profiles;

  public ArrayList<Profile> loadAllProfiles() throws IOException {
    createFileIfNotExists();

    if(Files.size(this.getPath()) == 0){
      return new ArrayList<>();
    }
    
    
    
    try (BufferedReader reader = Files.newBufferedReader(this.getPath())) {
      
    }
    return new ArrayList<>();

    // try (BufferedReader reader = Files.newBufferedReader(this.path)) {
    //   return reader.lines().map(line -> {
    //     String[] parts = line.split(",");

    //     if (parts.length != 3) {
    //       System.err.println("Invalid line format: " + line); // for debugging
    //       return null;
    //     }

    //     try {
    //       String firstName = parts[0];
    //       String lastName = parts[1];
    //       int age = Integer.parseInt(parts[2].trim());

    //       String wholeName = firstName + " " + lastName;

    //       return new Profile(wholeName, age);
    //     } catch (NumberFormatException e) {
    //       return null;
    //     }

    //   }).filter(profile -> profile != null)
    //       .collect(Collectors.toCollection(ArrayList::new));
    // }
  }

  //NOTE: the change profile methods have not been implemented in the ui yet.

  // METHOD CREATED FOR TESTING!!
  public void clearFile() throws IOException{
  createFileIfNotExists();

  try (BufferedWriter writer = Files.newBufferedWriter(this.path,
  StandardOpenOption.TRUNCATE_EXISTING)) {
  }
  }
}
