// package ui;

// import java.io.IOException;
// import java.lang.reflect.Field;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.nio.file.Paths;

// import org.junit.jupiter.api.AfterEach;
// import static org.junit.jupiter.api.Assertions.assertEquals;
// import org.junit.jupiter.api.Test;
// import org.mockito.Mockito;
// import static org.testfx.api.FxAssert.verifyThat;
// import org.testfx.framework.junit5.ApplicationTest;
// import org.testfx.matcher.base.NodeMatchers;
// import org.testfx.util.WaitForAsyncUtils;

// import core.Profile;
// import core.UserToken;
// import javafx.application.Platform;
// import javafx.fxml.FXMLLoader;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Label;
// import javafx.scene.input.KeyCode;
// import javafx.stage.Stage;
// import json.JsonPlantTrackerPersistence;


// /**
//  * Test class for the ProfilePageController {@see ui.ProfilePageController}.
//  * This class uses the TestFX framework to simulate user interaction with 
//  * GUI elements and JUnit 5 to run the tests.
//  * 
//  * <li> @author Siri Skjørestad
//  * <li> @author Jessica Liu
// */
// public class ProfilePageTest extends ApplicationTest {
  
//   private ProfilePageController controller;
//   private Parent root;
//   JsonPlantTrackerPersistence setUpWorker;

//   /**
//    * Starts the application by loading the "ProfilePage.fxml" file and setting up the stage.
//    * This method is executed before each test.
//    *
//    * @param stage The JavaFX Stage used to set up the application scene.
//    * @throws IOException if an error occurs during the loading of the FXML file.
//   */
//   @Override
//   public void start(Stage stage) throws IOException {
//     Profile testP = new Profile("Test Name", 0, "testUsername", "1");
//     setUpWorker = new JsonPlantTrackerPersistence("testFile.json");
//       try {
//         setUpWorker.saveProfile(testP);
//         UserToken.setToken(setUpWorker.loadProfile("testUsername", "1").getToken());
//       } catch (Exception e) {
//         System.out.println("failed to set test user token");
//       }
    
//     FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("ProfilePage.fxml"));
//     ProfilePageController actualController = new ProfilePageController();
//     ProfilePageController mockController = Mockito.spy(actualController);
//     this.controller = mockController;

//     fxmlLoader.setControllerFactory(param -> {
//         if (param == ProfilePageController.class) {
//             return mockController;
//         }
//         return null;
//     });

//     Mockito.doAnswer(invocation -> {
//       Field storageWorkerField = ProfilePageController.class.getDeclaredField("storageWorker");
//       storageWorkerField.setAccessible(true);
//       JsonPlantTrackerPersistence mockStorageWorker = new JsonPlantTrackerPersistence("testFile.json");
//       storageWorkerField.set(mockController, mockStorageWorker);
//       return null;
//     }).when(mockController).loadStorageWorker();


//     Parent root = fxmlLoader.load();
//     stage.setScene(new Scene(root));
//     stage.show();
// }

//     /**
//      * {@link ProfilePageController#initialize()}
//      * Tests the initial view of the profile page when the app is launched.
//      * Verifies that profile button, my plants button and home button are visible.
//     */
//     @Test
//     public void testInitialize() {
//         verifyThat("#profilePicture", NodeMatchers.isVisible());
//         verifyThat("#myPlantsButton", NodeMatchers.isVisible());
//         verifyThat("#homeButton", NodeMatchers.isVisible());
//     }

//     @Test
//     public void testSave() throws IOException {
//       //test name
//       clickOn("#nameTextField").doubleClickOn("#nameTextField").write("!");
//       clickOn("#saveButton");
//       WaitForAsyncUtils.waitForFxEvents();
//       verifyThat("#errorLabel", (Label label) -> label.getText().equals("Invalid name"));
      
