package ui;

import java.io.IOException;
import java.lang.reflect.Field;
import java.time.DayOfWeek;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.testfx.api.FxAssert.verifyThat;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;

import core.CurrentProfileInfo;
import core.Plant;
import core.PlantTracker;
import core.Profile;
import core.UserToken;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
  
    private HomePageController controller;
    private Parent root;
    //Simulate a profile used in the tests
    JsonPlantTrackerPersistence setUpWorker;

    /**
     * Initializes and sets up the scene/GUI for testing.
     * This method is executed before each test.
     * 
     * <li>@param stage The JavaFX Stage used to set up the GUI
     * <li>@throws IOException if an error occurs while loading the FXML file
    */
    @Override
    public void start(Stage stage) throws IOException {
        Profile testP = new Profile("Test Name", 0, "testUsername", "1");
        Plant testPlant = new Plant("Billy", "monstera", 2);
        LocalDate currentDate = LocalDate.now();
        DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
        String today = dayOfWeek.toString().substring(0, 1) + dayOfWeek.toString().substring(1).toLowerCase();
        testPlant.addWateringDay(today);
        testP.addPlant(testPlant);
        setUpWorker = new JsonPlantTrackerPersistence("testFile.json");
            try {
            setUpWorker.saveProfile(testP);
            } catch (Exception e) {
                System.out.println("failed to save test profile");
            }

        UserToken.setToken(setUpWorker.loadProfile("testUsername", "1").getToken());

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("ProfilePage.fxml"));
        HomePageController actualController = new HomePageController();
        HomePageController mockController = Mockito.spy(actualController);
        this.controller = mockController;

        fxmlLoader.setControllerFactory(param -> {
            if (param == ProfilePageController.class) {
                return mockController;
            }
            return null;
        });

        Mockito.doAnswer(invocation -> {
            Field storageWorkerField = ProfilePageController.class.getDeclaredField("storageWorker");
            storageWorkerField.setAccessible(true);
            JsonPlantTrackerPersistence mockStorageWorker = new JsonPlantTrackerPersistence("testFile.json");
            storageWorkerField.set(mockController, mockStorageWorker);
            PlantTracker loadedTracker = mockStorageWorker.loadTracker();
            Field mockTrackerField = ProfilePageController.class.getDeclaredField("tracker");
            mockTrackerField.setAccessible(true);
            mockTrackerField.set(mockController, loadedTracker);
            return null;
        }).when(mockController).loadTracker();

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


    @Test
    public void testSetUpTasks() {
        verifyThat("#checkBox", NodeMatchers.isVisible());
    }

    /**
     * {@link HomePageController#switchToProfile()}
     * Tests the switch to the profile.
     * Simulates clicking on the "profile" button and verifies that the switch is successfull.
     *
     * <li> @throws IOException if an error occurs
    */
    @Test
    public void switchToProfile() throws IOException {
      Platform.runLater(() -> {
        clickOn("#profileButton");
      });
          WaitForAsyncUtils.waitForFxEvents();
          //Change the button to a more specific one when possible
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
    public void switchToMyPlantsTest() throws IOException {
        Platform.runLater(() -> {
        clickOn("#myPlantsButton");
    });
        WaitForAsyncUtils.waitForFxEvents();
        verifyThat("#StackPane", NodeMatchers.isVisible());
    }

}
