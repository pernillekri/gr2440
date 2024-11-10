// package json;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.test.web.servlet.MockMvc;

// import core.Profile;

public class RemotePersistenceTest {

  @Autowired
  private MockMvc mockMvc;

//   @Mock
//   private RestTemplate restTemplate;

  @MockBean
  private RemotePlantTrackerPersistence remotePersistence;

//   private Profile testP1;

  @BeforeEach
  public void setUp() {
      MockitoAnnotations.openMocks(this);
      this.testP1 = new Profile("Test User", 25, "testuser", "testpass");
      testP1.setToken("testtoken");
  }

  // @Test
  // void testSaveProfile() throws Exception {
  //     // JSON string representing profile data
  //     String profileDataJson = """
  //     {
  //         "name": "Test User",
  //         "age": 25,
  //         "username": "testuser",
  //         "password": "testpass",
  //         "token": "testtoken"
  //     }
  //     """;

  //     // Mock the behavior of the remotePersistence.saveProfile method
  //     when(remotePersistence.saveProfile(testP1)).thenReturn(true);

  //     // Perform the POST request and check response status
  //     mockMvc.perform(post("/api/profile/create")
  //             .contentType(MediaType.APPLICATION_JSON)
  //             .content(profileDataJson))
  //             .andExpect(status().isCreated());

  //     // Ensure the method works as expected
  //     boolean result = remotePersistence.saveProfile(testP1);
  //     assertTrue(result);
  // }

  // @Test
  // void testLoadProfile() throws Exception {
  //     // JSON string representing profile data
  //     String profileDataJson = """
  //     {
  //         "name": "Test User",
  //         "age": 25,
  //         "username": "testuser",
  //         "password": "testpass",
  //         "token": "testtoken"
  //     }
  //     """;

  //     // Mock the behavior of the remotePersistence.loadProfile method
  //     when(remotePersistence.loadProfile("testuser", "testpass")).thenReturn(testP1);

  //     // Perform the GET request and check the response
  //     mockMvc.perform(get("/api/profile/getProfile")
  //             .param("username", "testuser")
  //             .param("password", "testpass")
  //             .contentType(MediaType.APPLICATION_JSON)
  //             .content(profileDataJson))
  //             .andExpect(status().isOk())
  //             .andExpect(jsonPath("$.username").value("testuser"))
  //             .andExpect(jsonPath("$.password").value("testpass"));

  //     // Verify that the profile is loaded correctly
  //     Profile loadedProfile = remotePersistence.loadProfile("testuser", "testpass");
  //     assertTrue(loadedProfile != null && "testuser".equals(loadedProfile.getUsername()));
  // }

}