//       clickOn("#nameTextField").doubleClickOn("#nameTextField").write("Second Name");
//       Platform.runLater(() -> {
//         clickOn("#saveButton");
//       });
//       WaitForAsyncUtils.waitForFxEvents();
//       verifyThat("#nameLabel", (Label label) -> label.getText().equals("Second Name, 0"));


//       //test username
//       clickOn("#usernameField").doubleClickOn("#usernameField").write("username!");
//       Platform.runLater(() -> {
//         clickOn("#saveButton");
//       });

//       WaitForAsyncUtils.waitForFxEvents();
//       verifyThat("#errorLabel", (Label label) -> label.getText().equals("Username can only contain "
//                      + "letters, numbers, '-' and '_'"));
      

//       clickOn("#usernameField").doubleClickOn("#usernameField").write("newusername");
//       Platform.runLater(() -> {
//         clickOn("#saveButton");
//       });
//       WaitForAsyncUtils.waitForFxEvents();
//       assertEquals("newusername", setUpWorker.loadProfile(UserToken.getToken()).getUsername());


//       // test password
//       clickOn("#passwordField").doubleClickOn("#passwordField").press(KeyCode.BACK_SPACE);
//       clickOn("#saveButton");
//       WaitForAsyncUtils.waitForFxEvents();
//       verifyThat("#errorLabel", (Label label) -> label.getText().equals("Please enter password"));

      
//       clickOn("#passwordField").doubleClickOn("#passwordField").write("pass word");
//       clickOn("#saveButton");
//       WaitForAsyncUtils.waitForFxEvents();
//       verifyThat("#errorLabel", (Label label) -> label.getText().equals("Password cannot contain spaces"));


//       clickOn("#passwordField").doubleClickOn("#passwordField").write("newpassword");
//       clickOn("#saveButton");
//       WaitForAsyncUtils.waitForFxEvents();
//       assertEquals("newpassword", setUpWorker.loadProfile(UserToken.getToken()).getPassword());

      
//       //clickOn("#birthdayPicker").type(KeyCode.ENTER);
//     }


//   /**
//    * {@link ProfilePageController#switchToHome(javafx.event.ActionEvent)}
//    * Tests if correct labels and buttons are showing when the user
//    * switches to the home view by clicking the "Home" button.
//    *
//    * @throws IOException if an error occurs during scene switching.
//   */
//   @Test
//   public void switchToHomeTest() throws IOException {
//     Platform.runLater(() -> {
//       clickOn("#homeButton");
//     });
//     WaitForAsyncUtils.waitForFxEvents();
//     verifyThat("#greetingLabel", NodeMatchers.isVisible());
//   }
  
//   /**
//    * {@link ProfilePageController#switchToMyPlants(javafx.event.ActionEvent)}
//    * Tests if correct labels and buttons are showing when the user switches to the plants view by clicking the "My plants" button.
//    * 
//    * @throws IOException if an error occurs during scene switching.
//   */
//   @Test
//   public void switchToMyPlantsTest() throws IOException{
//     Platform.runLater(() -> {
//       clickOn("#myPlantsButton");
//     });
//     WaitForAsyncUtils.waitForFxEvents();
  
//     verifyThat("#plantNameLabel", NodeMatchers.isVisible());
//   }

//   @AfterEach
//   public void clearFile(){
//     try {
//       Path testFilePath = Paths.get(System.getProperty("user.home"), "testFile.json");
//       Files.deleteIfExists(testFilePath);
//     } catch (Exception e) {
//       System.out.println("failed to delete test file.");
//     }

//   }

//      // /**
//     //  * {@link ProfilePageController#switchToHome(javafx.event.ActionEvent)}
//     //  * Tests when switch to home fails
//     //  */
//     //   @Test
//     //   public void switchToHomeTestFail() throws IOException{
//     //     clickOn("#homeButton");

//     //     WaitForAsyncUtils.waitForFxEvents();
//     //      verifyThat("#greetingLabel", NodeMatchers.isVisible());
//     // }

// }
