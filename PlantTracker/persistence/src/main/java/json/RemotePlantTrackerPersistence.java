package json;

import core.Plant;
import core.Profile;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class RemotePlantTrackerPersistence implements PlantTrackerPersistence{
  
  private final String BASE_URL = "http://localhost:8080/planttracker/api";
  private final RestTemplate restTemplate;

  public RemotePlantTrackerPersistence() {
        this.restTemplate = new RestTemplate();
  }

  @Override
  public boolean saveProfile(Profile profile) throws IOException {
      HttpHeaders headers = new HttpHeaders();
      headers.set("Content-Type", "application/json");

      String requestBody = String.format("{\"name\":\"%s\",\"age\":\"%s\", \"username\":\"%s\", \"password\":\"%s\"}", profile.getFullName(), profile.getAge(), profile.getUsername(), profile.getPassword());
      HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

      ResponseEntity<Profile> response = restTemplate.postForEntity(BASE_URL + "/profile/login", entity, Profile.class);
      return response.getStatusCode().is2xxSuccessful();
  }

  @Override
  public ArrayList<Profile> loadAllProfiles() throws IOException {
        ResponseEntity<Profile[]> response = restTemplate.getForEntity(BASE_URL + "/profile/loadAll", Profile[].class);
        return new ArrayList<>(Arrays.asList(response.getBody()));
  }

  @Override
  public Profile loadProfile(String username, String password) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"username\":\"%s\", \"password\":\"%s\"}", username, password);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Profile> response = restTemplate.postForEntity(BASE_URL + "/profile/login", entity, Profile.class);
        return response.getBody();
  }

  @Override
  public Profile loadProfile(String token) throws IOException {
        ResponseEntity<Profile> response = restTemplate.getForEntity(BASE_URL + "/profile/" + token, Profile.class);
        return response.getBody();
  }

  @Override
  public boolean changeProfile(Profile profile, String newName) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"userToken\":\"%s\", \"newName\":\"%s\"}", profile.getToken(), newName);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(BASE_URL + "/profile/change/name", entity, Boolean.class);
        return response.getBody();
  }

  @Override
  public boolean changeProfile(Profile profile, int newAge) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"userToken\":\"%s\", \"newAge\":%d}", profile.getToken(), newAge);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(BASE_URL + "/profile/change/age", entity, Boolean.class);
        return response.getBody();
  }

  @Override
  public boolean savePlantToProfile(Plant plant, Profile profile) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"plantToken\":%s,\"userToken\":\"%s\"}", plant.getToken(), profile.getToken());
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(BASE_URL + "/plant/add", entity, Boolean.class);
        return response.getBody();
  }

  @Override
  public boolean changePlantName(Profile profile, Plant plant, String newName) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"newName\":\"%s\"}", profile.getToken(), plant.getToken(), newName);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(BASE_URL + "/plant/change/name", entity, Boolean.class);
        return response.getBody();
  }

  @Override
  public boolean changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"newAge\":%d}", profile.getToken(), plant.getToken(), newAge);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(BASE_URL + "/plant/change/age", entity, Boolean.class);
        return response.getBody();
  }

  @Override
  public boolean deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s}", profile.getToken(), plant.getToken());
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(BASE_URL + "/plant/delete", entity, Boolean.class);
        return response.getBody();
  }

  @Override
  public boolean removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"day\":\"%s\"}", profile.getToken(), plant.getToken(), day);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(BASE_URL + "/plant/remove/day", entity, Boolean.class);
        return response.getBody();
  }

  @Override
  public boolean addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"day\":\"%s\"}", profile.getToken(), plant.getToken(), day);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(BASE_URL + "/plant/add/day", entity, Boolean.class);
        return response.getBody();
  }

@Override
public Plant loadPlant(String plantToken) throws IOException {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'loadPlant'");
}


}
