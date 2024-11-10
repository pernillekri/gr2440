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
//       this.testP1 = new Profile("testName", 21, "testUsername", "testPassword");

//      MockitoAnnotations.openMocks(this);
//
//   }

//   @Test
//   public void testSaveProfile() throws IOException {
//     when(restTemplate.postForEntity(anyString(), any(HttpEntity.class), eq(String.class)))
//         .thenReturn(new ResponseEntity<>(HttpStatus.CREATED));

//            boolean result = storage.saveProfile(testP1);

//         assertTrue(result);
//         verify(restTemplate, times(1)).postForEntity(anyString(), any(HttpEntity.class), eq(String.class));
//   }
// }
