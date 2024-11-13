package json;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import core.Plant;
import core.Profile;

public class RemotePlantTrackerPersistence implements PlantTrackerPersistence {

    private static final String baseUrl = "http://localhost:8080/api";
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public RemotePlantTrackerPersistence() {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    private HttpRequest buildRequest(String url, String method, String jsonBody) {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json");

        switch (method) {
            case "POST":
                builder.POST(HttpRequest.BodyPublishers.ofString(jsonBody));
                break;
            case "PUT":
                builder.PUT(HttpRequest.BodyPublishers.ofString(jsonBody));
                break;
            case "DELETE":
                builder.DELETE();
                break;
            default:
                builder.GET();
                break;
        }
        return builder.build();
    }

    private <T> T handleResponse(HttpResponse<String> response, Class<T> clazz) throws IOException {
        if (response.statusCode() == 200 || response.statusCode() == 201) {
            return objectMapper.readValue(response.body(), clazz);
        }
        throw new IOException("Request failed with status: " + response.statusCode());
    }

    private <T> T handleResponse(HttpResponse<String> response, TypeReference<T> typeRef) throws IOException {
        if (response.statusCode() == 200 || response.statusCode() == 201) {
            return objectMapper.readValue(response.body(), typeRef);
        }
        throw new IOException("Request failed with status: " + response.statusCode());
    }

    @Override
    public boolean saveProfile(Profile profile) throws IOException {
        Map<String, Object> profileData = new HashMap<>();
        profileData.put("name", profile.getFullName());
        profileData.put("age", profile.getAge());
        profileData.put("username", profile.getUsername());
        profileData.put("password", profile.getPassword());
        profileData.put("token", profile.getToken());

        String json = objectMapper.writeValueAsString(profileData);

        HttpRequest request = buildRequest(baseUrl + "/profile/create", "POST", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return response.statusCode() == 201;
    }

    @Override
    public ArrayList<Profile> loadAllProfiles() throws IOException {
        HttpRequest request = buildRequest(baseUrl + "/profile/loadAll", "GET", null);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, new TypeReference<ArrayList<Profile>>() {});
    }

    @Override
    public Profile loadProfile(String username, String password) throws IOException {
      String url = String.format("%s/profile/getProfile?username=%s&password=%s", baseUrl, username, password);
      HttpRequest request = buildRequest(url, "GET", null);
      HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
      return handleResponse(response, Profile.class);
    }

    @Override
    public boolean profileExists(String username) throws IOException {
      HttpRequest request = buildRequest(baseUrl + "/profileExist/" + username, "GET", null);
      HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
      return handleResponse(response, Boolean.class);
    }

    @Override
public Profile loadProfile(String token) throws IOException {
    System.out.println("\n\n\n\n\n\n\n");
    System.out.println("============================================================================================");
    System.out.println("\n\n\n\n\n Starter test av loadProfile");

    // Bygger forespørselen
    HttpRequest request = buildRequest(baseUrl + "/profile/" + token, "GET", null);
    
    // Sender forespørselen og mottar svaret som en String
    HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();

    // Logger hele responsen for feilsøking
    System.out.println("HTTP Status Code: " + response.statusCode());
    System.out.println("HTTP Response Body: " + response.body());

    // Sjekker statuskoden og håndterer JSON-deserialisering hvis responsen er OK
    if (response.statusCode() == 200) {
        System.out.println("Http statuscode var 200 OK. Henter ut profil.");
        Profile profile = objectMapper.readValue(response.body(), Profile.class);
        System.out.println("Hentet profil: " + profile);
        return profile;
    } else {
        System.out.println("Feil ved henting av profil, statuskode: " + response.statusCode());
        throw new IOException("Feilet å laste profil. Statuskode: " + response.statusCode());
    }
}


// Metode for å deserialisere responsen
    private <T> T handleResponses(HttpResponse<String> response, Class<T> valueType) throws IOException {
        if (response.statusCode() == 200) {
            return objectMapper.readValue(response.body(), valueType);
        } else {
            throw new IOException("Failed to load profile. Status code: " + response.statusCode());
        }
    }


    @Override
    public boolean changeProfileName(Profile profile, String newName) throws IOException {
        Map<String, Object> data = Map.of("profileToken", profile.getToken(), "newName", newName);
        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/profile/change/name", "POST", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public boolean changeProfileAge(Profile profile, int newAge) throws IOException {
        Map<String, Object> data = Map.of("profileToken", profile.getToken(), "newAge", newAge);
        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/profile/change/age", "POST", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public boolean changeProfileUsername(Profile profile, String newUsername) throws IOException {
        Map<String, Object> data = Map.of("profileToken", profile.getToken(), "newUsername", newUsername);
        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/profile/change/username", "POST", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public boolean changeProfilePassword(Profile profile, String newPassword) throws IOException {
        Map<String, Object> data = Map.of("profileToken", profile.getToken(), "newPassword", newPassword);
        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/profile/change/password", "POST", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public boolean savePlantToProfile(Plant plant, String profileToken) throws IOException {
        Map<String, Object> data = new HashMap<>();
        data.put("plantName", plant.getName());
        data.put("plantType", plant.getType());
        data.put("plantAge", plant.getAge());
        data.put("plantToken", plant.getToken());
        data.put("userToken", profileToken);
        data.put("plantWateringDays", plant.getWateringDays());

        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/plant/add", "POST", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public boolean changePlantName(Profile profile, Plant plant, String newName) throws IOException {
        Map<String, Object> data = Map.of("profileToken", profile.getToken(), "plantToken", plant.getToken(), "newName", newName);
        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/plant/change/name", "PUT", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public boolean changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
        Map<String, Object> data = Map.of("profileToken", profile.getToken(), "plantToken", plant.getToken(), "newAge", newAge);
        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/plant/change/age", "PUT", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public boolean deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
        Map<String, Object> data = Map.of("profileToken", profile.getToken(), "plantToken", plant.getToken());
        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/plant/delete", "DELETE", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public boolean removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
        Map<String, Object> data = Map.of("profileToken", profile.getToken(), "plantToken", plant.getToken(), "day", day);
        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/plant/remove/day", "DELETE", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public boolean addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
        Map<String, Object> data = Map.of("profileToken", profile.getToken(), "plantToken", plant.getToken(), "day", day);
        String json = objectMapper.writeValueAsString(data);
        HttpRequest request = buildRequest(baseUrl + "/plant/add/day", "POST", json);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Boolean.class);
    }

    @Override
    public Plant loadPlant(String profileToken, String plantToken) throws IOException {
        String url = baseUrl + "/plant/load/" + plantToken + "/" + profileToken;
        HttpRequest request = buildRequest(url, "GET", null);
        HttpResponse<String> response = httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).join();
        return handleResponse(response, Plant.class);
    }
}
