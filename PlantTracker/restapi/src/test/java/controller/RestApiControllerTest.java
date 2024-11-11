package controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;

import core.Plant;
import core.Profile;

@SpringBootTest
@AutoConfigureMockMvc
class RestApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final Path testFilePath = Path.of("test_profiles.json");
    private RestApiController restApiController;

    private Profile testP1;
    private Profile testP2;
    private Profile testP3;
    private Profile testP4;

    private Plant p1;
    private Plant p2;
    private Plant p3;

    @BeforeEach
    public final void setUp() throws IOException {
        this.restApiController = new RestApiController("test_profiles.json");
        this.mockMvc = MockMvcBuilders.standaloneSetup(restApiController).build();

        if (Files.exists(testFilePath)) {
            Files.delete(testFilePath);
        }
        Files.createFile(testFilePath);

        this.testP1 = new Profile("Pernille Kristensen", 20, "per", "p");
        this.testP2 = new Profile("Emma Ruhcheva", 21, "emm", "e");
        this.testP3 = new Profile("Siri Skjorestad", 21, "sir", "s");
        this.testP4 = new Profile("Jessica Liu", 21, "jes", "j");

        this.p1 = new Plant("Nils", "Monstera", 1);
        this.p2 = new Plant("Hans", "Busk", 2);
        this.p3 = new Plant("Ole", "Kaktus", 3);
    }

    @AfterEach
    public final void cleanUp() throws IOException {
        if (Files.exists(testFilePath)) {
            Files.delete(testFilePath);
        }
    }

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

    @Test
    public void testLoadAll() throws Exception {
        addProfile(testP1);
        addProfile(testP2);

        mockMvc.perform(get("/api/profile/loadAll"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value(testP1.getUsername()))
                .andExpect(jsonPath("$[1].username").value(testP2.getUsername()));
    }

    @Test
    public void testLoadAllNotFound() throws Exception {
        mockMvc.perform(get("/api/profile/loadAll"))
                .andExpect(status().isNotFound());
    }

    // @Test
    // public void testLoginSuccess() throws Exception {
    //     addProfile(testP1);

    //     Map<String, String> loginData = new HashMap<>();
    //     loginData.put("username", testP1.getUsername());
    //     loginData.put("password", testP1.getPassword());

    //     mockMvc.perform(post("/api/profile/login")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(objectMapper.writeValueAsString(loginData)))
    //             .andExpect(status().isOk())
    //             .andExpect(content().string(testP1.getToken()));
    // }

    // @Test
    // public void testLoginUnauthorized() throws Exception {
    //     Map<String, String> loginData = new HashMap<>();
    //     loginData.put("username", "wrongUsername");
    //     loginData.put("password", "wrongPassword");

    //     mockMvc.perform(post("/api/profile/login")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(objectMapper.writeValueAsString(loginData)))
    //             .andExpect(status().isUnauthorized())
    //             .andExpect(content().string("Invalid username or password"));
    // }

    @Test
    public void testGetProfileByToken() throws Exception {
        addProfile(testP1);

        mockMvc.perform(get("/api/profile/" + testP1.getToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(testP1.getUsername()));
    }

    // @Test
    // public void testGetProfileByTokenNotFound() throws Exception {
    //     mockMvc.perform(get("/api/profile/invalidToken"))
    //             .andExpect(status().isNotFound());
    // }

    @Test
    public void testAddPlantToProfile() throws Exception {
        addProfile(testP1);

        Map<String, Object> plantData = new HashMap<>();
        plantData.put("userToken", testP1.getToken());
        plantData.put("plantToken", p1.getToken());
        plantData.put("plantName", p1.getName());
        plantData.put("plantType", p1.getType());
        plantData.put("plantAge", p1.getAge());

        mockMvc.perform(post("/api/plant/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(plantData)))
                .andExpect(status().isOk());
    }

    // @Test
    // public void testAddPlantToProfileConflict() throws Exception {
    //     addProfile(testP1);
    //     storage.savePlantToProfile(p1, testP1.getToken());

    //     Map<String, Object> plantData = new HashMap<>();
    //     plantData.put("userToken", testP1.getToken());
    //     plantData.put("plantToken", p1.getToken());
    //     plantData.put("plantName", p1.getName());
    //     plantData.put("plantType", p1.getType());
    //     plantData.put("plantAge", p1.getAge());

    //     mockMvc.perform(post("/api/plant/add")
    //             .contentType(MediaType.APPLICATION_JSON)
    //             .content(objectMapper.writeValueAsString(plantData)))
    //             .andExpect(status().isConflict());
    // }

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
}
