package controller;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.lang.reflect.Field;

import com.fasterxml.jackson.databind.ObjectMapper;

import core.Plant;
import core.Profile;
import json.PlantTrackerPersistence;
import json.RemotePlantTrackerPersistence;

/**
 * Integration tests for the {@link RestApiController} class, which provides
 * REST endpoints
 * for managing user {@link Profile}s and {@link Plant}s.
 * Uses {@link MockMvc} for simulating HTTP requests and verifying the
 * responses.
 */
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class RestApiControllerTest {

    private MockMvc mockMvc;

    @Mock
    private PlantTrackerPersistence plantTrackerPersistence;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final Path testFilePath = Paths.get(System.getProperty("user.home"), "test_restapi.json");
    private RestApiController restApiController;

    private Profile testP1;
    private Profile testP2;
    private Profile testP3;
    private Profile testP4;

    private Plant p1;
    private Plant p2;
    private Plant p3;

    /**
     * Sets up test data and initializes the RestApiController and MockMvc instances
     * for each test method.
     * Creates test profiles and plants for use in the tests.
     *
     * @throws IOException if an error occurs while setting up the test environment
     */
    @BeforeEach
    public final void setUp() throws IOException {
        if (this.restApiController == null) {
            this.restApiController = new RestApiController("test_restapi.json");
            this.mockMvc = MockMvcBuilders.standaloneSetup(restApiController).build();
        }

        this.testP1 = new Profile("Pernille Kristensen", 20, "per", "p");
        this.testP2 = new Profile("Emma Ruhcheva", 21, "emm", "e");
        this.testP3 = new Profile("Siri Skjorestad", 21, "sir", "s");
        this.testP4 = new Profile("Jessica Liu", 21, "jes", "j");

        this.p1 = new Plant("Nils", "Monstera", 1);
        this.p2 = new Plant("Hans", "Busk", 2);
        this.p3 = new Plant("Ole", "Kaktus", 3);
    }

    /**
     * Clears the test data file after each test to ensure a clean state for the
     * next test.
     */
    @AfterEach
    public void clearFile() {
        try (BufferedWriter writer = Files.newBufferedWriter(testFilePath)) {
            writer.write("");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Helper method for adding a new {@link Profile} by simulating a POST request
     * to the profile creation endpoint.
     *
     * @param profile the profile to add
     * @throws Exception if an error occurs while performing the request
     */
    private void addProfile(Profile profile) throws Exception {
        Map<String, Object> profileData = new HashMap<>();
        profileData.put("name", profile.getFullName());
        profileData.put("age", profile.getAge());
        profileData.put("username", profile.getUsername());
        profileData.put("password", profile.getPassword());
        profileData.put("token", profile.getToken());

        mockMvc.perform(post("/api/profile/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(profileData)))
                .andExpect(status().isCreated());
    }

    /**
     * Helper method for adding a new {@link Plant} to a user's {@link Profile}
     * by simulating a POST request to the plant addition endpoint.
     *
     * @param userToken the token identifying the user's profile
     * @param plant     the plant to add to the profile
     * @throws Exception if an error occurs while performing the request
     */
    private void addPlantToProfile(String userToken, Plant plant) throws Exception {
        Map<String, Object> plantData = new HashMap<>();
        plantData.put("userToken", userToken);
        plantData.put("plantToken", plant.getToken());
        plantData.put("plantName", plant.getName());
        plantData.put("plantType", plant.getType());
        plantData.put("plantAge", plant.getAge());
        if (plant.getWateringDays().size() != 0) {
            plantData.put("plantWateringDays", plant.getWateringDays());
        } else {
            plantData.put("plantWateringDays", new ArrayList<String>());
        }

        mockMvc.perform(post("/api/plant/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(plantData)))
                .andExpect(status().isOk());
    }

    /**
     * Tests the {@link RestApiController#createProfile(Map<String, Object>)} method.
     * Tests the {@link Profile} creation endpoint to ensure that a new profile can
     * be created successfully.
     * Verifies that a conflict response is returned if a profile with the same
     * username already exists.
     *
     * @throws Exception if an error occurs while performing the requests
     */
    @Test
    public void testCreateProfile() throws Exception {
        Map<String, Object> profileData = new HashMap<>();
        profileData.put("name", testP1.getFullName());
        profileData.put("age", testP1.getAge());
        profileData.put("username", testP1.getUsername());
        profileData.put("password", testP1.getPassword());
        profileData.put("token", testP1.getToken());

        mockMvc.perform(post("/api/profile/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(profileData)))
                .andExpect(status().isCreated())
                .andExpect(content().string(testP1.getToken()));

        mockMvc.perform(post("/api/profile/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(profileData)))
                .andExpect(status().isConflict())
                .andExpect(content().string("Username already exists"));
    }

    /**
     * Tests the {@link RestApiController#getAllProfiles()} method.
     * Tests the load all profiles endpoint to ensure all profiles are retrieved
     * successfully.
     * Adds multiple profiles and verifies that each {@link Profile} is returned in
     * the response.
     *
     * @throws Exception if an error occurs while performing the request
     */
    @Test
    public void testLoadAll() throws Exception {
        addProfile(testP1);
        addProfile(testP2);

        mockMvc.perform(get("/api/profile/loadAll"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value(testP1.getUsername()))
                .andExpect(jsonPath("$[1].username").value(testP2.getUsername()));
    }

    /**
     * Tests the {@link RestApiController#getAllProfiles()} method.
     * Tests the load all profiles endpoint when no profiles exist.
     *
     * @throws Exception if an error occurs while performing the request
     */
    @Test
    public void testLoadAllNotFound() throws Exception {
        mockMvc.perform(get("/api/profile/loadAll"))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests the {@link RestApiController#login(Map<String, String>)} method.
     * Tests the login endpoint for a successful login.
     * Adds a {@link Profile} and verifies that the login returns a 200 OK status
     * and the correct user token.
     *
     * @throws Exception if an error occurs while performing the request
     */
    @Test
    public void testLoginSuccess() throws Exception {
        addProfile(testP1);

        Map<String, String> loginData = new HashMap<>();
        loginData.put("username", testP1.getUsername());
        loginData.put("password", testP1.getPassword());

        mockMvc.perform(post("/api/profile/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginData)))
                .andExpect(status().isOk())
                .andExpect(content().string(testP1.getToken()));
    }

    /**
     * Tests the {@link RestApiController#login(Map<String, String>)} method.
     * Tests the login endpoint with incorrect credentials.
     * Verifies that a 401 Unauthorized status and an error message are returned.
     *
     * @throws Exception if an error occurs while performing the request
     */
    @Test
    public void testLoginUnauthorized() throws Exception {
        Map<String, String> loginData = new HashMap<>();
        loginData.put("username", "wrongUsername");
        loginData.put("password", "wrongPassword");

        mockMvc.perform(post("/api/profile/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginData)))
                .andExpect(status().isUnauthorized())
                .andExpect(content().string("Invalid username or password"));
    }

    /**
     * Tests the {@link RestApiController#getProfileByToken(String)} method.
     * Tests the endpoint for retrieving a {@link Profile} by token.
     * Adds a profile, then retrieves it by token, verifying that the response
     * contains the expected username.
     *
     * @throws Exception if an error occurs while performing the request
     */
    @Test
    public void testGetProfileByToken() throws Exception {
        addProfile(testP1);

        mockMvc.perform(get("/api/profile/" + testP1.getToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(testP1.getUsername()));
    }

    /**
     * Tests the {@link RestApiController#getProfileByToken(String)} method.
     * Tests the {@link Profile} retrieval endpoint with an invalid token.
     * Verifies that a 404 Not Found status is returned when the token is not
     * associated with any profile.
     *
     * @throws Exception if an error occurs while performing the request
     */
    @Test
    public void testGetProfileByTokenNotFound() throws Exception {
        addProfile(testP1);
        mockMvc.perform(get("/api/profile/" + testP2.getToken()))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests the {@link RestApiController#getProfileByToken(String)} method.
     * Tests retrieving a {@link Profile} by a null token.
     * Expects a Not Found (404) response.
     *
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testGetProfileByTokenNotFoundWhenNull() throws Exception {
        mockMvc.perform(get("/api/profile/null"))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests the {@link RestApiController#addPlant(Map<String, Object>)} method.
     * Tests the endpoint for adding a plant to a user's profile.
     * Adds a {@link Profile}, then adds a {@link Plant} to the profile, verifying
     * that the request returns a 200 OK status.
     *
     * @throws Exception if an error occurs while performing the request
     */
    @Test
    public void testAddPlantToProfile() throws Exception {
        addProfile(testP1);
        p1.addWateringDay("Monday");

        Map<String, Object> plantData = new HashMap<>();
        plantData.put("userToken", testP1.getToken());
        plantData.put("plantToken", p1.getToken());
        plantData.put("plantName", p1.getName());
        plantData.put("plantType", p1.getType());
        plantData.put("plantAge", p1.getAge());
        if (p1.getWateringDays().size() != 0) {
            plantData.put("plantWateringDays", p1.getWateringDays());
        } else {
            plantData.put("plantWateringDays", new ArrayList<String>());
        }

        mockMvc.perform(post("/api/plant/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(plantData)))
                .andExpect(status().isOk());
    }

    /**
     * Tests the {@link RestApiController#addPlant(Map<String, Object>)} method.
     * Tests the endpoint for adding a {@link Plant} to a {@link Profile} when a plant
     * with the same token already exists.
     * Verifies that a 409 Conflict status is returned for duplicate plant addition.
     *
     * @throws Exception if an error occurs while performing the request
     */
    @Test
    public void testAddPlantToProfileConflict() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> plantData = new HashMap<>();
        plantData.put("userToken", testP1.getToken());
        plantData.put("plantToken", p1.getToken());
        plantData.put("plantName", p1.getName());
        plantData.put("plantType", p1.getType());
        plantData.put("plantAge", p1.getAge());
        if (p1.getWateringDays().size() != 0) {
            plantData.put("plantWateringDays", p1.getWateringDays());
        } else {
            plantData.put("plantWateringDays", new ArrayList<String>());
        }

        mockMvc.perform(post("/api/plant/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(plantData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests the {@link RestApiController#getProfile(String,String)} method.
     * Tests that a {@link Profile} can be retrieved successfully by username and password.
     * Ensures the correct profile data is returned.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testGetProfile() throws Exception {
        addProfile(testP1);

        mockMvc.perform(get("/api/profile/getProfile")
                .param("username", testP1.getUsername())
                .param("password", testP1.getPassword()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(testP1.getUsername()));
    }

    /**
     * Tests the {@link RestApiController#getProfile(String,String)} method.
     * Tests the scenario where a {@link Profile} is not found by the provided username and password.
     * Expects a 404 Not Found status.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testGetProfileNotFound() throws Exception {
        mockMvc.perform(get("/api/profile/getProfile")
                .param("username", "nonexistent")
                .param("password", "wrongpass"))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests the {@link RestApiController#profileExists(String)} method.
     * Tests that the existence of a {@link Profile} by username is confirmed.
     * Expects a response of "true".
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testProfileExists() throws Exception {
        addProfile(testP1);

        mockMvc.perform(get("/api/profileExist/" + testP1.getUsername()))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests the {@link RestApiController#profileExists(String)} method.
     * Tests that a non-existent {@link Profile} returns "false" when checked by username.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testProfileExistsNotFound() throws Exception {
        mockMvc.perform(get("/api/profileExist/nonexistent"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));
    }

    /**
     * Tests the {@link RestApiController#getPlant(String, String)} method.
     * Tests that a {@link Plant} can be retrieved successfully by plant and {@link Profile} tokens.
     * Ensures the correct plant data is returned.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testGetPlant() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        mockMvc.perform(get("/api/plant/load/" + p1.getToken() + "/" +
                testP1.getToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(p1.getName()));
    }

    /**
     * Tests the {@link RestApiController#getPlant(String, String)} method.
     * Tests the scenario where a {@link Plant} is not found by plant and profile tokens.
     * Expects a 404 Not Found status.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testGetPlantNotFound() throws Exception {
        mockMvc.perform(get("/api/plant/load/nonexistent/" + testP1.getToken()))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests the {@link RestApiController#changeProfileName(Map<String, Object>)} method.
     * Tests that a {@link Profile}'s name can be changed successfully.
     * Expects a response of "true".
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testChangeProfileName() throws Exception {
        addProfile(testP1);

        Map<String, Object> changeNameData = new HashMap<>();
        changeNameData.put("profileToken", testP1.getToken());
        changeNameData.put("newName", "New Name");

        mockMvc.perform(post("/api/profile/change/name")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeNameData)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests the {@link RestApiController#changeProfileName(Map<String, Object>)} method.
     * Tests the scenario where changing a {@link Profile} name results in a conflict; null values.
     * Expects a 409 Conflict status.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testChangeProfileNameConflict() throws Exception {
        addProfile(testP1);

        Map<String, Object> changeNameData = new HashMap<>();
        changeNameData.put("profileToken", testP1.getToken());
        changeNameData.put("newName", null);

        mockMvc.perform(post("/api/profile/change/name")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeNameData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests the {@link RestApiController#changeProfileAge(Map<String, Object>)} method.
     * Tests that a {@link Profile}'s age can be changed successfully.
     * Expects a response of "true".
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testChangeProfileAge() throws Exception {
        addProfile(testP1);

        Map<String, Object> changeAgeData = new HashMap<>();
        changeAgeData.put("profileToken", testP1.getToken());
        changeAgeData.put("newAge", 25);

        mockMvc.perform(post("/api/profile/change/age")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeAgeData)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests the {@link RestApiController#changeProfileAge(Map<String, Object>)} method.
     * Tests the scenario where changing a {@link Profile}'s age results in a conflict; invalid age.
     * Expects a 409 Conflict status.
     *
     * @throws Exception if the request processing fails
     */

    @Test
    public void testChangeProfileAgeConflict() throws Exception {
        addProfile(testP1);

        Map<String, Object> changeAgeData = new HashMap<>();
        changeAgeData.put("profileToken", testP1.getToken());
        changeAgeData.put("newAge", -1);

        mockMvc.perform(post("/api/profile/change/age")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeAgeData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests the {@link RestApiController#changeProfilePassword(Map<String, Object>)} method.
     * Tests that a {@link Profile}'s password can be changed successfully.
     * Expects a response of "true".
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testChangeProfilePassword() throws Exception {
        addProfile(testP1);

        Map<String, Object> changeAgeData = new HashMap<>();
        changeAgeData.put("profileToken", testP1.getToken());
        changeAgeData.put("newPassword", "safepassword");

        mockMvc.perform(post("/api/profile/change/password")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeAgeData)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests the {@link RestApiController#changeProfilePassword(Map<String, Object>)} method.
     * Tests the scenario where changing a {@link Profile}'s password results in a conflict; null value.
     * Expects a 409 Conflict status.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testChangeProfilePasswordConflict() throws Exception {
        addProfile(testP1);

        Map<String, Object> changeAgeData = new HashMap<>();
        changeAgeData.put("profileToken", testP1.getToken());
        changeAgeData.put("newPassword", null);

        mockMvc.perform(post("/api/profile/change/password")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeAgeData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests the {@link RestApiController#changeProfileUsername(Map<String, Object>)} method.
     * Tests the scenario where attempting to change a {@link Profile}'s username
     * to an existing username results in a conflict.
     * Expects a 409 Conflict status.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testChangeProfileUsernameConflict() throws Exception {
        addProfile(testP1);
        addProfile(testP2);

        mockMvc.perform(get("/api/profile/loadAll"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value(testP1.getUsername()))
                .andExpect(jsonPath("$[1].username").value(testP2.getUsername()));

        Map<String, Object> changeUsernameData = new HashMap<>();
        changeUsernameData.put("profileToken", testP1.getToken());
        changeUsernameData.put("newUsername", testP2.getUsername());

        mockMvc.perform(post("/api/profile/change/username")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeUsernameData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests the {@link RestApiController#changeProfileUsername(Map<String, Object>)} method.
     * Tests the scenario where a {@link Profile}'s username is changed successfully.
     * Adds two profiles, verifies initial usernames, and changes the username of one profile.
     * Expects an OK (200) response and a "true" response content upon successful change.
     *
     * @throws Exception if the request processing fails.
     */
    @Test
    public void testChangeProfileUsernameSuccess() throws Exception {
        addProfile(testP1);
        addProfile(testP2);

        mockMvc.perform(get("/api/profile/loadAll"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value(testP1.getUsername()))
                .andExpect(jsonPath("$[1].username").value(testP2.getUsername()));

        Map<String, Object> changeUsernameData = new HashMap<>();
        changeUsernameData.put("profileToken", testP1.getToken());
        changeUsernameData.put("newUsername", "NewUsername");

        mockMvc.perform(post("/api/profile/change/username")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeUsernameData)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests the {@link RestApiController#changePlantName(Map<String, Object>)} method.
     * Tests that a {@link Plant}'s name can be changed successfully within a {@link Profile}.
     * Expects a response of "true".
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testChangePlantName() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> changeNameData = new HashMap<>();
        changeNameData.put("profileToken", testP1.getToken());
        changeNameData.put("plantToken", p1.getToken());
        changeNameData.put("newName", "New Plant Name");

        mockMvc.perform(put("/api/plant/change/name")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeNameData)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests the {@link RestApiController#changePlantName(Map<String, Object>)} method.
     * Tests the scenario where changing a {@link Plant}'s name
     * results in a conflict due to a null value for the new name.
     * Adds a {@link Profile} and a {@link Plant} to the profile, then attempts to change the plant's name to null.
     * Expects a Conflict (409) response due to invalid input.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testChangePlantNameConflict() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> changeNameData = new HashMap<>();
        changeNameData.put("profileToken", testP1.getToken());
        changeNameData.put("plantToken", p1.getToken());
        changeNameData.put("newName", null);

        mockMvc.perform(put("/api/plant/change/name")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeNameData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests the {@link RestApiController#deletePlantFromProfile(Map<String, Object>)} method.
     * Tests that a {@link Plant} can be successfully deleted from a {@link Profile}.
     * Expects a response of "true".
     *
     * @throws Exception if the request processing fails.
     */
    @Test
    public void testDeletePlantFromProfile() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> deleteData = new HashMap<>();
        deleteData.put("profileToken", testP1.getToken());
        deleteData.put("plantToken", p1.getToken());

        mockMvc.perform(delete("/api/plant/delete")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(deleteData)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests the {@link RestApiController#deletePlantFromProfile(Map<String, Object>)} method.
     * Tests the scenario where deleting a {@link Plant} from a {@link Profile}
     * fails due to a null value for the plant token.
     * Adds a {@link Profile} and a {@link Plant} to the profile, then attempts to delete the plant using a null token.
     * Expects a Conflict (409) response due to invalid plant token input.
     *
     * @throws Exception if the request processing fails.
     */
    @Test
    public void testDeletePlantFromProfileFail() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> deleteData = new HashMap<>();
        deleteData.put("profileToken", testP1.getToken());
        deleteData.put("plantToken", null);

        mockMvc.perform(delete("/api/plant/delete")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(deleteData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests the {@link RestApiController#addDayToPlant(Map<String, Object>)} method.
     * Tests that a day can be added successfully to a {@link Plant}'s watering schedule within a {@link Plant}.
     * Expects a response of "true".
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testAddDayToPlant() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> addDayData = new HashMap<>();
        addDayData.put("profileToken", testP1.getToken());
        addDayData.put("plantToken", p1.getToken());
        addDayData.put("day", "Monday");

        mockMvc.perform(post("/api/plant/add/day")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addDayData)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests the {@link RestApiController#addDayToPlant(Map<String, Object>)} method.
     * Tests the scenario where adding a day to a {@link Plant}'s watering schedule fails.
     * Adds a {@link Profile} and a {@link Plant} to the profile,
     * then attempts to add a watering day using a null plant token.
     * Expects a Conflict (409) response due to the invalid plant token.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testAddDayToPlantFail() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> addDayData = new HashMap<>();
        addDayData.put("profileToken", testP1.getToken());
        addDayData.put("plantToken", null);
        addDayData.put("day", "Monday");

        mockMvc.perform(post("/api/plant/add/day")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addDayData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests the {@link RestApiController#removeDayFromPlant(Map<String, Object>)} method.
     * Tests that a day can be successfully removed from a {@link Plant}'s watering schedule within a {@link Profile}.
     * Expects a response of "true".
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testRemoveDayFromPlant() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> addDayData = new HashMap<>();
        addDayData.put("profileToken", testP1.getToken());
        addDayData.put("plantToken", p1.getToken());
        addDayData.put("day", "Monday");

        mockMvc.perform(post("/api/plant/add/day")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addDayData)))
                .andExpect(status().isOk());

        mockMvc.perform(delete("/api/plant/remove/day")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addDayData)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests the {@link RestApiController#removeDayFromPlant(Map<String, Object>)} method.
     * Tests the scenario where removing a day from a {@link Plant}'s watering schedule fails.
     * Adds a {@link Profile} and a {@link Plant} to the profile, adds a watering day to the plant,
     * and then attempts to remove it using a null plant token.
     * Expects a Conflict (409) response due to the invalid plant token.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testRemoveDayFromPlantFail() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> addDayData = new HashMap<>();
        addDayData.put("profileToken", testP1.getToken());
        addDayData.put("plantToken", p1.getToken());
        addDayData.put("day", "Monday");

        mockMvc.perform(post("/api/plant/add/day")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(addDayData)))
        .andExpect(status().isOk());

        addDayData.put("plantToken", null);

        mockMvc.perform(delete("/api/plant/remove/day")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addDayData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests the {@link RestApiController#changePlantAge(Map<String, Object>)} method.
     * Tests the scenario where changing a {@link Plant}'s age fails.
     * Attempts to change the plant's age to a negative value.
     * Expects a Bad Request (400) response due to invalid age input.
     *
     * @throws Exception if the request processing fails
     */
    @Test
    public void testChangePlantAgeIllegalArgument() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> changeAgeData = new HashMap<>();
        changeAgeData.put("profileToken", testP1.getToken());
        changeAgeData.put("plantToken", p1.getToken());
        changeAgeData.put("newAge", -1);

        mockMvc.perform(put("/api/plant/change/age")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeAgeData)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Tests changing the age of a {@link Plant} when the {@link Profile} does not exist.
     * Expects a Conflict (409) response.
     * Tests the {@link RestApiController#changePlantAge(Map<String, Object>)} method.
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testChangePlantAgeSuccess() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        Map<String, Object> changeAgeData = new HashMap<>();
        changeAgeData.put("profileToken", testP1.getToken());
        changeAgeData.put("plantToken", p1.getToken());
        changeAgeData.put("newAge", 1);

        mockMvc.perform(put("/api/plant/change/age")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeAgeData)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    /**
     * Tests adding a {@link Plant} to a {@link Profile} using an invalid profile token.
     * Expects a Not Found (404) response.
     * Tests the {@link RestApiController#addPlant(Map<String, Object>)} method.
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testAddPlantInvalidProfile() throws Exception {
        Map<String, Object> plantData = new HashMap<>();
        plantData.put("userToken", "invalidToken");
        plantData.put("plantToken", p1.getToken());
        plantData.put("plantName", p1.getName());
        plantData.put("plantType", p1.getType());
        plantData.put("plantAge", p1.getAge());
        if (p1.getWateringDays().size() != 0) {
            plantData.put("plantWateringDays", p1.getWateringDays());
        } else {
            plantData.put("plantWateringDays", new ArrayList<String>());
        }
        mockMvc.perform(post("/api/plant/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(plantData)))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests changing the username of a {@link Profile} to one that already exists.
     * Expects a Conflict (409) response.
     * Tests the {@link RestApiController#changeProfileUsername(Map<String, Object>)} method.
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testChangeProfileUsernameToExistingUsername() throws Exception {
        addProfile(testP1);
        addProfile(testP2);

        Map<String, Object> changeUsernameData = new HashMap<>();
        changeUsernameData.put("profileToken", testP1.getToken());
        changeUsernameData.put("newUsername", testP2.getUsername());

        mockMvc.perform(post("/api/profile/change/username")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(changeUsernameData)))
                .andExpect(status().isConflict());
    }

    /**
     * Tests logging in with an invalid username or password.
     * Expects an Unauthorized (401) response.
     * Tests the {@link RestApiController#login(Map<String, String>)} method.
     *
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testLoginInvalidUsernameOrPassword() throws Exception {
        Map<String, String> loginData = new HashMap<>();
        loginData.put("username", "nonexistentUser");
        loginData.put("password", "wrongPassword");

        mockMvc.perform(post("/api/profile/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(loginData)))
                .andExpect(status().isUnauthorized());
    }

    /**
     * Tests retrieving a {@link Profile} by an invalid token.
     * Expects a Not Found (404) response.
     * Tests the {@link RestApiController#getProfile(String, String)} method.
     *
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testGetProfileByTokenInvalidToken() throws Exception {
        mockMvc.perform(get("/api/profile/invalidToken"))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests retrieving a {@link Profile} by a null token.
     * Expects a Not Found (404) response.
     * Tests the {@link RestApiController#getProfile(String, String)} method.
     *
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testGetProfileByTokenWhenNull() throws Exception {
        mockMvc.perform(get("/api/profile/null"))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests creating a {@link Profile} with a username that already exists.
     * Expects a Conflict (409) response with a specific error message.
     * Tests the {@link RestApiController#createProfile(Map<String, Object>)} method.
     *
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testCreateProfileWithExistingUsername() throws Exception {
        addProfile(testP1);

        Map<String, Object> profileData = new HashMap<>();
        profileData.put("name", "Duplicate User");
        profileData.put("age", 30);
        profileData.put("username", testP1.getUsername());
        profileData.put("password", "newpassword");
        profileData.put("token", "newToken");

        mockMvc.perform(post("/api/profile/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(profileData)))
                .andExpect(status().isConflict())
                .andExpect(content().string("Username already exists"));
    }

    /**
     * Tests retrieving all profiles when no profiles are found.
     * Expects a Not Found (404) response.
     * Tests the {@link RestApiController#getAllProfiles()} method.
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testGetAllProfilesNoProfilesFound() throws Exception {
        mockMvc.perform(get("/api/profile/loadAll"))
                .andExpect(status().isNotFound());
    }

    /**
     * Tests checking if a {@link Profile} exists with an invalid username.
     * Expects an OK (200) response.
     * Tests the {@link RestApiController#profileExists(String)} method.
     * @throws Exception if the request or assertions fail
     */
    @Test
    public void testProfileExistsInvalidUsername() throws Exception {
        mockMvc.perform(get("/api/profileExist/nonexistent"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));
    }

}
