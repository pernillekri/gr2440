// package ui;

// import java.io.IOException;
// import java.lang.reflect.Field;

// import org.junit.jupiter.api.Test;
// import org.mockito.Mockito;
// import static org.testfx.api.FxAssert.verifyThat;
// import org.testfx.framework.junit5.ApplicationTest;
// import org.testfx.matcher.base.NodeMatchers;
// import org.testfx.util.WaitForAsyncUtils;

// import core.Plant;
// import core.Profile;
// import core.UserToken;
// import javafx.fxml.FXMLLoader;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.Label;
// import javafx.stage.Stage;
// import json.JsonPlantTrackerPersistence;

// /**
//  * Test class for the PlantPageController {@see ui.PlantPageController}.
//  * This class uses the TestFX framework to simulate user interaction with
//  * GUI elements and JUnit 5 to run the tests.
//  * <li> @author Siri Skjørestad
//  * <li> @author Jessica Liu
// */
// public class PlantPageTest extends ApplicationTest {
  

//     private PlantPageController mockController;
//     private Parent root;
//     private JsonPlantTrackerPersistence testStorageWorker = new JsonPlantTrackerPersistence("testFile.json");

//     /**
//      * Starts the application by loading the "PlantPage.fxml" file and setting up the stage.
//      * This method is executed before each test.
//      *
//      * <li> @param stage The JavaFX Stage used to set up the application scene.
//      * <li> @throws IOException if an error occurs during the loading of the FXML file.
//     */
//     @Override
//     public void start(Stage stage) throws IOException {
//         Profile testProfile = new Profile("Test Name", 0, "testUsername", "1");
//         Plant testPlant = new Plant("Billy", "Monstera", 0);

//         try {
//             testProfile.addPlant(testPlant);
//             testStorageWorker.saveProfile(testProfile);
//             UserToken.setToken(testStorageWorker.loadProfile("testUsername", "1").getToken());
//         } catch (Exception e) {
//             System.out.println("failed to set test user token");
//         }

//         FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("PlantPage.fxml"));
//         PlantPageController actualController = new PlantPageController();
//         mockController = Mockito.spy(actualController);


//         Mockito.doAnswer(invocation -> {
//             Field storageWorkerField = PlantPageController.class.getDeclaredField("storageWorker");
//             storageWorkerField.setAccessible(true);
//             storageWorkerField.set(mockController, testStorageWorker);
//             return null;
//         }).when(mockController).loadStorageWorker();

//         fxmlLoader.setControllerFactory(param -> {
//             if (param == PlantPageController.class) {
//                 return mockController;
//             }
//             return null;
//         });

//         root = fxmlLoader.load();
//         stage.setScene(new Scene(root));
//         stage.show();
//     }

// //     /**
// //      * {@link PlantPageController#initialize()}
// //      * Tests the initial view of the plant page when the app is launched.
// //      * Verifies that profile button and home button are visible.
// //     */
// //     @Test
// //     public void testInitialize() {
// //         verifyThat("#profileButton", NodeMatchers.isVisible());
// //         verifyThat("#homeButton", NodeMatchers.isVisible());
// //     }


//     @Test
//     public void addPlantGraphics() {
//         verifyThat("#plantNameLabel", (Label label) -> label.getText()
//                                         .equals("Billy"));
//         verifyThat("#seeMoreButton", NodeMatchers.isVisible());
//     }

//     @Test
//     public void testSeeMore() {
//         clickOn("#seeMoreButton");
//         verifyThat("#plantNameLabel1", NodeMatchers.isVisible());
//         verifyThat("#daysLabel", NodeMatchers.isVisible());
//         verifyThat("#scientificNameLabel", NodeMatchers.isVisible());
//         verifyThat("#seeLessButton", NodeMatchers.isVisible());
//     }

//     /**
//      * {@link PlantPageController#switchToHome(javafx.event.ActionEvent)}
//      * Tests if correct labels and buttons are showing when the user switches
//      * to the home view by clicking the "Home" button.
//      *
//      *<li> @throws IOException if an error occurs during scene switching.
//     */
//     @Test
//     public void switchToHomeTest() throws IOException {
//         clickOn("#homeButton");
//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#greetingLabel", NodeMatchers.isVisible());
//     }

//     /**
//      * {@link PlantPageController#switchToProfile(javafx.event.ActionEvent)}
//      * Tests if correct labels and buttons are showing when the user switches
//      * to the profile view by clicking the "Profile" button.
//      *
//      * <li> @throws IOException if an error occurs during scene switching.
//     */
//     @Test
//     public void switchToProfile() throws IOException{
//         clickOn("#profileButton");
//         verifyThat("#usernameTextField", NodeMatchers.isVisible());
//         verifyThat("#usernameTextField", NodeMatchers.isVisible());
//     }


// }
