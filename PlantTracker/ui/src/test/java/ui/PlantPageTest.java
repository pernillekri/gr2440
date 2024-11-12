// package ui;
// package ui;

// import java.io.IOException;
// import java.lang.reflect.Field;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.nio.file.Paths;
// import java.io.IOException;
// import java.lang.reflect.Field;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.nio.file.Paths;

// import org.junit.jupiter.api.AfterEach;
// import org.junit.jupiter.api.Test;
// import org.mockito.Mockito;
// import static org.testfx.api.FxAssert.verifyThat;
// import org.testfx.framework.junit5.ApplicationTest;
// import org.testfx.matcher.base.NodeMatchers;
// import org.testfx.util.WaitForAsyncUtils;
// import org.junit.jupiter.api.AfterEach;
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
// import javafx.scene.control.CheckMenuItem;
// import javafx.scene.control.Label;
// import javafx.scene.control.MenuButton;
// import javafx.stage.Stage;
// import json.JsonPlantTrackerPersistence;
// import core.Plant;
// import core.Profile;
// import core.UserToken;
// import javafx.application.Platform;
// import javafx.fxml.FXMLLoader;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.CheckMenuItem;
// import javafx.scene.control.Label;
// import javafx.scene.control.MenuButton;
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
//     private JsonPlantTrackerPersistence testStorageWorker;
//     private PlantPageController mockController;
//     private Parent root;
//     private JsonPlantTrackerPersistence testStorageWorker;

//     /**
//      * Sets up the test environment by creating a test profile and plant, configuring a mocked
//      * instance of {@link PlantPageController}, and initializing the {@link JsonPlantTrackerPersistence}
//      * object for testing.
//      *
//      * @throws NoSuchFieldException if the field cannot be found.
//      * @throws IllegalAccessException if there is an error accessing the field.
//      * @throws IOException if there is an error saving the test profile.
//      */
//     public void setup() throws NoSuchFieldException, IllegalAccessException, IOException {
//       Profile testProfile = new Profile("Test Name", 30, "testUsername", "1");
//       Plant testPlant = new Plant("Billy", "Monstera", 0);
//       testStorageWorker = new JsonPlantTrackerPersistence("testFile.json");
//     /**
//      * Sets up the test environment by creating a test profile and plant, configuring a mocked
//      * instance of {@link PlantPageController}, and initializing the {@link JsonPlantTrackerPersistence}
//      * object for testing.
//      *
//      * @throws NoSuchFieldException if the field cannot be found.
//      * @throws IllegalAccessException if there is an error accessing the field.
//      * @throws IOException if there is an error saving the test profile.
//      */
//     public void setup() throws NoSuchFieldException, IllegalAccessException, IOException {
//       Profile testProfile = new Profile("Test Name", 30, "testUsername", "1");
//       Plant testPlant = new Plant("Billy", "Monstera", 0);
//       testStorageWorker = new JsonPlantTrackerPersistence("testFile.json");

//       try {
//           testProfile.addPlant(testPlant);
//           testStorageWorker.saveProfile(testProfile);
//           UserToken.setToken(testStorageWorker.loadProfile("testUsername", "1").getToken());
//       } catch (Exception e) {
//           System.out.println("Failed to set test user token");
//       }
//       try {
//           testProfile.addPlant(testPlant);
//           testStorageWorker.saveProfile(testProfile);
//           UserToken.setToken(testStorageWorker.loadProfile("testUsername", "1").getToken());
//       } catch (Exception e) {
//           System.out.println("Failed to set test user token");
//       }

//       PlantPageController actualController = new PlantPageController();
//       mockController = Mockito.spy(actualController);
//       PlantPageController actualController = new PlantPageController();
//       mockController = Mockito.spy(actualController);

//       Mockito.doAnswer(invocation -> {
//           Field storageWorkerField = PlantPageController.class.getDeclaredField("storageWorker");
//           storageWorkerField.setAccessible(true);
//           storageWorkerField.set(mockController, testStorageWorker);
//           return null;
//       }).when(mockController).loadStorageWorker();
//     }
//       Mockito.doAnswer(invocation -> {
//           Field storageWorkerField = PlantPageController.class.getDeclaredField("storageWorker");
//           storageWorkerField.setAccessible(true);
//           storageWorkerField.set(mockController, testStorageWorker);
//           return null;
//       }).when(mockController).loadStorageWorker();
//     }

