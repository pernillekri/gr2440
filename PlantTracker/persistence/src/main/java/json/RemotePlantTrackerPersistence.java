package json;

import core.Plant;
import core.PlantTracker;
import core.Profile;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * RemotePlantTrackerPersistence class provides an implementation of the
 * PlantTrackerPersistence interface for handling profile and plant data
 * persistence through remote HTTP requests to a RESTful API.
 */
public class RemotePlantTrackerPersistence implements PlantTrackerPersistence {

  private final String baseUrl = "http://10.22.23.86:8080/api";
  private final RestTemplate restTemplate;

 /**
  * Constructs a RemotePlantTrackerPersistence instance and initializes the
  * RestTemplate used for making HTTP requests.
  */
  public RemotePlantTrackerPersistence() {
        this.restTemplate = new RestTemplate();
  }

    /**
     * Saves a Profile to the server.
     *
     * @param profile the {@link Profile} object to save.
     * @return true if the profile was saved successfully, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean saveProfile(@SuppressWarnings("exports") Profile profile) throws IOException {
  public boolean saveProfile(@SuppressWarnings("exports") Profile profile) throws IOException {
      HttpHeaders headers = new HttpHeaders();
      headers.set("Content-Type", "application/json");

      String requestBody = String.format("{\"name\":\"%s\",\"age\":\"%s\", \"username\":\"%s\", \"password\":\"%s\"}",
                           profile.getFullName(), profile.getAge(), profile.getUsername(), profile.getPassword());
      String requestBody = String.format("{\"name\":\"%s\",\"age\":\"%s\", \"username\":\"%s\", \"password\":\"%s\"}",
                           profile.getFullName(), profile.getAge(), profile.getUsername(), profile.getPassword());
      HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

      ResponseEntity<Profile> response = restTemplate.postForEntity(baseUrl + "/profile/login", entity, Profile.class);
      ResponseEntity<Profile> response = restTemplate.postForEntity(baseUrl + "/profile/login", entity, Profile.class);
      return response.getStatusCode().is2xxSuccessful();
  }

   /**
     * Loads all {@link core.Profile} objects from the server.
     *
     * @return an ArrayList of Profile objects.
     * @throws IOException if there is an error during the HTTP request.
     */
  @SuppressWarnings("exports")
@Override
   /**
     * Loads all {@link core.Profile} objects from the server.
     *
     * @return an ArrayList of Profile objects.
     * @throws IOException if there is an error during the HTTP request.
     */
  @SuppressWarnings("exports")
@Override
  public ArrayList<Profile> loadAllProfiles() throws IOException {
        ResponseEntity<Profile[]> response = restTemplate.getForEntity(baseUrl + "/profile/loadAll", Profile[].class);
        ResponseEntity<Profile[]> response = restTemplate.getForEntity(baseUrl + "/profile/loadAll", Profile[].class);
        return new ArrayList<>(Arrays.asList(response.getBody()));
  }

   /**
     * Loads a {@link core.Profile} by username and password.
     *
     * @param username the username of the Profile to load.
     * @param password the password of the Profile to load.
     * @return the loaded Profile, or null if not found.
     * @throws IOException if there is an error during the HTTP request.
     */
  @SuppressWarnings("exports")
@Override
   /**
     * Loads a {@link core.Profile} by username and password.
     *
     * @param username the username of the Profile to load.
     * @param password the password of the Profile to load.
     * @return the loaded Profile, or null if not found.
     * @throws IOException if there is an error during the HTTP request.
     */
  @SuppressWarnings("exports")
@Override
  public Profile loadProfile(String username, String password) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"username\":\"%s\", \"password\":\"%s\"}", username, password);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Profile> response = restTemplate.exchange(baseUrl + "/profile/login", HttpMethod.GET,
                                                            entity, Profile.class);
        return response.getBody();
  }

  /**
     * Loads a {@link core.Profile} by token.
     *
     * @param token the token associated with the Profile.
     * @return the loaded Profile, or null if not found.
     * @throws IOException if there is an error during the HTTP request.
     */
  @SuppressWarnings("exports")
@Override
  /**
     * Loads a {@link core.Profile} by token.
     *
     * @param token the token associated with the Profile.
     * @return the loaded Profile, or null if not found.
     * @throws IOException if there is an error during the HTTP request.
     */
  @SuppressWarnings("exports")
