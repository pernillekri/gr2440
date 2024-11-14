package json;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import core.Plant;
import core.Profile;

public class RemotePlantTrackerAccess implements PlantTrackerAccess {

    private static final String baseUrl = "http://localhost:8080/api";
    private HttpClient client;
    private ObjectMapper objectMapper;

    public RemotePlantTrackerAccess() {
        this.client = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    //Fungerer
    @Override
    public boolean saveProfile(Profile profile) throws IOException {
        if (profile == null) throw new IllegalArgumentException("Profile cannot be null");

        Map<String, Object> profileData = new HashMap<>();
        profileData.put("name", profile.getFullName());
        profileData.put("age", profile.getAge());
        profileData.put("username", profile.getUsername());
        profileData.put("password", profile.getPassword());
        profileData.put("token", profile.getToken());

        String requestBody = objectMapper.writeValueAsString(profileData);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/profile/create"))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(requestBody))
                .build();
        return sendRequestAndCheckSuccess(request);
    }

    //fungerer
    @Override
    public ArrayList<Profile> loadAllProfiles() throws IOException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/profile/loadAll"))
                .GET()
                .build();

        HttpResponse<String> response = sendRequest(request);
        Profile[] profiles = objectMapper.readValue(response.body(), Profile[].class);
        return profiles != null ? new ArrayList<>(Arrays.asList(profiles)) : new ArrayList<>();
    }

    @Override
    public Profile loadProfile(String username, String password) throws IOException {
        if (username == null || password == null) throw new IllegalArgumentException("Input data cannot be null");
    
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    
        // Opprett JSON request body
        Map<String, String> requestBodyMap = Map.of("username", username, "password", password);
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
    
        // Konfigurer og send HTTP POST-forespørsel
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/profile/loadProfile"))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(requestBody))
                .build();
    
        HttpResponse<String> response = sendRequest(request);
    
        // Logg JSON-responsen for debugging
        System.out.println("Raw JSON Response: " + response.body());
    
        // Pars JSON-svar til JsonNode for manuell konstruksjon av Profile
        JsonNode rootNode = objectMapper.readTree(response.body());
        if (rootNode == null || !rootNode.isObject()) {
            throw new IOException("Uventet format på responsen: " + response.body());
        }
    
        // Hent verdier fra JSON-svaret og bygg Profile manuelt
        String firstName = rootNode.path("first_name").asText(null);
        String lastName = rootNode.path("last_name").asText(null);
        String usernameField = rootNode.path("username").asText(null);
        String passwordField = rootNode.path("password").asText(null);
        int age = rootNode.path("age").asInt(0);
    
        if (firstName == null || lastName == null || usernameField == null || passwordField == null) {
            throw new IOException("Manglende nødvendige felter i responsen.");
        }
    
        Profile profile = new Profile(firstName + " " + lastName, age, usernameField, passwordField);
    
        // Håndter planter hvis de finnes
        JsonNode plantsNode = rootNode.path("plants");
        if (plantsNode.isArray()) {
            for (JsonNode plantNode : plantsNode) {
                try {
                    Plant plant = objectMapper.treeToValue(plantNode, Plant.class);
                    profile.addPlant(plant);
                } catch (Exception e) {
                    System.out.println("Kunne ikke deserialisere plante: " + e.getMessage());
                }
            }
        }
    
        System.out.println("Deserialized Profile: " + profile);
        return profile;
    }



    //fungerer
    @Override
    public boolean profileExists(String username) throws IOException {
        if (username == null) throw new IllegalArgumentException("Username cannot be null");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/profileExist/" + username))
                .GET()
                .build();

        HttpResponse<String> response = sendRequest(request);
        return Boolean.parseBoolean(response.body());
    }

    // I loadProfile-metoden i RemotePlantTrackerAccess
    @Override
    public Profile loadProfile(String token) throws IOException {
        if (token == null) throw new IllegalArgumentException("Token cannot be null");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/profile/" + token))
                .GET()
                .build();

        HttpResponse<String> response = sendRequest(request);

        // Log JSON responsen for debugging
        System.out.println("Raw JSON Response: " + response.body());

        // Bruker ObjectMapper for å lese JSON-innholdet til et Profile-objekt
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        Profile profile = objectMapper.readValue(response.body(), Profile.class);
        System.out.println("Deserialized Profile: " + profile);

        return profile;
    }


