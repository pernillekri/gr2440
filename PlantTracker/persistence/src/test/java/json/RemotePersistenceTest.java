// package json;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertFalse;
// import static org.junit.jupiter.api.Assertions.assertNotNull;
// import static org.junit.jupiter.api.Assertions.assertNull;
// import static org.junit.jupiter.api.Assertions.assertThrows;
// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.mockito.ArgumentMatchers.any;
// import static org.mockito.ArgumentMatchers.anyString;
// import static org.mockito.ArgumentMatchers.eq;
// import static org.mockito.Mockito.mock;
// import static org.mockito.Mockito.verify;
// import static org.mockito.Mockito.when;

// import java.io.IOException;
// import java.util.ArrayList;
// import java.util.HashMap;
// import java.util.Map;

// import core.Plant;
// import core.Profile;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.mockito.InjectMocks;
// import org.mockito.Mock;
// import org.mockito.MockitoAnnotations;
// import org.springframework.http.HttpEntity;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.HttpMethod;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.client.RestTemplate;

// class RemotePersistenceTest {

//     @Mock
//     private RestTemplate restTemplate;

//     @InjectMocks
//     private RemotePlantTrackerPersistence persistence;

//     private Profile testP1;
//     private Profile testP2;
//     private Plant plant;

//     /**
//      * Sets up the test environment before each test method.
//      * Initializes the test profile and plant instances.
//      */
//     @BeforeEach
//     void setUp() {
//         MockitoAnnotations.openMocks(this);
//         this.testP1 = new Profile("Test Person", 20, "doubleOSeven", "topSecret");
//         this.testP2 = new Profile("Ola Nordmann", 20, "testUsername", "testPassword");
//         this.plant = new Plant("Rosaline", "Rose", 2);
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#saveProfile(Profile)} method.
//      * Verifies the successful saving of a profile and handles invalid profile
//      * inputs.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testSaveProfile() throws IOException {
//         // Arranging
//         Map<String, Object> profileData = new HashMap<>();
//         profileData.put("name", testP1.getFullName());
//         profileData.put("age", testP1.getAge());
//         profileData.put("username", testP1.getUsername());
//         profileData.put("password", testP1.getPassword());
//         profileData.put("token", testP1.getToken());

//         when(restTemplate.postForEntity(eq("http://localhost:8080/api/profile/create"),
//                 any(HttpEntity.class), eq(String.class)))
//                 .thenReturn(new ResponseEntity<>("Profile created", HttpStatus.OK));

//         boolean result = persistence.saveProfile(testP1);
//         assertTrue(result);

//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.saveProfile(null);
//         });
//         assertEquals("Profile can not be null", e1.getMessage());

//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#loadAllProfiles()} method.
//      * Verifies that all profiles can be loaded and checks that correct profile data
//      * is returned.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testLoadAllProfiles() throws IOException {
//         Profile[] mockProfiles = { testP1 };
//         ResponseEntity<Profile[]> responseEntity = mock(ResponseEntity.class);
//         when(responseEntity.getBody()).thenReturn(mockProfiles);
//         when(restTemplate.getForEntity("http://localhost:8080/api/profile/loadAll", Profile[].class))
//                 .thenReturn(responseEntity);

//         ArrayList<Profile> profiles = persistence.loadAllProfiles();

//         assertEquals(1, profiles.size());
//         assertEquals("Test Person", profiles.get(0).getFullName());
//         verify(restTemplate).getForEntity("http://localhost:8080/api/profile/loadAll", Profile[].class);
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#loadProfile(String, String)}
//      * method.
//      * Verifies the loading of a profile by username and password and handles
//      * invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testLoadProfileByUsernameAndPassword() throws IOException {
//         Profile mockProfile = testP1;
//         ResponseEntity<Profile> responseEntity = mock(ResponseEntity.class);
//         when(responseEntity.getBody()).thenReturn(mockProfile);
//         when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), any(HttpEntity.class), eq(Profile.class)))
//                 .thenReturn(responseEntity);

//         Profile profile = persistence.loadProfile("doubleOSeven", "topSecret");
//         assertNotNull(profile);

//         assertEquals("Test Person", profile.getFullName());
//         verify(restTemplate)
//                 .exchange(eq("http://localhost:8080/api/profile/getProfile?username=doubleOSeven&password=topSecret"),
//                         eq(HttpMethod.GET), any(HttpEntity.class), eq(Profile.class));

//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.loadProfile(null, null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#loadProfile(String)} method.
//      * Verifies that a profile can be loaded using a profile token and handles
//      * invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testLoadProfilebyToken() throws IOException {
//         String token = "sampleToken";
//         Profile expectedProfile = new Profile();
//         when(restTemplate.getForEntity("http://localhost:8080/api/profile/" + token, Profile.class))
//                 .thenReturn(ResponseEntity.ok(expectedProfile));