//     /**
//     * Starts the application by loading the "PlantPage.fxml" file and setting up the stage.
//     * This method is executed before each test.
//     *
//     * @param stage The JavaFX Stage used to set up the application scene.
//     * @throws IOException if an error occurs during the loading of the FXML file.
//     * @throws IllegalAccessException if there is an error setting the field value.
//     * @throws NoSuchFieldException if the field cannot be found.
//     */
//     @Override
//     public void start(Stage stage) throws IOException, NoSuchFieldException, IllegalAccessException {
//       setup();

//       FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("PlantPage.fxml"));
//       fxmlLoader.setControllerFactory(param -> {
//           if (param == PlantPageController.class) {
//               return mockController;
//           }
//           return null;
//       });

//       root = fxmlLoader.load();
//       stage.setScene(new Scene(root));
//       stage.show();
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

//     * Starts the application by loading the "PlantPage.fxml" file and setting up the stage.
//     * This method is executed before each test.
//     *
//     * @param stage The JavaFX Stage used to set up the application scene.
//     * @throws IOException if an error occurs during the loading of the FXML file.
//     * @throws IllegalAccessException if there is an error setting the field value.
//     * @throws NoSuchFieldException if the field cannot be found.
//     */
//     @Override
//     public void start(Stage stage) throws IOException, NoSuchFieldException, IllegalAccessException {
//       setup();

//       FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("PlantPage.fxml"));
//       fxmlLoader.setControllerFactory(param -> {
//           if (param == PlantPageController.class) {
//               return mockController;
//           }
//           return null;
//       });

//       root = fxmlLoader.load();
//       stage.setScene(new Scene(root));
//       stage.show();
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
//     public void testAddPlantGraphics() {
//         verifyThat("#listObject", NodeMatchers.isVisible());
//         verifyThat("#plantNameLabel1", (Label label) -> label.getText().equals("Billy"));
//         verifyThat("#seeMoreButton", NodeMatchers.isVisible());
//     }
//     public void testAddPlantGraphics() {
//         verifyThat("#listObject", NodeMatchers.isVisible());
//         verifyThat("#plantNameLabel1", (Label label) -> label.getText().equals("Billy"));
//         verifyThat("#seeMoreButton", NodeMatchers.isVisible());
//     }

//     @Test
//     public void testSeeMore() {
//         clickOn("#seeMoreButton");
//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#plantNameLabel1", NodeMatchers.isVisible());
//         verifyThat("#daysLabel", NodeMatchers.isVisible());
//         verifyThat("#scientificNameLabel", NodeMatchers.isVisible());
//         verifyThat("#seeLessButton", NodeMatchers.isVisible());
//         verifyThat("#editButton", NodeMatchers.isVisible());
//     }
//     @Test
//     public void testSeeMore() {
//         clickOn("#seeMoreButton");
//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#plantNameLabel1", NodeMatchers.isVisible());
//         verifyThat("#daysLabel", NodeMatchers.isVisible());
//         verifyThat("#scientificNameLabel", NodeMatchers.isVisible());
//         verifyThat("#seeLessButton", NodeMatchers.isVisible());
//         verifyThat("#editButton", NodeMatchers.isVisible());
//     }

//     @Test
//     public void testSeeLess() {
//         clickOn("#seeMoreButton");
//         clickOn("#seeLessButton");
//         WaitForAsyncUtils.waitForFxEvents();
//     @Test
//     public void testSeeLess() {
//         clickOn("#seeMoreButton");
//         clickOn("#seeLessButton");
//         WaitForAsyncUtils.waitForFxEvents();

//         verifyThat("#daysLabel", NodeMatchers.isInvisible());
//         verifyThat("#scientificNameLabel", NodeMatchers.isInvisible());
//         verifyThat("#seeLessButton", NodeMatchers.isInvisible());
//         verifyThat("#editButton", NodeMatchers.isInvisible());
//     }
//         verifyThat("#daysLabel", NodeMatchers.isInvisible());
//         verifyThat("#scientificNameLabel", NodeMatchers.isInvisible());
//         verifyThat("#seeLessButton", NodeMatchers.isInvisible());
//         verifyThat("#editButton", NodeMatchers.isInvisible());
//     }


//     @Test
//     public void testHandleCancel2() {
//         clickOn("#seeMoreButton");
//         clickOn("#editButton");
//         verifyThat("#cancelButton2", NodeMatchers.isVisible());
//         clickOn("#cancelButton2");
//         WaitForAsyncUtils.waitForFxEvents();
//     @Test
//     public void testHandleCancel2() {
//         clickOn("#seeMoreButton");
//         clickOn("#editButton");
//         verifyThat("#cancelButton2", NodeMatchers.isVisible());
//         clickOn("#cancelButton2");
//         WaitForAsyncUtils.waitForFxEvents();

