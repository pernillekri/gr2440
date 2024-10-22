package json;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import core.Plant;
import core.Profile;

public interface PlantTrackerPersistence {
  
  public void saveProfile(Profile profile) throws IOException;

  public ArrayList<Profile> loadAllProfiles() throws IOException;
  
  public void saveAllProfiles(List<Profile> profiles) throws IOException;

  public void changeProfile(Profile profile, String newName) throws IOException;

  public void changeProfile(Profile profile, int newAge) throws IOException;

  public void savePlantToProfile(Plant plant, Profile profile) throws IOException;

  public void changePlantName(Profile profile, Plant plant, String newName) throws IOException;

  public void changePlantAge(Profile profile, Plant plant, int newAge) throws IOException;

  public void deletePlantFromProfile(Profile profile, Plant plant) throws IOException;

  public void removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException;

  public void addDayToPlant(Profile profile, Plant plant, String day) throws IOException;
}