//         Profile result = persistence.loadProfile(token);
//         assertEquals(expectedProfile, result);

//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.loadProfile(null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#profileExists(String)} method.
//      * Verifies that the existence of a profile can be checked and handles invalid
//      * input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testProfileExists() throws IOException {
//         ResponseEntity<Boolean> responseEntity = mock(ResponseEntity.class);
//         when(responseEntity.getBody()).thenReturn(true);
//         when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), eq(null), eq(Boolean.class)))
//                 .thenReturn(responseEntity);

//         boolean exists = persistence.profileExists("doubleOSeven");

//         assertTrue(exists);
//         verify(restTemplate).exchange(eq("http://localhost:8080/api/profileExist/doubleOSeven"),
//                 eq(HttpMethod.GET), eq(null), eq(Boolean.class));

//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.profileExists(null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#savePlantToProfile(Plant, String)} method.
//      * Verifies that a plant can be saved to a profile and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testSavePlantToProfile() throws IOException {
//         String plantToken = plant.getToken();
//         String profileToken = testP1.getToken();

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("plantName", plant.getName());
//         requestData.put("plantType", plant.getType());
//         requestData.put("plantAge", plant.getAge());
//         requestData.put("plantToken", plant.getToken());
//         requestData.put("userToken", profileToken);
//         if (plant.getWateringDays().size() != 0) {
//             requestData.put("plantWateringDays", plant.getWateringDays());
//           } else {
//             requestData.put("plantWateringDays", new ArrayList<String>());
//           }

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);
//         HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestData, headers);

//         ResponseEntity<Boolean> responseEntity = mock(ResponseEntity.class);
//         when(responseEntity.getBody()).thenReturn(true);
//         when(restTemplate.postForEntity("http://localhost:8080/api/plant/add", entity, Boolean.class))
//                 .thenReturn(responseEntity);

//         boolean result = persistence.savePlantToProfile(plant, profileToken);

//         assertTrue(result);
//         verify(restTemplate).postForEntity(eq("http://localhost:8080/api/plant/add"), eq(entity), eq(Boolean.class));

//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.savePlantToProfile(null, null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());
//     }

//      /**
//      * Tests the {@link RemotePlantTrackerPersistence#changeProfileName(Profile, String)} method.
//      * Verifies that the name of a {@link Profile} can be edited and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testChangeProfileName() throws IOException {
//         Profile mockProfile = testP1;
//         String newName = "Different Name";

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("profileToken", mockProfile.getToken());
//         requestData.put("newName", newName);

//         // Mock success case
//         when(restTemplate.postForEntity("http://localhost:8080/api/profile/change/name",
//                 new HttpEntity<>(requestData, headers), Boolean.class))
//                 .thenReturn(ResponseEntity.ok(true));

//         boolean result = persistence.changeProfileName(mockProfile, newName);
//         assertTrue(result);

//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.changeProfileName(null, null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());

//         Profile mockProfile2 = testP2;
//         requestData.put("profileToken", mockProfile2.getToken());
//         requestData.put("newName", newName);

//         when(restTemplate.postForEntity(eq("http://localhost:8080/api/profile/change/name"),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         boolean result2 = persistence.changeProfileName(mockProfile2, newName);
//         assertFalse(result2);
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#changeProfileAge(Profile, int)} method.
//      * Verifies that the age of a {@link Profile} can be edited and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testChangeProfileAge() throws IOException {

//         Profile mockProfile = testP1;
//         int newAge = 25;

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("profileToken", mockProfile.getToken());
//         requestData.put("newAge", newAge);

//         // Mock success
//         when(restTemplate.postForEntity("http://localhost:8080/api/profile/change/age",
//                 new HttpEntity<>(requestData, headers), Boolean.class))
//                 .thenReturn(ResponseEntity.ok(true));
//         boolean result = persistence.changeProfileAge(mockProfile, newAge);
//         assertTrue(result);

//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.changeProfileAge(null, 0);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());

//         // Mock failure
//         Profile mockProfile2 = testP2;
//         requestData.put("profileToken", mockProfile2.getToken());
//         requestData.put("newAge", newAge);

//         when(restTemplate.postForEntity(eq("http://localhost:8080/api/profile/change/age"),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         boolean result2 = persistence.changeProfileAge(mockProfile2, newAge);
//         assertFalse(result2);
//     }

