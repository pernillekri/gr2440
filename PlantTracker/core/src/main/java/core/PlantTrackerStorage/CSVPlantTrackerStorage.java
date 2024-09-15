package core.PlantTrackerStorage;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import core.Profile;
import main.java.core.Plant;

public class CSVPlantTrackerStorage implements PlantTrackerStorage {

  //data will be saved in the format:
  //ProfileName, PlantName,PlantAge, WateringDays (watering days separert med komma;)
  private final Path path;

  public CSVPlantTrackerStorage(Path path){
    this.path = Objects.requireNonNull(path);
  }
  
  @Override
  public void saveProfile(Profile profile){

    String firstName = profile.getFirstName();
    String lastName = profile.getLastName();
    int age = profile.getAge();

    List<Plant> plants = new ArrayList<>(profile.getPlants());

    //Todo: lagre til buffered writer
   
    try(BufferedWriter writer = Files.newBufferedWriter(this.path, StandardOpenOption.CREATE, StandardOpenOption.APPEND)){
      
      for(Plant plant :plants){

        String plantName = plant.getName();
        int plantAge = plant.getAge();
        String wateringDays = String.join(";", plant.getWateringDays());

        String line = String.format("%s %s, %s, %d, %s", firstName, lastName, plantName, plantAge, wateringDays);
        
        writer.write(line);
        writer.newLine();
      }

    }

  }

  //TODO: lage load method:
  

}
