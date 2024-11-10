// package json;

// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.mockito.ArgumentMatchers.any;
// import static org.mockito.ArgumentMatchers.anyString;
// import static org.mockito.ArgumentMatchers.eq;
// import static org.mockito.Mockito.times;
// import static org.mockito.Mockito.verify;
// import static org.mockito.Mockito.when;

// import java.io.IOException;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.mockito.InjectMocks;
// import org.mockito.Mock;
// import org.mockito.MockitoAnnotations;
// import org.springframework.http.HttpEntity;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.client.RestTemplate;

// import core.Profile;

// public class RemotePersistenceTest {

//   @Mock
//   private RestTemplate restTemplate;

//   @InjectMocks
//   private RemotePlantTrackerPersistence storage;

//   private Profile testP1;

//   //TODO: write Javadoc comment
//   @BeforeEach
//   public final void setUp() {
//       this.testP1 = new Profile("Test Name", 21, "testUsername", "testPassword");

//      MockitoAnnotations.openMocks(this);

//   }


//   @Test
//   void testSaveProfile() throws IOException {
//       // Mock the response from the server
//       ResponseEntity<String> responseEntity = new ResponseEntity<>(HttpStatus.OK);
//       when(restTemplate.postForEntity(anyString(), any(), eq(String.class))).thenReturn(responseEntity);

//       // Call the method under test
//       boolean result = storage.saveProfile(testP1);

//       // Verify that the correct HTTP request was made
//       assertTrue(result);
//       verify(restTemplate).postForEntity(eq("http://localhost:8080/api/profile/create"), any(), eq(String.class));
//   }
// }