//      /**
//      * Tests the {@link RemotePlantTrackerPersistence#changeProfileUsername(Profile, String)} method.
//      * Verifies that the username of a {@link Profile} can be edited and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testChangeProfileUsername() throws IOException {
//         Profile mockProfile = testP1;
//         String newUsername = "newUsername";

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("profileToken", mockProfile.getToken());
//         requestData.put("newUsername", newUsername);

//         // Mock success
//         when(restTemplate.postForEntity("http://localhost:8080/api/profile/change/username",
//                 new HttpEntity<>(requestData, headers), Boolean.class))
//                 .thenReturn(ResponseEntity.ok(true));

//         boolean result = persistence.changeProfileUsername(mockProfile, newUsername);
//         assertTrue(result);

//         // Test invalid input
//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.changeProfileUsername(null, null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());

//         // Mock failure case
//         Profile mockProfile2 = testP2;
//         requestData.put("profileToken", mockProfile2.getToken());
//         requestData.put("newUsername", newUsername);

//         when(restTemplate.postForEntity(eq("http://localhost:8080/api/profile/change/username"),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         boolean result2 = persistence.changeProfileUsername(mockProfile2, newUsername);
//         assertFalse(result2);
//     }

//      /**
//      * Tests the {@link RemotePlantTrackerPersistence#changeProfilePassword(Profile, String)} method.
//      * Verifies that the password of a {@link Profile} can be edited and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testChangeProfilePassword() throws IOException {
//         Profile mockProfile = testP1;
//         String newPassword = "newPassword";

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("profileToken", mockProfile.getToken());
//         requestData.put("newPassword", newPassword);

//         // Mock success
//         when(restTemplate.postForEntity("http://localhost:8080/api/profile/change/password",
//                 new HttpEntity<>(requestData, headers), Boolean.class))
//                 .thenReturn(ResponseEntity.ok(true));

//         boolean result = persistence.changeProfilePassword(mockProfile, newPassword);
//         assertTrue(result);

//         // Test invalid input
//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.changeProfilePassword(null, null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());

//         // Mock failure
//         Profile mockProfile2 = testP2;
//         requestData.put("profileToken", mockProfile2.getToken());
//         requestData.put("newPassword", newPassword);

//         when(restTemplate.postForEntity(eq("http://localhost:8080/api/profile/change/password"),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         boolean result2 = persistence.changeProfilePassword(mockProfile2, newPassword);
//         assertFalse(result2);
//     }

//      /**
//      * Tests the {@link RemotePlantTrackerPersistence#changePlantName(Profile, Plant, String)} method.
//      * Verifies that the name of a {@link Plant} in the database can be edited and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testChangePlantName() throws IOException {
//         Profile mockProfile = testP1;
//         Plant mockPlant = plant;
//         String newName = "NewName";

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("profileToken", mockProfile.getToken());
//         requestData.put("plantToken", mockPlant.getToken());
//         requestData.put("newName", newName);

//         // Mock success
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/change/name"), eq(HttpMethod.PUT),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok(true));

//         boolean result = persistence.changePlantName(mockProfile, mockPlant, newName);
//         assertTrue(result);

//         // Test invalid input
//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.changePlantName(null, null, null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());

//         // Mock failure
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/change/name"), eq(HttpMethod.PUT),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         boolean result2 = persistence.changePlantName(mockProfile, mockPlant, newName);
//         assertFalse(result2);
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#changePlantAge(Profile, Plant, int)} method.
//      * Verifies that the age of a {@link Plant} in the database can be edited and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testChangePlantAge() throws IOException {
//         Profile mockProfile = testP1;
//         Plant mockPlant = plant;
//         int newAge = 5;

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("profileToken", mockProfile.getToken());
//         requestData.put("plantToken", mockPlant.getToken());
//         requestData.put("newAge", newAge);

//         // Mock success
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/change/age"), eq(HttpMethod.PUT),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok(true));

//         boolean result = persistence.changePlantAge(mockProfile, mockPlant, newAge);
//         assertTrue(result);

//         // Test invalid input
//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.changePlantAge(null, null, -1);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());

//         // Mock failure
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/change/age"), eq(HttpMethod.PUT),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         boolean result2 = persistence.changePlantAge(mockProfile, mockPlant, newAge);
//         assertFalse(result2);
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#deletePlantFromProfile(Profile, Plant)} method.
//      * Verifies that a {@link Plant} object can be removed from the database, and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testDeletePlantFromProfile() throws IOException {

//         Profile mockProfile = testP1;
//         Plant mockPlant = plant;

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("profileToken", mockProfile.getToken());
//         requestData.put("plantToken", mockPlant.getToken());

//         // Mock success
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/delete"), eq(HttpMethod.DELETE),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok(true));

