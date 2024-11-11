// package ui;

// import java.io.IOException;
// import java.lang.reflect.Field;
// import java.time.DayOfWeek;
// import java.time.LocalDate;

// import org.junit.jupiter.api.Test;
// import org.mockito.Mockito;
// import static org.testfx.api.FxAssert.verifyThat;
// import org.testfx.framework.junit5.ApplicationTest;
// import org.testfx.matcher.base.NodeMatchers;
// import org.testfx.util.WaitForAsyncUtils;

// import core.Plant;
// import core.Profile;
// import core.UserToken;
// import javafx.application.Platform;
// import javafx.fxml.FXMLLoader;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.stage.Stage;
// import json.JsonPlantTrackerPersistence;


// /**
//  * Test class for verifying the functionality of
//  * the HomePage Controller {@see ui.HomePageController}.
//  * This class uses the TestFX framework to simulate user
//  * interaction with GUI elements and JUnit 5 to run the tests.
//  *
//  * <li> @author Siri Skjørestad
//  * <li> @author Jessica Liu
// */
// public class HomePageTest extends ApplicationTest {

//     private Parent root;
//     private HomePageController mockController;
//     JsonPlantTrackerPersistence testStorageWorker = new JsonPlantTrackerPersistence("testFile.json");

//     //Simulate a profile used in the tests
//     private Profile profile = new Profile("Siri Skjørestad", 21, "siri", "hei123");

//     /**
//      * Initializes and sets up the scene/GUI for testing.
//      * This method is executed before each test.

//      * <li>@param stage The JavaFX Stage used to set up the GUI
//      * <li>@throws IOException if an error occurs while loading the FXML file
//     */
//     @Override
//     public void start(Stage stage) throws IOException {

//       FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("HomePage.fxml"));
//       HomePageController actualController = new HomePageController();
//       mockController = Mockito.spy(actualController);

//       Profile testProfile = new Profile("Test Name", 0, "testUsername", "1");
//       Plant testPlant = new Plant("Billy", "Monstera", 0);
      
//       LocalDate currentDate = LocalDate.now();
//       DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
//       String today = dayOfWeek.toString().substring(0, 1)
//                         + dayOfWeek.toString().substring(1).toLowerCase();
      
//       testPlant.addWateringDay(today);

//       testProfile.addPlant(testPlant);
      
//         try {
//           testStorageWorker.saveProfile(testProfile);
//           UserToken.setToken(testStorageWorker.loadProfile("testUsername", "1").getToken());
//         } catch (Exception e) {
//           System.out.println("failed to set test user token");
//         }

//         Mockito.doAnswer(invocation -> {
//           Field storageWorkerField = HomePageController.class.getDeclaredField("storageWorker");
//           storageWorkerField.setAccessible(true);
//           storageWorkerField.set(mockController, testStorageWorker);
//           return null;
//         }).when(mockController).loadStorageWorker();


//       fxmlLoader.setControllerFactory(param -> {
//           if (param == HomePageController.class) {
//               return mockController;
//           }
//           return null;
//       });

//       root = fxmlLoader.load();
//       stage.setScene(new Scene(root));
//       stage.show();
//   }

//     /**
//      * {@link HomePageController#initialize()}
//      * Tests that correct GUI elements are visible when the application starts.
//      * This method verifies that buttons for profile and my plants are visible.
//     */
//     @Test
//     public void testInitialize() {
//         verifyThat("#profileButton", NodeMatchers.isVisible());
//         verifyThat("#myPlantsButton", NodeMatchers.isVisible());
//     }

//     /**
//      * {@link HomePageController#switchToProfile()}
//      * Tests the switch to the profile.
//      * Simulates clicking on the "profile" button and verifies that the switch is successfull.
//      *
//      * <li> @throws IOException if an error occurs
//     */
//     @Test
//     public void switchToProfile() throws IOException {
//       Platform.runLater(() -> {
//         clickOn("#profileButton");
//       });

//           WaitForAsyncUtils.waitForFxEvents();

//           //Change the button to a more specific one when possible
//           verifyThat("#saveButton", NodeMatchers.isVisible());
//     }
//     /**
//      * {@link HomePageController#switchToMyPlants()}
//      * Tests the switch to my plants.
//      * Simulates clicking on the "myPlants" button and verifies that the switch is successfull.
//      *
//      * <li> @throws IOException if an error occurs
//     */
//     @Test
//     public void switchToMyPlantsTest() throws IOException {
//         Platform.runLater(() -> {
//         clickOn("#myPlantsButton");
//     });
//         WaitForAsyncUtils.waitForFxEvents();

//         //Change the button to a more specific one when possible
//         verifyThat("#myPlantsTitle", NodeMatchers.isVisible());
//     }
// }
