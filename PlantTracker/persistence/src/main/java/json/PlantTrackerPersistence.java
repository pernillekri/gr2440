package json;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import core.Plant;
import core.Profile;

public interface PlantTrackerPersistence {
  //TODO: JAVADOCS for this class
  
  public boolean saveProfile(Profile profile) throws IOException;

  public ArrayList<Profile> loadAllProfiles() throws IOException;

  public Profile loadProfile(String username, String password) throws IOException;

  public Profile loadProfile(String token) throws IOException;

  public boolean changeProfile(Profile profile, String newName) throws IOException;

  public boolean changeProfile(Profile profile, int newAge) throws IOException;

  public boolean savePlantToProfile(Plant plant, Profile profile) throws IOException;

  public boolean changePlantName(Profile profile, Plant plant, String newName) throws IOException;

  public boolean changePlantAge(Profile profile, Plant plant, int newAge) throws IOException;

  public boolean deletePlantFromProfile(Profile profile, Plant plant) throws IOException;

  public boolean removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException;

  public boolean addDayToPlant(Profile profile, Plant plant, String day) throws IOException;

  public Plant loadPlant(Profile profile,String token) throws IOException;
}
