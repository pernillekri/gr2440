package core.PlantTrackerStorage;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import core.Profile;


public class CSVPlantTrackerStorage implements PlantTrackerStorage {

  //data will be saved in the format:
  //ProfileName, PlantName,PlantAge, WateringDays (watering days separert med komma;)
  private final Path path;

  public CSVPlantTrackerStorage(Path path){
    this.path = Objects.requireNonNull(path);
  }
  
  @Override
  public void saveProfile(Profile profile) throws IOException{

    String firstName = profile.getFirstName();
    String lastName = profile.getLastName();
    int age = profile.getAge();

    //Todo: lagre til buffered writer
   
    try(BufferedWriter writer = Files.newBufferedWriter(this.path, StandardOpenOption.CREATE, StandardOpenOption.APPEND)){
      
      String line = String.format("%s %s, %s, %d, %s", firstName, lastName, age);
    }

  }

}