@Override
  public Profile loadProfile(String token) throws IOException {
        ResponseEntity<Profile> response = restTemplate.getForEntity(baseUrl + "/profile/" + token, Profile.class);
        ResponseEntity<Profile> response = restTemplate.getForEntity(baseUrl + "/profile/" + token, Profile.class);
        return response.getBody();
  }

   /**
     * Updates a {@link core.Profile}'s name on the server.
     *
     * @param profile the Profile to update.
     * @param newName the new name to set for the Profile.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
   /**
     * Updates a {@link core.Profile}'s name on the server.
     *
     * @param profile the Profile to update.
     * @param newName the new name to set for the Profile.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean changeProfileName(Profile profile, String newName) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"userToken\":\"%s\", \"newName\":\"%s\"}", profile.getToken(), newName);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.exchange(baseUrl + "/profile/change/name", HttpMethod.POST,
                        entity, Boolean.class);
        return response.getBody();
  }

    /**
     * Updates a {@link core.Profile}'s age on the server.
     *
     * @param profile the Profile to update.
     * @param newAge the new age to set for the Profile.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
    /**
     * Updates a {@link core.Profile}'s age on the server.
     *
     * @param profile the Profile to update.
     * @param newAge the new age to set for the Profile.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean changeProfileAge(Profile profile, int newAge) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"userToken\":\"%s\", \"newAge\":%d}", profile.getToken(), newAge);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.exchange(baseUrl + "/profile/change/age", HttpMethod.POST,
                              entity, Boolean.class);
        return response.getBody();
  
  }

    /**
     * Updates a {@link core.Profile}'s username on the server.
     *
     * @param profile the Profile to update.
     * @param newUsername the new username to set for the Profile.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean changeProfileUsername(Profile profile, String newUsername) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"userToken\":\"%s\", \"newUsername\":%d}", profile.getToken(), newUsername);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.exchange(baseUrl + "/profile/change/username", HttpMethod.POST,
                              entity, Boolean.class);
        return response.getBody();
  }

    /**
     * Updates a {@link core.Profile}'s password on the server.
     *
     * @param profile the Profile to update.
     * @param newPassword the new password to set for the Profile.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean changeProfilePassword(Profile profile, String newPassword) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"userToken\":\"%s\", \"newPassword\":%d}", profile.getToken(), newPassword);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.exchange(baseUrl + "/profile/change/password", HttpMethod.POST,
                              entity, Boolean.class);
        return response.getBody();
  }

    /**
     * Adds a {@link Plant} to a {@link Profile} on the server.
     *
     * @param plant the Plant to add.
     * @param profileToken the token of the Profile to associate the Plant with.
     * @return true if the plant was added successfully, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean savePlantToProfile(Plant plant, String profileToken) throws IOException {
  public boolean savePlantToProfile(Plant plant, String profileToken) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"plantToken\":%s,\"userToken\":\"%s\"}", plant.getToken(),
                                                       profileToken);
        String requestBody = String.format("{\"plantToken\":%s,\"userToken\":\"%s\"}", plant.getToken(),
                                                       profileToken);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(baseUrl + "/plant/add", entity, Boolean.class);
        ResponseEntity<Boolean> response = restTemplate.postForEntity(baseUrl + "/plant/add", entity, Boolean.class);
        return response.getBody();
  }

   /**
     * Changes the name of a {@link core.Plant} associated with a {@link Profile} on the server.
     *
     * @param profile the Profile to which the plant belongs.
     * @param plant the Plant to update.
     * @param newName the new name for the Plant.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
   /**
     * Changes the name of a {@link core.Plant} associated with a {@link Profile} on the server.
     *
     * @param profile the Profile to which the plant belongs.
     * @param plant the Plant to update.
     * @param newName the new name for the Plant.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean changePlantName(Profile profile, Plant plant, String newName) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"newName\":\"%s\"}",
                                    profile.getToken(), plant.getToken(), newName);
        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"newName\":\"%s\"}",
                                    profile.getToken(), plant.getToken(), newName);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.exchange(baseUrl + "/plant/change/name", HttpMethod.PUT,
                                    entity, Boolean.class);
        return response.getBody();
  }

   /**
     * Changes the age of a {@link core.Plant} associated with a {@link Profile} on the server.
     *
     * @param profile the Profile to which the plant belongs.
     * @param plant the Plant to update.
     * @param newAge the new age for the Plant.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
   /**
     * Changes the age of a {@link core.Plant} associated with a {@link Profile} on the server.
     *
     * @param profile the Profile to which the plant belongs.
     * @param plant the Plant to update.
     * @param newAge the new age for the Plant.
     * @return true if the update was successful, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"newAge\":%d}",
                        profile.getToken(), plant.getToken(), newAge);
        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"newAge\":%d}",
                        profile.getToken(), plant.getToken(), newAge);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.exchange(baseUrl + "/plant/change/age", HttpMethod.PUT,
                        entity, Boolean.class);
        return response.getBody();
  }


   /**
     * Deletes a {@link core.Plant} from a {@link core.Profile} on the server.
     *
     * @param profile the Profile to which the plant belongs.
     * @param plant the Plant to delete.
     * @return true if the plant was deleted successfully, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */

   /**
     * Deletes a {@link core.Plant} from a {@link core.Profile} on the server.
     *
     * @param profile the Profile to which the plant belongs.
     * @param plant the Plant to delete.
     * @return true if the plant was deleted successfully, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s}", profile.getToken(),
                              plant.getToken());
        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s}", profile.getToken(),
                              plant.getToken());
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.exchange(baseUrl + "/plant/delete", HttpMethod.DELETE,
                              entity, Boolean.class);
        return response.getBody();
  }

    /**
     * Removes a specified watering day from a {@link core.Plant}'s schedule.
     *
     * @param profile the {@link core.Profile} to which the plant belongs.
     * @param plant the Plant to update.
     * @param day the day to remove from the watering schedule.
     * @return true if the day was removed successfully, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
    /**
     * Removes a specified watering day from a {@link core.Plant}'s schedule.
     *
     * @param profile the {@link core.Profile} to which the plant belongs.
     * @param plant the Plant to update.
     * @param day the day to remove from the watering schedule.
     * @return true if the day was removed successfully, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"day\":\"%s\"}",
                                                profile.getToken(), plant.getToken(), day);
        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"day\":\"%s\"}",
                                                profile.getToken(), plant.getToken(), day);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.exchange(baseUrl + "/plant/remove/day", HttpMethod.DELETE,
                                                      entity, Boolean.class);
        return response.getBody();
  }

/**
     * Adds a specified watering day to a {@link core.Plant}'s schedule.
     *
     * @param profile the {@link core.Profile} to which the plant belongs.
     * @param plant the Plant to update.
     * @param day the day to add to the watering schedule.
     * @return true if the day was added successfully, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
/**
     * Adds a specified watering day to a {@link core.Plant}'s schedule.
     *
     * @param profile the {@link core.Profile} to which the plant belongs.
     * @param plant the Plant to update.
     * @param day the day to add to the watering schedule.
     * @return true if the day was added successfully, false otherwise.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public boolean addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"day\":\"%s\"}",
                                                      profile.getToken(), plant.getToken(), day);
        String requestBody = String.format("{\"profileToken\":%s, \"plantToken\":%s, \"day\":\"%s\"}",
                                                      profile.getToken(), plant.getToken(), day);
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Boolean> response = restTemplate.postForEntity(baseUrl + "/plant/add/day",
                                                            entity, Boolean.class);
        ResponseEntity<Boolean> response = restTemplate.postForEntity(baseUrl + "/plant/add/day",
                                                            entity, Boolean.class);
        return response.getBody();
  }

   /**
     * Loads a {@link core.Plant} from the server using a profile token and plant token.
     *
     * @param profileToken the unique token of the Profile.
     * @param plantToken the unique token of the Plant.
     * @return the loaded Plant, or null if not found.
     * @throws IOException if there is an error during the HTTP request.
     */
  @Override
  public Plant loadPlant(String profileToken, String plantToken) throws IOException {
       HttpHeaders headers = new HttpHeaders();
       headers.set("Content-Type", "application/json");

       String requestBody = String.format("{\"profileToken\":%s, {\"plantToken\":%s}", profileToken,
       plantToken);

       HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

       ResponseEntity<Plant> response = restTemplate.exchange(baseUrl + "/plant/load/{token}", HttpMethod.GET,
                                                            entity, Plant.class);
      return response.getBody();
  }


  @Override
  public PlantTracker loadTracker() throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        ResponseEntity<PlantTracker> response = restTemplate.getForEntity(baseUrl + "/loadTracker", PlantTracker.class);
        
        return response.getBody();
 }


}
