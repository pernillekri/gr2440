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

    @AfterEach
    public void clearFile() {
        try (BufferedWriter writer = Files.newBufferedWriter(testFilePath)) {
            writer.write("");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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

    @Test
    public void testGetProfileByToken() throws Exception {
        addProfile(testP1);

        mockMvc.perform(get("/api/profile/" + testP1.getToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(testP1.getUsername()));
    }

    @Test
    public void testGetProfileByTokenNotFound() throws Exception {
        addProfile(testP1);
        mockMvc.perform(get("/api/profile/" + testP2.getToken()))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testGetProfileByTokenNotFoundWhenNull() throws Exception {
        mockMvc.perform(get("/api/profile/null"))
                .andExpect(status().isNotFound());
    }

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
    @Test
    public void testGetProfile() throws Exception {
        addProfile(testP1);

        mockMvc.perform(get("/api/profile/getProfile")
                .param("username", testP1.getUsername())
                .param("password", testP1.getPassword()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(testP1.getUsername()));
    }

    @Test
    public void testGetProfileNotFound() throws Exception {
        mockMvc.perform(get("/api/profile/getProfile")
                .param("username", "nonexistent")
                .param("password", "wrongpass"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testProfileExists() throws Exception {
        addProfile(testP1);

        mockMvc.perform(get("/api/profileExist/" + testP1.getUsername()))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    @Test
    public void testProfileExistsNotFound() throws Exception {
        mockMvc.perform(get("/api/profileExist/nonexistent"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));
    }

    @Test
    public void testGetPlant() throws Exception {
        addProfile(testP1);
        addPlantToProfile(testP1.getToken(), p1);

        mockMvc.perform(get("/api/plant/load/" + p1.getToken() + "/" +
                testP1.getToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(p1.getName()));
    }

    @Test
    public void testGetPlantNotFound() throws Exception {
        mockMvc.perform(get("/api/plant/load/nonexistent/" + testP1.getToken()))
                .andExpect(status().isNotFound());
    }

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

    @Test
    public void testGetAllProfilesNoProfilesFound() throws Exception {
        mockMvc.perform(get("/api/profile/loadAll"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void testProfileExistsInvalidUsername() throws Exception {
        mockMvc.perform(get("/api/profileExist/nonexistent"))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));
    }

}