//         boolean result = persistence.deletePlantFromProfile(mockProfile, mockPlant);
//         assertTrue(result);

//         // Test invalid input
//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.deletePlantFromProfile(null, null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());

//         // Mock failure case
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/delete"), eq(HttpMethod.DELETE),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         boolean result2 = persistence.deletePlantFromProfile(mockProfile, mockPlant);
//         assertFalse(result2);
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#addDayToPlant(Profile, Plant, String)} method.
//      * Verifies that the day can be added to a {@link Plant} object in the database, and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testAddDayToPlant() throws IOException {
//         Profile mockProfile = testP1;
//         Plant mockPlant = plant;
//         String dayToAdd = "Wednesday";

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("profileToken", mockProfile.getToken());
//         requestData.put("plantToken", mockPlant.getToken());
//         requestData.put("day", dayToAdd);

//         // Mock success
//         when(restTemplate.postForEntity(eq("http://localhost:8080/api/plant/add/day"),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok(true));

//         boolean result = persistence.addDayToPlant(mockProfile, mockPlant, dayToAdd);
//         assertTrue(result);

//         // Test invalid input
//         IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.addDayToPlant(null, null, null);
//         });
//         assertEquals("Input data can not be null", e2.getMessage());

//         // Mock failure
//         when(restTemplate.postForEntity(eq("http://localhost:8080/api/plant/add/day"),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         boolean result2 = persistence.addDayToPlant(mockProfile, mockPlant, dayToAdd);
//         assertFalse(result2);
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#removeDayFromPlant(Profile, Plant, String)} method.
//      * Verifies that the day can be removed from a {@link Plant} object in the database, and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testRemoveDayFromPlant() throws IOException {
//         Profile mockProfile = testP1;
//         Plant mockPlant = plant;
//         String dayToRemove = "Monday";

//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);

//         Map<String, Object> requestData = new HashMap<>();
//         requestData.put("profileToken", mockProfile.getToken());
//         requestData.put("plantToken", mockPlant.getToken());
//         requestData.put("day", dayToRemove);

//         // Mock success
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/remove/day"), eq(HttpMethod.DELETE),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok(true));

//         boolean result = persistence.removeDayFromPlant(mockProfile, mockPlant, dayToRemove);
//         assertTrue(result);

//         // Test invalid input
//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.removeDayFromPlant(null, null, null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());

//         // Mock failure
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/remove/day"), eq(HttpMethod.DELETE),
//                 eq(new HttpEntity<>(requestData, headers)), eq(Boolean.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         boolean result2 = persistence.removeDayFromPlant(mockProfile, mockPlant, dayToRemove);
//         assertFalse(result2);
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#loadPlant(String, String)} method.
//      * Verifies that the {@link Plant} object can be load from the database, and handles invalid input.
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testLoadPlant() throws IOException {
//         String profileToken = testP1.getToken();
//         String plantToken = plant.getToken();

//         HttpHeaders headers = new HttpHeaders();
//         headers.set("Content-Type", "application/json");

//         String requestBody = String.format("{\"profileToken\":%s, {\"plantToken\":%s}", profileToken, plantToken);
//         HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

//         Plant mockPlant = plant;

//         // Mock success
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/load/{token}"),
//                 eq(HttpMethod.GET), eq(entity), eq(Plant.class)))
//                 .thenReturn(ResponseEntity.ok(mockPlant));

//         Plant result = persistence.loadPlant(profileToken, plantToken);
//         assertNotNull(result);
//         assertEquals(mockPlant, result);

//         // Test invalid input
//         IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//             persistence.loadPlant(null, null);
//         });
//         assertEquals("Input data can not be null", e1.getMessage());

//         // Mock failure case
//         when(restTemplate.exchange(eq("http://localhost:8080/api/plant/load/{token}"),
//                 eq(HttpMethod.GET), eq(entity), eq(Plant.class)))
//                 .thenReturn(ResponseEntity.ok().body(null));

//         Plant result2 = persistence.loadPlant(profileToken, plantToken);
//         assertNull(result2);
//     }

//     /**
//      * Tests the {@link RemotePlantTrackerPersistence#RemotePlantTrackerPersistence()} constructur.
//      * Verifies that the constructur sets a new {@link RestTemplate} to a ne instance of
//      * {@link RemotePlantTrackerPersistence}
//      *
//      * @throws IOException if an error occurs during HTTP request.
//      */
//     @Test
//     public void testConstructorInitializesRestTemplate() {
//         RemotePlantTrackerPersistence persistence = new RemotePlantTrackerPersistence();
//         assertNotNull(persistence.getRestTemplate());
//         assertTrue(persistence.getRestTemplate() instanceof RestTemplate);
//     }

// }
