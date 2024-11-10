package controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
// import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import core.Profile;
import json.JsonPlantTrackerPersistence;


class RestApiControllerTest {

    @InjectMocks
    private RestApiController restApiController;

    @Mock
    private JsonPlantTrackerPersistence persistence;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateProfileSuccess() throws IOException {
        // Arrange
        Map<String, Object> profileData = new HashMap<>();
        profileData.put("name", "Test Name");
        profileData.put("age", 30);
        profileData.put("username", "testuser");
        profileData.put("password", "testpass");
        profileData.put("token", "testtoken");

        Profile profile = new Profile("Test Name", 30, "testuser", "testpass");
        profile.setToken("testtoken");

        when(persistence.saveProfile(any(Profile.class))).thenReturn(true);

        ResponseEntity<String> response = restApiController.createProfile(profileData);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("testtoken", response.getBody());
        verify(persistence, times(1)).saveProfile(any(Profile.class));
    }

    @Test
    void testCreateProfileConflict() throws IOException {
        // Arrange
        Map<String, Object> profileData = new HashMap<>();
        profileData.put("name", "Test Name");
        profileData.put("age", 30);
        profileData.put("username", "testuser");
        profileData.put("password", "testpass");
        profileData.put("token", "testtoken");

        when(persistence.saveProfile(any(Profile.class))).thenReturn(false);

        ResponseEntity<String> response = restApiController.createProfile(profileData);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("Username already exists", response.getBody());
    }

    @Test
    void testGetAllProfiles() throws IOException {
        // Arrange
        List<Profile> profiles = Arrays.asList(
                new Profile("Testuser one", 25, "user1", "pass1"),
                new Profile("Testuser two", 30, "user2", "pass2")
        );

        when(persistence.loadAllProfiles()).thenReturn(new ArrayList<>(profiles));

        // Act
        ResponseEntity<ArrayList<Profile>> response = restApiController.getAllProfiles();
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(profiles.size(), response.getBody().size());
    }

    // @Test
    // void testLoginSuccess() throws IOException {
    //     // Arrange
    //     Map<String, String> credentials = new HashMap<>();
    //     credentials.put("username", "user1");
    //     credentials.put("password", "pass1");

    //     Profile profile = new Profile("User1", 25, "user1", "pass1");
    //     profile.setToken("token1");

    //     when(plantTrackerPersistence.loadProfile("user1", "pass1")).thenReturn(profile);

    //     // Act
    //     ResponseEntity<String> response = restApiController.login(credentials);

    //     // Assert
    //     assertEquals(HttpStatus.OK, response.getStatusCode());
    //     assertEquals("token1", response.getBody());
    // }

    // @Test
    // void testLoginUnauthorized() throws IOException {
    //     // Arrange
    //     Map<String, String> credentials = new HashMap<>();
    //     credentials.put("username", "user1");
    //     credentials.put("password", "wrongpass");

    //     when(plantTrackerPersistence.loadProfile("user1", "wrongpass")).thenReturn(null);

    //     // Act
    //     ResponseEntity<String> response = restApiController.login(credentials);

    //     // Assert
    //     assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    //     assertEquals("Invalid username or password", response.getBody());
    // }
}
