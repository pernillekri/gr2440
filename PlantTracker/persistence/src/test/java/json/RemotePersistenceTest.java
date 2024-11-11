// package json;

// import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
// import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// import core.Profile;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.mockito.MockitoAnnotations;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
// import org.springframework.http.MediaType;
// import org.springframework.test.web.servlet.MockMvc;
// import restapi.RestApiController;

// @WebMvcTest(controllers = RestApiController.class)
// class RemotePersistenceTest {

//     @Autowired
//     private MockMvc mockMvc;

//     private RemotePlantTrackerPersistence remotePersistence;

//     @BeforeEach
//     void setUp() {
//         MockitoAnnotations.openMocks(this);
//         remotePersistence = new RemotePlantTrackerPersistence();
//     }

//     @Test
//     void testSaveProfile() throws Exception {
//         // JSON-streng for profildata
//         String profileDataJson = """
//         {
//             "name": "Test User",
//             "age": 25,
//             "username": "testuser",
//             "password": "testpass",
//             "token": "testtoken"
//         }
//         """;

//         // Mocker /api/profile/create endepunktet til å returnere en Created status
//         mockMvc.perform(post("/api/profile/create")
//                 .contentType(MediaType.APPLICATION_JSON)
//                 .content(profileDataJson))
//                 .andExpect(status().isCreated());

//         // Lager en Profile-instans og sender den til saveProfile-metoden
//         Profile profile = new Profile("Test User", 25, "testuser", "testpass");
//         profile.setToken("testtoken");

//         // Utfør lagring av profilen ved å kalle remotePersistence.saveProfile
//         boolean result = remotePersistence.saveProfile(profile);
//         assert result;  // Forvent at profilen blir lagret (true)
//     }

//     @Test
//     void testLoadProfile() throws Exception {
//         // JSON-streng for profildata
//         String profileDataJson = """
//         {
//             "name": "Test User",
//             "age": 25,
//             "username": "testuser",
//             "password": "testpass",
//             "token": "testtoken"
//         }
//         """;

//         // Mocker /api/profile/getProfile til å returnere profildataene for GET-kall
//         mockMvc.perform(get("/api/profile/getProfile")
//                 .param("username", "testuser")
//                 .param("password", "testpass")
//                 .contentType(MediaType.APPLICATION_JSON)
//                 .content(profileDataJson))
//                 .andExpect(status().isOk())
//                 .andExpect(jsonPath("$.username").value("testuser"))
//                 .andExpect(jsonPath("$.password").value("testpass"));

//         // Utfør kallet til loadProfile
//         Profile profile = remotePersistence.loadProfile("testuser", "testpass");
//         assert profile != null;
//         assert "testuser".equals(profile.getUsername());
//         assert "testpass".equals(profile.getPassword());
//     }
// }
