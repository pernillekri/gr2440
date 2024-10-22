package json;

import org.springframework.web.client.RestTemplate;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import core.Plant;
import core.Profile;

public class RestPlantTrackerPersistence implements PlantTrackerPersistence{

  private final RestTemplate restTemplate;
  
  @Override
  public void saveProfile(Profile profile) throws IOException {
    
  }

  @Override
  public ArrayList<Profile> loadAllProfiles() throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'loadAllProfiles'");
  }

  @Override
  public void saveAllProfiles(List<Profile> profiles) throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'saveAllProfiles'");
  }

  @Override
  public void changeProfile(Profile profile, String newName) throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'changeProfile'");
  }

  @Override
  public void changeProfile(Profile profile, int newAge) throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'changeProfile'");
  }

  @Override
  public void savePlantToProfile(Plant plant, Profile profile) throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'savePlantToProfile'");
  }

  @Override
  public void changePlantName(Profile profile, Plant plant, String newName) throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'changePlantName'");
  }

  @Override
  public void changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'changePlantAge'");
  }

  @Override
  public void deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'deletePlantFromProfile'");
  }

  @Override
  public void removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'removeDayFromPlant'");
  }

  @Override
  public void addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'addDayToPlant'");
  }
  
}