//         verifyThat("#cancelButton2", NodeMatchers.isInvisible());
//         verifyThat("#daysLabel", NodeMatchers.isVisible());
//         verifyThat("#scientificNameLabel", NodeMatchers.isVisible());
//         verifyThat("#seeLessButton", NodeMatchers.isVisible());
//         verifyThat("#editButton", NodeMatchers.isVisible());
//     }
//         verifyThat("#cancelButton2", NodeMatchers.isInvisible());
//         verifyThat("#daysLabel", NodeMatchers.isVisible());
//         verifyThat("#scientificNameLabel", NodeMatchers.isVisible());
//         verifyThat("#seeLessButton", NodeMatchers.isVisible());
//         verifyThat("#editButton", NodeMatchers.isVisible());
//     }


//     @Test
//     public void testEdit() {
//         clickOn("#seeMoreButton");
//         clickOn("#editButton");
//         verifyThat("#changeNameField", NodeMatchers.isVisible());
//         verifyThat("#changeAgeField", NodeMatchers.isVisible());
//         verifyThat("#deleteButton", NodeMatchers.isVisible());
//         verifyThat("#cancelButton2", NodeMatchers.isVisible());
//     @Test
//     public void testEdit() {
//         clickOn("#seeMoreButton");
//         clickOn("#editButton");
//         verifyThat("#changeNameField", NodeMatchers.isVisible());
//         verifyThat("#changeAgeField", NodeMatchers.isVisible());
//         verifyThat("#deleteButton", NodeMatchers.isVisible());
//         verifyThat("#cancelButton2", NodeMatchers.isVisible());

//         clickOn("#changeAgeField").doubleClickOn("#changeAgeField").write("3");
//         clickOn("#changeNameField").doubleClickOn("#changeNameField").write("Bobby");
//         clickOn("#changeAgeField").doubleClickOn("#changeAgeField").write("3");
//         clickOn("#changeNameField").doubleClickOn("#changeNameField").write("Bobby");

//         clickOn("#saveChangesButton");
//         verifyThat("#plantNameLabel1", (Label label) -> label.getText().equals("Bobby"));
//         verifyThat("#plantAgeLabel", (Label label) -> label.getText().equals("3"));
//         clickOn("#seeLessButton");
//     }
//         clickOn("#saveChangesButton");
//         verifyThat("#plantNameLabel1", (Label label) -> label.getText().equals("Bobby"));
//         verifyThat("#plantAgeLabel", (Label label) -> label.getText().equals("3"));
//         clickOn("#seeLessButton");
//     }

//     @Test
//     public void testHandleAddPlant() {
//         clickOn("#addPlantButton");
//         verifyThat("#newNameField", NodeMatchers.isVisible());
//         verifyThat("#speciesNameField", NodeMatchers.isVisible());
//         verifyThat("#newAgeField", NodeMatchers.isVisible());
//     }
//     @Test
//     public void testHandleAddPlant() {
//         clickOn("#addPlantButton");
//         verifyThat("#newNameField", NodeMatchers.isVisible());
//         verifyThat("#speciesNameField", NodeMatchers.isVisible());
//         verifyThat("#newAgeField", NodeMatchers.isVisible());
//     }


//     @Test
//     public void testHandleSavePlantSuccess() {
//         interact(() -> {
//             moveTo("#addPlantButton").moveBy(5, 0).clickOn();
//         });
//         clickOn("#newNameField").write("NewPlant");
//         clickOn("#speciesNameField").write("NewSpecies");
//         clickOn("#newAgeField").write("3");
//     @Test
//     public void testHandleSavePlantSuccess() {
//         interact(() -> {
//             moveTo("#addPlantButton").moveBy(5, 0).clickOn();
//         });
//         clickOn("#newNameField").write("NewPlant");
//         clickOn("#speciesNameField").write("NewSpecies");
//         clickOn("#newAgeField").write("3");

//         MenuButton menu = lookup("#daysDropdownMenu").query();
//         CheckMenuItem item = (CheckMenuItem) menu.getItems().get(0);
//         interact(() -> item.setSelected(true));
//         MenuButton menu = lookup("#daysDropdownMenu").query();
//         CheckMenuItem item = (CheckMenuItem) menu.getItems().get(0);
//         interact(() -> item.setSelected(true));