    //fungerer
    @Override
    public boolean changeProfileName(Profile profile, String newName) throws IOException {
        if (profile == null || newName == null) {
            throw new IllegalArgumentException("Input data cannot be null");
        }
        Map<String, Object> requestBodyMap = Map.of("profileToken", profile.getToken(), "newName", newName);
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/profile/change/name"))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    //fungerer
    @Override
    public boolean changeProfileAge(Profile profile, int newAge) throws IOException {
        if (profile == null || newAge <= 0) throw new IllegalArgumentException("Invalid age");

        Map<String, Object> requestBodyMap = Map.of("profileToken", profile.getToken(), "newAge", newAge);
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/profile/change/age"))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    //fungerer
    @Override
    public boolean changeProfileUsername(Profile profile, String newUsername) throws IOException {
        if (profile == null || newUsername == null) throw new IllegalArgumentException("Input data cannot be null");

        Map<String, Object> requestBodyMap = Map.of("profileToken", profile.getToken(), "newUsername", newUsername);
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/profile/change/username"))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    //fungerer
    @Override
    public boolean changeProfilePassword(Profile profile, String newPassword) throws IOException {
        if (profile == null || newPassword == null) throw new IllegalArgumentException("Input data cannot be null");

        Map<String, Object> requestBodyMap = Map.of("profileToken", profile.getToken(), "newPassword", newPassword);
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/profile/change/password"))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    //fungerer
    @Override
    public boolean savePlantToProfile(Plant plant, String profileToken) throws IOException {
        if (plant == null || profileToken == null) throw new IllegalArgumentException("Input data cannot be null");

        Map<String, Object> requestBodyMap = new HashMap<>();
        requestBodyMap.put("plantName", plant.getName());
        requestBodyMap.put("plantType", plant.getType());
        requestBodyMap.put("plantAge", plant.getAge());
        requestBodyMap.put("plantToken", plant.getToken());
        requestBodyMap.put("userToken", profileToken);
        requestBodyMap.put("plantWateringDays", plant.getWateringDays());

        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/plant/add"))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    @Override
    public boolean changePlantName(Profile profile, Plant plant, String newName) throws IOException {
        if (profile == null || plant == null || newName == null) throw new IllegalArgumentException("Input data cannot be null");

        Map<String, Object> requestBodyMap = Map.of(
                "profileToken", profile.getToken(),
                "plantToken", plant.getToken(),
                "newName", newName
        );
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/plant/change/name"))
                .header("Content-Type", "application/json")
                .PUT(BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    @Override
    public boolean changePlantAge(Profile profile, Plant plant, int newAge) throws IOException {
        if (profile == null || plant == null || newAge <= 0) throw new IllegalArgumentException("Invalid age");

        Map<String, Object> requestBodyMap = Map.of(
                "profileToken", profile.getToken(),
                "plantToken", plant.getToken(),
                "newAge", newAge
        );
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/plant/change/age"))
                .header("Content-Type", "application/json")
                .PUT(BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    @Override
    public boolean deletePlantFromProfile(Profile profile, Plant plant) throws IOException {
        if (profile == null || plant == null) throw new IllegalArgumentException("Input data cannot be null");

        Map<String, Object> requestBodyMap = Map.of(
                "profileToken", profile.getToken(),
                "plantToken", plant.getToken()
        );
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/plant/delete"))
                .header("Content-Type", "application/json")
                .method("DELETE", BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    @Override
    public boolean removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException {
        if (profile == null || plant == null || day == null) throw new IllegalArgumentException("Input data cannot be null");

        Map<String, Object> requestBodyMap = Map.of(
                "profileToken", profile.getToken(),
                "plantToken", plant.getToken(),
                "day", day
        );
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/plant/remove/day"))
                .header("Content-Type", "application/json")
                .method("DELETE", BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    @Override
    public boolean addDayToPlant(Profile profile, Plant plant, String day) throws IOException {
        if (profile == null || plant == null || day == null) throw new IllegalArgumentException("Input data cannot be null");

        Map<String, Object> requestBodyMap = Map.of(
                "profileToken", profile.getToken(),
                "plantToken", plant.getToken(),
                "day", day
        );
        String requestBody = objectMapper.writeValueAsString(requestBodyMap);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/plant/add/day"))
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(requestBody))
                .build();

        return sendRequestAndCheckSuccess(request);
    }

    //fungerer iikke
    @Override
public Plant loadPlant(String profileToken, String plantToken) throws IOException {
    if (profileToken == null || plantToken == null) {
        throw new IllegalArgumentException("Input data cannot be null");
    }

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(baseUrl + "/plant/load/" + plantToken + "/" + profileToken))
            .GET()
            .build();

    HttpResponse<String> response = sendRequest(request);

    // Logg JSON-responsen for debugging
    System.out.println("Raw JSON Response: " + response.body());

    // Bruk ObjectMapper til å lese JSON-innholdet til et JsonNode-objekt
    JsonNode rootNode = objectMapper.readTree(response.body());
    if (rootNode == null || !rootNode.isObject()) {
        throw new IOException("Uventet format på responsen: " + response.body());
    }

    // Hent verdier fra JSON-svaret for å bygge Plant manuelt
    String name = rootNode.path("name").asText(null);
    String type = rootNode.path("type").asText(null);
    int age = rootNode.path("age").asInt(0);
    String token = rootNode.path("token").asText(null);

    if (name == null || type == null || token == null) {
        throw new IOException("Manglende nødvendige felter i responsen.");
    }

    Plant plant = new Plant(name, type, age);
    plant.setToken(token);

    // Håndter vannedager dersom de finnes
    JsonNode wateringDaysNode = rootNode.path("watering_days");
    if (wateringDaysNode.isArray()) {
        for (JsonNode dayNode : wateringDaysNode) {
            String day = dayNode.asText(null);
            if (day != null) {
                plant.addWateringDay(day);
            }
        }
    }

    System.out.println("Deserialized Plant: " + plant);
    return plant;
}

}
