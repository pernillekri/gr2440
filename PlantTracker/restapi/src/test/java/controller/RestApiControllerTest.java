package controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import core.Profile;
import json.JsonPlantTrackerPersistence;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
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

    @MockBean
    private JsonPlantTrackerPersistence persistence;

    @InjectMocks
    private RestApiController restApiController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateProfileSuccess() throws Exception {
        // JSON-streng for testdata i stedet for ObjectMapper
        String profileDataJson = """
        {
            "name": "Test Name",
            "age": 30,
            "username": "testuser",
            "password": "testpass",
            "token": "testtoken"
        }
        """;

        when(persistence.saveProfile(any(Profile.class))).thenReturn(true);

        mockMvc.perform(post("/api/profile/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(profileDataJson))
                .andExpect(status().isCreated())
                .andExpect(content().string("testtoken"));
    }

    @Test
    void testCreateProfileConflict() throws Exception {
        // JSON-streng for testdata
        String profileDataJson = """
        {
            "name": "Test Name",
            "age": 30,
            "username": "testuser",
            "password": "testpass",
            "token": "testtoken"
        }
        """;

        when(persistence.saveProfile(any(Profile.class))).thenReturn(false);

        mockMvc.perform(post("/api/profile/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(profileDataJson))
                .andExpect(status().isConflict())
                .andExpect(content().string("Username already exists"));
    }

    // @Test
    // void testGetAllProfiles() throws Exception {
    //     ArrayList<Profile> profiles = new ArrayList<>();
    //     profiles.add(new Profile("Testuser one", 25, "user1", "pass1"));
    //     profiles.add(new Profile("Testuser two", 30, "user2", "pass2"));

    //     when(persistence.loadAllProfiles()).thenReturn(profiles);

    //     mockMvc.perform(get("/api/profile/loadAll")
    //             .contentType(MediaType.APPLICATION_JSON))
    //             .andExpect(status().isOk())
    //             .andExpect(jsonPath("$.length()").value(profiles.size()));
    // }
}
