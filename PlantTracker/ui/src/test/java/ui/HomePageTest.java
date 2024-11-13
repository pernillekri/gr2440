package ui;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.DayOfWeek;
import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.testfx.api.FxAssert.verifyThat;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;

import core.Plant;
import core.Profile;
import core.UserToken;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import json.JsonPlantTrackerPersistence;


/**
 * Test class for verifying the functionality of
 * the HomePage Controller {@see ui.HomePageController}.
 * This class uses the TestFX framework to simulate user
 * interaction with GUI elements and JUnit 5 to run the tests.
 *
 * <li> @author Siri Skjørestad
 * <li> @author Jessica Liu
*/
public class HomePageTest extends ApplicationTest {

    private Parent root;
    private HomePageController mockController;
    private final JsonPlantTrackerPersistence testStorageWorker = new JsonPlantTrackerPersistence("testFile.json");
    private Profile testprofile;

    /**
     * Sets up the test environment by creating and configuring a mocked
     * instance of {@link HomePageController} and initializing the
     * {@link JsonPlantTrackerPersistence} object for testing.
     *
     * @throws NoSuchFieldException if the field cannot be found.
     * @throws IllegalAccessException if there is an error accessing the field.
     * @throws IOException is there is an error saving the test profile.
     */
    public void setup() throws NoSuchFieldException, IllegalAccessException, IOException {
      testprofile = new Profile("Siri Skjørestad", 21, "siri", "hei123");
      Plant testPlant = new Plant("Billy", "Cactus", 2);
      LocalDate currentDate = LocalDate.now();
      DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
      String today = dayOfWeek.toString().substring(0, 1)
                        + dayOfWeek.toString().substring(1).toLowerCase();
      testPlant.addWateringDay(today);
      testprofile.addPlant(testPlant);
      testStorageWorker.saveProfile(testprofile);
      UserToken.setToken(testStorageWorker.loadProfile("siri", "hei123").getToken());

      HomePageController actualController = new HomePageController();
      mockController = Mockito.spy(actualController);

      Mockito.doAnswer(invocation -> {
          Field storageWorkerField = HomePageController.class.getDeclaredField("storageWorker");
          storageWorkerField.setAccessible(true);
          storageWorkerField.set(mockController, testStorageWorker);
          return null;
      }).when(mockController).loadStorageWorker();
  }

    /**
     * Starts the application by loading the "HomePage.fxml" file and setting up the stage.
     * This method is executed before each test.
     *
     * @param stage The JavaFX Stage used to set up the application scene.
     * @throws IOException if an error occurs during the loading of the FXML file.
     * @throws IllegalAccessException if there is an error setting the field value.
     * @throws NoSuchFieldException if the field cannot be found.
     */
    @Override
    public void start(Stage stage) throws IOException, NoSuchFieldException, IllegalAccessException {
        setup();

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("HomePage.fxml"));
        fxmlLoader.setControllerFactory(param -> {
            if (param == HomePageController.class) {
                return mockController;
            }
            return null;
        });
        root = fxmlLoader.load();
        stage.setScene(new Scene(root));
        stage.show();
    }

    /**
     * {@link HomePageController#initialize()}
     * Tests that correct GUI elements are visible when the application starts.
     * This method verifies that buttons for profile and my plants are visible.
    */
    @Test
    public void testInitialize() {
        verifyThat("#profileButton", NodeMatchers.isVisible());
        verifyThat("#myPlantsButton", NodeMatchers.isVisible());
    }


    /**
     * {@link setUpTasks()}
     * Tests that the tasks are properly set up for display on the home page.
     * Verifies that the test plant "Billy" appears in the tasks with the correct text.
     */
    @Test
    public void testSetUpTasks() {
        try {
            Thread.sleep(2000); // Wait for 5 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
      verifyThat("#Billybox", (CheckBox box) -> "Water Billy".equals(box.getText()));
    }

    /**
     * {@link setUpTasks()}
     * Tests the behavior of the task pane when there are no tasks.
     * Sets up an empty profile, triggers task setup, and verifies that a "No plants need watering today."
     * message appears in the task pane.
     *
     * @throws InterruptedException if an error occurs during the wait
     * @throws IOException if there is an error saving the profile
     * @throws IllegalAccessException if there is an error accessing the field
     * @throws NoSuchFieldException if the field cannot be found
     */
    @Test
    public void testNoTasksLabel() throws InterruptedException, IOException,
    IllegalArgumentException, IllegalAccessException,
    NoSuchFieldException, SecurityException {
    Profile emptyProfile = new Profile("John Doe", 21, "jdoe", "hei123");
    testStorageWorker.saveProfile(emptyProfile);
    UserToken.setToken(emptyProfile.getToken());

    Field currentProfileField = HomePageController.class.getDeclaredField("currentProfile");
    currentProfileField.setAccessible(true);
    currentProfileField.set(mockController, emptyProfile);

    Platform.runLater(() -> {
        mockController.setUpTasks();
    });

    WaitForAsyncUtils.waitForFxEvents();

    verifyThat("#taskPane", (Pane pane) -> {
        return pane.getChildren().stream()
                .anyMatch(node -> node instanceof Label &&
                "No plants need watering today.".equals(((Label) node).getText()));
    });

    currentProfileField.set(mockController, testprofile);
}


    /**
     * {@link taskInteract(ActionEvent event)}
     * Tests that tasks can be checked off and that the task text updates to reflect
     * whether a plant has been watered.
     *
     * @throws IOException if there is an error interacting with the test environment
     */
    @Test
    public void testCheckOffTasks() throws IOException {
      verifyThat("#Billybox", (CheckBox box) -> "Water Billy".equals(box.getText()));
      clickOn("#Billybox");
      verifyThat("#Billybox", (CheckBox box) -> box.isSelected());
      verifyThat("#Billybox", (CheckBox box) -> "Billy has been watered!".equals(box.getText()));

      clickOn("#Billybox");
      verifyThat("#Billybox", (CheckBox box) -> "Water Billy".equals(box.getText()));

    }

    /**
     * {@link HomePageController#switchToProfile()}
     * Tests the switch to the profile.
     * Simulates clicking on the "profile" button and verifies that the switch is successfull.
     *
     * <li> @throws IOException if an error occurs
    */
    @Test
    public void testSwitchToProfile() throws IOException {
      Platform.runLater(() -> {
        clickOn("#profileButton");
      });
          WaitForAsyncUtils.waitForFxEvents();
          verifyThat("#saveButton", NodeMatchers.isVisible());
    }

    /**
     * {@link HomePageController#switchToMyPlants()}
     * Tests the switch to my plants.
     * Simulates clicking on the "myPlants" button and verifies that the switch is successfull.
     *
     * <li> @throws IOException if an error occurs
    */
    @Test
    public void testSwitchToMyPlants() throws IOException {
        UserToken.setToken(null);
        Platform.runLater(() -> {
        clickOn("#myPlantsButton");
    });
        WaitForAsyncUtils.waitForFxEvents();
        verifyThat("#myPlantsTitle1", NodeMatchers.isVisible());
    }


     /**
     * Resets after each test by deleting the test data file created during setup.
     * This method runs automatically after each test.
     */
    @AfterEach
    public void clearFile() {
        try {
            Path testFilePath = Paths.get(System.getProperty("user.home"), "testFile.json");
            Files.deleteIfExists(testFilePath);
        } catch (Exception e) {
            System.out.println("failed to delete test file.");
        }
    }
}
