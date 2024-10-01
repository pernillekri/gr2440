package file;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

import core.Profile;
import file.internal.PlantTrackerModule;

public class PlantTrackerPersistence {

  private ObjectMapper mapper;
  private Path saveFilePath;
  private String filename;

  public PlantTrackerPersistence() {
    this.mapper = createObjectMapper();
    this.filename = "PlantTracker.json";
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

  public void createFileIfNotExists() throws IOException{
    Files.createDirectories(this.getSaveFilePath().getParent());
    if(!Files.exists(this.getSaveFilePath())){
      Files.createFile(this.getSaveFilePath());
    }
  }

  public void saveProfile(Profile profile) throws IOException{
    createFileIfNotExists();

    try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
      mapper.writerWithDefaultPrettyPrinter().writeValue(writer, profile);
    } 
  }

  public ArrayList<Profile> loadAllProfiles() throws IOException{
     createFileIfNotExists();

    if(Files.size(saveFilePath) == 0){
      return new ArrayList<>();
    }

    try (Reader reader  = new FileReader(saveFilePath.toFile(),  StandardCharsets.UTF_8)) {
      Profile[] profilesArray = mapper.readValue(reader, Profile[].class);
      return new ArrayList<>(List.of(profilesArray));
    }
  }

  private void saveAllProfiles(List<Profile> profiles) throws IOException {
    createFileIfNotExists();
    try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
          writer.write("");
    }
    
    if(profiles.isEmpty() || profiles == null){
      return;
    }
    
    for (Profile profile : profiles) {
        saveProfile(profile);
    }

  }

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

  public void changeProfile(Profile profile, int newAge) throws IOException {
    List<Profile> allProfiles = loadAllProfiles();

    for (Profile p : allProfiles) {
      if (p.equalsProfile(profile)) {
        p.setAge(newAge);
      }
    }
    saveAllProfiles(allProfiles);
  }

  //METHOD FOR TESTING:
  public void clearFile() throws IOException{
    createFileIfNotExists();
    try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
      writer.write(""); 
    }
  }

}
