package json;

import core.Plant;
import core.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RestPlantTrackerPersistence implements PlantTrackerPersistence{
  
  private final String BASE_URL = "http://localhost:8080/planttracker/api";
  private final RestTemplate restTemplate;

  public RestPlantTrackerPersistence() {
        this.restTemplate = new RestTemplate();
  }

  @Override
  public boolean saveProfile(Profile profile) throws IOException {
      ResponseEntity<String> response = restTemplate.postForEntity(BASE_URL + "/profile/create", profile, String.class);
      return response.getBody();
  }

  @Override
  public ArrayList<Profile> loadAllProfiles() throws IOException {
      ResponseEntity<Profile[]> response = restTemplate.getForEntity(BASE_URL + "/profiles", Profile[].class);
      return List.of(response.getBody());
  }

  @Override
  public Profile loadProfile(String username, String password) throws IOException {
      ResponceEntity<Profile> response = restTemplate.postForEntity(BASE_URL + "/profile/login?username=" + username
              + "&password=" + password, Profile.class);
      return response.getBody();
  }

  @Override
  public Profile loadProfile(String token) throws IOException {
      ResponseEntity<Profile> response = restTemplate.postForEntity(BASE_URL + "/profile/{token}", Profile.class);
      return response.getBody();
  }

  @Override
  public boolean changeProfile(Profile profile, String newName) throws IOException {
      ResponseEntity<Profile> response = restTemplate.postForEntity(BASE_URL + "/profile/change/name?profile=" + profile
          + "newName=" + newName, Profile.class);
      return response.getBody();
  }

  @Override
  public boolean changeProfile(Profile profile, int newAge) throws IOException {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'changeProfile'");
  }

  @Override
  public boolean savePlantToProfile(Plant plant, Profile profile) throws IOException {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'savePlantToProfile'");
  }

  @Override
  public boolean changePlantName(Profile profile, Plant plant, String newName) throws IOException {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'changePlantName'");
  }

  @Override
  public boolean changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'changePlantAge'");
  }

  @Override
  public boolean deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'deletePlantFromProfile'");
  }

  @Override
  public boolean removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'removeDayFromPlant'");
  }

  @Override
  public boolean addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'addDayToPlant'");
  }

}
