package json;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import core.Plant;
import core.PlantTracker;
import core.Profile;

/**
 * RemotePlantTrackerPersistence class provides an implementation of the
 * PlantTrackerPersistence interface for handling profile and plant data
 * persistence through remote HTTP requests to a RESTful API.
 */
public class RemotePlantTrackerPersistence implements PlantTrackerPersistence {

  private final String baseUrl = "http://localhost:8080/api";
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
          public boolean saveProfile(Profile profile) throws IOException {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> profileData = new HashMap<>();
            profileData.put("name", profile.getFullName());
            profileData.put("age", profile.getAge());
            profileData.put("username", profile.getUsername());
            profileData.put("password", profile.getPassword());
            profileData.put("token", profile.getToken());

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(profileData, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(baseUrl + "/profile/create",
                                                            entity, String.class);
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
  public ArrayList<Profile> loadAllProfiles() throws IOException {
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
  public Profile loadProfile(String username, String password) throws IOException {
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, String> credentials = new HashMap<>();
      credentials.put("username", username);
      credentials.put("password", password);
      
      HttpEntity<Map<String, String>> entity = new HttpEntity<>(credentials, headers);
      ResponseEntity<Profile> response = restTemplate.exchange(baseUrl + "/profile/getProfile", HttpMethod.GET,
                                                            entity, Profile.class);
      return response.getBody();
  }

  /**
   * Checks if a profile exists for the given username by sending a request to the
   * remote server. The method constructs an HTTP GET request to check the existence
   * of the profile and expects the server to return a Boolean value in the response.
   *
   * @param username the username to check for profile existence; must not be null
   * @return {@code true} if the profile exists, {@code false} otherwise
   * @throws IllegalArgumentException if the username is null
   * @throws IOException if there is an error while making the HTTP request
   */
  @SuppressWarnings({ "null" })
@Override
  public boolean profileExists(String username) throws IOException {
         ResponseEntity<Boolean> response = restTemplate.exchange(baseUrl + "/profileExist/" + username,
                                                HttpMethod.GET, null, Boolean.class);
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
  public Profile loadProfile(String token) throws IOException {
    // System.out.println("hola Emma er best");
    System.out.println("remote: Dette er tokenet vaart: " + token);
        ResponseEntity<Profile> profile = restTemplate.getForEntity(baseUrl + "/profile/" + token, Profile.class);
        System.out.println("Tesssssssssst");
        System.out.println(profile);
        return profile.getBody();
  }
// @SuppressWarnings("exports")
// @Override
// public Profile loadProfile(String token) throws IOException {
//     System.out.println("remote: Dette er tokenet vårt: " + token);

//     // Oppdater URL-en til å inkludere token som forespørselsparameter
//     String url = baseUrl + "/profile?token=" + token;
//     ResponseEntity<Profile> response = restTemplate.getForEntity(url, Profile.class);

//     System.out.println("Respons mottatt: " + response.getBody());
//     return response.getBody();
// }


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
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("profileToken", profile.getToken());
      requestData.put("newName", newName);

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
      ResponseEntity<Boolean> response = restTemplate.postForEntity(baseUrl + "/profile/change/name",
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
  @Override
  public boolean changeProfileAge(Profile profile, int newAge) throws IOException {
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("profileToken", profile.getToken());
      requestData.put("newAge", newAge);

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
      ResponseEntity<Boolean> response = restTemplate.postForEntity(baseUrl + "/profile/change/age",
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
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("profileToken", profile.getToken());
      requestData.put("newUsername", newUsername);

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
      ResponseEntity<Boolean> response = restTemplate.postForEntity(baseUrl + "/profile/change/username",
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
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("profileToken", profile.getToken());
      requestData.put("newPassword", newPassword);

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
      ResponseEntity<Boolean> response = restTemplate.postForEntity(baseUrl + "/profile/change/password",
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
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("plantToken", plant.getToken());
      requestData.put("userToken", profileToken);

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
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
  @Override
  public boolean changePlantName(Profile profile, Plant plant, String newName) throws IOException {
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("profileToken", profile.getToken());
      requestData.put("plantToken", plant.getToken());
      requestData.put("newName", newName);

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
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
  @Override
  public boolean changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("profileToken", profile.getToken());
      requestData.put("plantToken", plant.getToken());
      requestData.put("newAge", newAge);

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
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
  @Override
  public boolean deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("profileToken", profile.getToken());
      requestData.put("plantToken", plant.getToken());

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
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
  @Override
  public boolean removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("profileToken", profile.getToken());
      requestData.put("plantToken", plant.getToken());
      requestData.put("day", day);

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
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
  @Override
  public boolean addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      Map<String, Object> requestData = new HashMap<>();
      requestData.put("profileToken", profile.getToken());
      requestData.put("plantToken", plant.getToken());
      requestData.put("day", day);

      HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);
      ResponseEntity<Boolean> response = restTemplate.postForEntity(baseUrl + "/plant/add/day", entity, Boolean.class);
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
