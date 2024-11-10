package controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import core.Plant;
import core.Profile;
import json.JsonPlantTrackerPersistence;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(RestApiController.class)
class RestApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private JsonPlantTrackerPersistence persistence;

    @InjectMocks
    private RestApiController restApiController;

    @BeforeEach
    void setUp() throws IOException {
        persistence = new JsonPlantTrackerPersistence("Test_Restapi.json");
        MockitoAnnotations.openMocks(this);
    }

    @AfterEach
    void tearDown() throws IOException {
        persistence.deleteTestFile();
    }

    @Test
    void testCreateProfileSuccess() throws Exception {
        String profileDataJson = """
        {
            "name": "Test Name",
            "age": 30,
            "username": "testuser",
            "password": "testpass",
            "token": "testtoken_success"
        }
        """;

        mockMvc.perform(post("/api/profile/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(profileDataJson))
                .andExpect(status().isCreated())
                .andExpect(content().string("testtoken_success"));
    }

    // @Test
    // void testCreateProfileConflict() throws Exception {
    //     String profileDataJson = """
    //     {
    //         "name": "Test Name",
    //         "age": 30,
    //         "username": "testuser",
    //         "password": "testpass",
    //         "token": "testtoken_conflict"
    //     }
    //     """;

    //     persistence.saveProfile(new Profile("Test Name", 30, "testuser", "testpass_conflict"));

    //     mockMvc.perform(post("/api/profile/create")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(profileDataJson))
    //             .andExpect(status().isConflict())
    //             .andExpect(content().string("Username already exists"));
    // }

    // @Test
    // void testGetAllProfiles() throws Exception {
    //     persistence.saveProfile(new Profile("Testuser one", 25, "user1", "pass1"));
    //     persistence.saveProfile(new Profile("Testuser two", 30, "user2", "pass2"));

    //     mockMvc.perform(get("/api/profile/loadAll")
    //             .contentType(MediaType.APPLICATION_JSON))
    //             .andExpect(status().isOk())
    //             .andExpect(jsonPath("$.length()").value(2));
    // }

    // @Test
    // void testLoginSuccess() throws Exception {
    //     persistence.saveProfile(new Profile("Test User", 30, "user1", "pass1"));

    //     String credentialsJson = """
    //     {
    //         "username": "user1",
    //         "password": "pass1"
    //     }
    //     """;

    //     mockMvc.perform(post("/api/profile/login")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(credentialsJson))
    //             .andExpect(status().isOk())
    //             .andExpect(jsonPath("$").exists());
    // }

    // @Test
    // void testLoginUnauthorized() throws Exception {
    //     String credentialsJson = """
    //     {
    //         "username": "user1",
    //         "password": "wrongpass"
    //     }
    //     """;

    //     mockMvc.perform(post("/api/profile/login")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(credentialsJson))
    //             .andExpect(status().isUnauthorized())
    //             .andExpect(content().string("Invalid username or password"));
    // }

    // @Test
    // void testGetProfileByToken() throws Exception {
    //     Profile profile = new Profile("Test User", 30, "user1", "pass1");
    //     profile.setToken("token123");
    //     persistence.saveProfile(profile);

    //     mockMvc.perform(get("/api/profile/token123")
    //             .contentType(MediaType.APPLICATION_JSON))
    //             .andExpect(status().isOk())
    //             .andExpect(jsonPath("$.username").value("user1"));
    // }

    // @Test
    // void testGetProfileByTokenNotFound() throws Exception {
    //     mockMvc.perform(get("/api/profile/nonexistent")
    //             .contentType(MediaType.APPLICATION_JSON))
    //             .andExpect(status().isNotFound());
    // }

    // @Test
    // void testChangeProfileName() throws Exception {
    //     Profile profile = new Profile("Old Name", 30, "user1", "pass1");
    //     profile.setToken("token123");
    //     persistence.saveProfile(profile);

    //     String changeNameJson = """
    //     {
    //         "profileToken": "token123",
    //         "newName": "New Name"
    //     }
    //     """;

    //     mockMvc.perform(post("/api/profile/change/name")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(changeNameJson))
    //             .andExpect(status().isOk())
    //             .andExpect(content().string("true"));
    // }

    // @Test
    // void testAddPlantToProfile() throws Exception {
    //     Profile profile = new Profile("Test User", 30, "user1", "pass1");
    //     profile.setToken("token123");
    //     persistence.saveProfile(profile);

    //     String plantDataJson = """
    //     {
    //         "userToken": "token123",
    //         "plantToken": "plant001",
    //         "plantName": "Rose",
    //         "plantType": "Flower",
    //         "plantAge": 1
    //     }
    //     """;

    //     mockMvc.perform(post("/api/plant/add")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(plantDataJson))
    //             .andExpect(status().isOk())
    //             .andExpect(content().string("true"));
    // }

    // @Test
    // void testChangePlantName() throws Exception {
    //     Profile profile = new Profile("Test User", 30, "user1", "pass1");
    //     profile.setToken("token123");
    //     Plant plant = new Plant("Rose", "Flower", 1);
    //     plant.setToken("plant001");
    //     profile.addPlant(plant);
    //     persistence.saveProfile(profile);

    //     String changeNameJson = """
    //     {
    //         "profileToken": "token123",
    //         "plantToken": "plant001",
    //         "newName": "Lily"
    //     }
    //     """;

    //     mockMvc.perform(put("/api/plant/change/name")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(changeNameJson))
    //             .andExpect(status().isOk())
    //             .andExpect(content().string("true"));
    // }
}
