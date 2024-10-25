package ui;

import java.io.IOException;
import java.lang.reflect.Field;
import java.time.DayOfWeek;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.testfx.api.FxAssert.verifyThat;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;

import core.CurrentProfileInfo;
import core.Plant;
import core.PlantTracker;
import core.Profile;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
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

    //Simulate a profile used in the tests
    private Profile profile = new Profile("Siri Skjørestad", 21, "siri", "hei123");
    private HomePageController controller;
    private PlantTracker ctracker;
    private Parent root;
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
      Plant testPlant = new Plant("Billy", "kaktus", 2);
      DayOfWeek testDay = LocalDate.now().getDayOfWeek();
      testPlant.addWateringDay(String.valueOf(testDay));
      testP.addPlant(testPlant);

      setUpWorker = new JsonPlantTrackerPersistence("testFile.json");
      try {
        setUpWorker.saveProfile(testP);
      } catch (Exception e) {
      }
      CurrentProfileInfo.setProfile(testP);

      FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("HomePage.fxml"));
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


    Parent root = fxmlLoader.load();
    stage.setScene(new Scene(root));
    stage.show();
    }

    @Test
    public void testTasks(){
      CheckBox checkBox = lookup("#checkBox").queryAs(CheckBox.class);
      assertTrue(checkBox.isVisible());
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
      
        //Change the button to a more specific one when possible
        verifyThat("#plantNameLabel", NodeMatchers.isVisible());
    }

}