//         clickOn("#savePlantButton");
//         clickOn("#savePlantButton");

//         verifyThat("#NewPlantName", (Label label) -> label.getText().equals("NewPlant"));
//         verifyThat("#NewPlantInfo", (Label label) -> label.getText().equals("NewSpecies"));
//         verifyThat("#NewPlantName", (Label label) -> label.getText().equals("NewPlant"));
//         verifyThat("#NewPlantInfo", (Label label) -> label.getText().equals("NewSpecies"));

//         clickOn("#seeMoreButton");
//         clickOn("#deleteButton");
//     }
//         clickOn("#seeMoreButton");
//         clickOn("#deleteButton");
//     }

//     @Test
//     public void testHandleSavePlantFailure() {
//         interact(() -> {
//             moveTo("#addPlantButton").moveBy(5, 0).clickOn();
//         });
//         WaitForAsyncUtils.waitForFxEvents();
//         clickOn("#savePlantButton");
//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#errorLabel1", (Label label) -> label.getText().equals("Please fill in all fields"));
//     @Test
//     public void testHandleSavePlantFailure() {
//         interact(() -> {
//             moveTo("#addPlantButton").moveBy(5, 0).clickOn();
//         });
//         WaitForAsyncUtils.waitForFxEvents();
//         clickOn("#savePlantButton");
//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#errorLabel1", (Label label) -> label.getText().equals("Please fill in all fields"));

//         clickOn("#newNameField").write("NewPlant");
//         clickOn("#speciesNameField").write("NewSpecies");
//         clickOn("#newAgeField").write("a");
//         clickOn("#savePlantButton");
//         verifyThat("#errorLabel1", (Label label) -> label.getText().equals("Please enter the age as a number"));
//         clickOn("#newNameField").write("NewPlant");
//         clickOn("#speciesNameField").write("NewSpecies");
//         clickOn("#newAgeField").write("a");
//         clickOn("#savePlantButton");
//         verifyThat("#errorLabel1", (Label label) -> label.getText().equals("Please enter the age as a number"));

//         clickOn("#newNameField").doubleClickOn().write("!!");
//         clickOn("#newAgeField").doubleClickOn().write("3");
//         clickOn("#savePlantButton");
//         verifyThat("#errorLabel1", (Label label) -> label.getText().equals("Invalid name."));
//         clickOn("#newNameField").doubleClickOn().write("!!");
//         clickOn("#newAgeField").doubleClickOn().write("3");
//         clickOn("#savePlantButton");
//         verifyThat("#errorLabel1", (Label label) -> label.getText().equals("Invalid name."));

//         clickOn("#newNameField").doubleClickOn().write("NewPlant");
//         clickOn("#newAgeField").doubleClickOn().write("-1");
//         clickOn("#savePlantButton");
//         verifyThat("#errorLabel1", (Label label) -> label.getText().equals("Invalid age"));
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
//         clickOn("#newNameField").doubleClickOn().write("NewPlant");
//         clickOn("#newAgeField").doubleClickOn().write("-1");
//         clickOn("#savePlantButton");
//         verifyThat("#errorLabel1", (Label label) -> label.getText().equals("Invalid age"));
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
//     public void switchToProfile() throws IOException {
//         Platform.runLater(() -> {
//             clickOn("#profileButton");
//         });
//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#usernameField", NodeMatchers.isVisible());
//     }
//     /**
//      * {@link PlantPageController#switchToProfile(javafx.event.ActionEvent)}
//      * Tests if correct labels and buttons are showing when the user switches
//      * to the profile view by clicking the "Profile" button.
//      *
//      * <li> @throws IOException if an error occurs during scene switching.
//     */
//     @Test
//     public void switchToProfile() throws IOException {
//         Platform.runLater(() -> {
//             clickOn("#profileButton");
//         });
//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#usernameField", NodeMatchers.isVisible());
//     }

//     @AfterEach
//     public void clearFile() {
//         try {
//             Path testFilePath = Paths.get(System.getProperty("user.home"), "testFile.json");
//             Files.deleteIfExists(testFilePath);
//         } catch (Exception e) {
//             System.out.println("failed to delete test file.");
//         }
//     }
// }
//     @AfterEach
//     public void clearFile() {
//         try {
//             Path testFilePath = Paths.get(System.getProperty("user.home"), "testFile.json");
//             Files.deleteIfExists(testFilePath);
//         } catch (Exception e) {
//             System.out.println("failed to delete test file.");
//         }
//     }
// }
