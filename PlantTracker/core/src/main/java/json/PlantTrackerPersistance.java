package json;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

import core.Profile;
import json.internal.PlantTrackerModule;

public class PlantTrackerPersistance {

  private ObjectMapper mapper;
  private Path saveFilePath = null;

  public PlantTrackerPersistance() {

    this.mapper = createObjectMapper();
  }

  public static SimpleModule createJacksonModule() {
    return new PlantTrackerModule();
  }

  public static ObjectMapper createObjectMapper() {

    return new ObjectMapper().registerModule(createJacksonModule());
  }

  public void setSaveFile(String saveFile) {
    this.saveFilePath = Paths.get(System.getProperty("user.home"), saveFile);
  }

  public Path getSaveFilePath() {
    return this.saveFilePath;
  }

  public void saveProfile(Profile profile) throws IOException{
    // TODO: implementer oppretting av fil dersom den ikke finnes på brukerens pc'

    if (saveFilePath == null) {
      throw new IllegalStateException("Save file path is not set, yet");
    }
    try (Writer writer = new FileWriter(saveFilePath.toFile(), StandardCharsets.UTF_8)) {
      mapper.writerWithDefaultPrettyPrinter().writeValue(writer, profile);
    } 
  }

  public Profile loadProfile() {
    return new Profile(null, 0);

  }

  public void changeProfile(Profile profile, String newName) {

  }

  public void changeProfile(Profile profile, int newAge) {

  }


  
  //evt leser og lagrer all info i filen


}
