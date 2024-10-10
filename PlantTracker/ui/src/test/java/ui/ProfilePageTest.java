package ui;

import static org.testfx.api.FxAssert.*;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;

import core.CurrentProfileInfo;
import core.PlantTracker;
import core.Profile;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import json.PlantTrackerPersistence;


/**
 * Test class for the ProfilePageController {@see ui.ProfilePageController}.
 * This class uses the TestFX framework to simulate user interaction with 
 * GUI elements and JUnit 5 to run the tests.
 * 
 * <li> @author Siri Skjørestad
 * <li> @author Jessica Liu
*/
public class ProfilePageTest extends ApplicationTest {
  
  private ProfilePageController controller;
  private Parent root;
  private PlantTracker ctracker;
  PlantTrackerPersistence setUpWorker;


  // @BeforeEach
  //   public void setup() {
  //     Profile setUpP = new Profile("Test Name", 0, "testUsername", "1");

  //     PlantTrackerPersistence setUpWorker = new PlantTrackerPersistence("testFile.json");
  //     PlantTrackerPersistence setUpWorker2 = new PlantTrackerPersistence();
      
  //     try {
  //       setUpWorker2.saveProfile(setUpP);
  //     } catch (Exception e) {
  //       System.out.println("failed to save to normal file????????????");
  //     }

  //     System.out.println("SUCCESSFULLY save to normal file????????????");
  //     try {
  //       setUpWorker.saveProfile(setUpP);
  //     } catch (Exception e) {
  //       System.out.println("setup failed lol.");
  //     }
  //     System.out.println("SUCCESSFULLY SETUP????????????");
  //   }

  /**
   * Starts the application by loading the "ProfilePage.fxml" file and setting up the stage.
   * This method is executed before each test.
   * 
   * @param stage The JavaFX Stage used to set up the application scene.
   * @throws IOException if an error occurs during the loading of the FXML file.
  */
  @Override
  public void start(Stage stage) throws IOException {

    Profile testP = new Profile("Test Name", 0, "testUsername", "1");

    setUpWorker = new PlantTrackerPersistence("testFile.json");

      try {
        setUpWorker.saveProfile(testP);
      } catch (Exception e) {
      }

    // Initialize the profile for the tests
    CurrentProfileInfo.setProfile(testP);

    // Load the FXML file for the Profile Page
    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("ProfilePage.fxml"));
    // Create a new instance of the controller
    ProfilePageController actualController = new ProfilePageController();
    // Create a spy for the controller to allow partial mocking
    ProfilePageController mockController = Mockito.spy(actualController);

    // Set the controller instance to the mocked one for further testing
    this.controller = mockController;

    // Set the controller factory to return the mock controller when needed
    fxmlLoader.setControllerFactory(param -> {
        if (param == ProfilePageController.class) {
            return mockController;  // Return the spy controller
        }
        return null;  // Default behavior for other controllers
    });

    Mockito.doAnswer(invocation -> {
      Field storageWorkerField = ProfilePageController.class.getDeclaredField("storageWorker");
      storageWorkerField.setAccessible(true); 
      PlantTrackerPersistence mockStorageWorker = new PlantTrackerPersistence("testFile.json");
      storageWorkerField.set(mockController, mockStorageWorker);
        
      PlantTracker loadedTracker = mockStorageWorker.loadTracker();
      System.out.println("loaded tracker: " + loadedTracker);
      Field mockTrackerField = ProfilePageController.class.getDeclaredField("tracker");
      mockTrackerField.setAccessible(true); 
      mockTrackerField.set(mockController, loadedTracker);
      return null;
    }).when(mockController).loadTracker();


    // Load the actual UI from the FXML file
    Parent root = fxmlLoader.load();
    
    stage.setScene(new Scene(root));

    stage.show();
    System.out.println("success in loading profile page");
}

    /**
     * {@link ProfilePageController#initialize()}
     * Tests the initial view of the profile page when the app is launched.
     * Verifies that profile button, my plants button and home button are visible.
    */
    @Test
    public void testInitialize() {
        verifyThat("#profilePicture", NodeMatchers.isVisible());
        verifyThat("#myPlantsButton", NodeMatchers.isVisible());
        verifyThat("#homeButton", NodeMatchers.isVisible());
    }

  /**
   * {@link ProfilePageController#switchToHome(javafx.event.ActionEvent)}
   * Tests if correct labels and buttons are showing when the user switches to the home view by clicking the "Home" button.
   * 
   * @throws IOException if an error occurs during scene switching.
  */
  @Test
  public void switchToHomeTest() throws IOException {
    System.out.println("ProfilePageTest: switching sene to HomePage");
    Platform.runLater(() -> {
      clickOn("#homeButton");
    });
    WaitForAsyncUtils.waitForFxEvents();
    verifyThat("#greetingLabel", NodeMatchers.isVisible());
  }

    /**
     * {@link ProfilePageController#switchToHome(javafx.event.ActionEvent)}
     * Tests when switch to home fails
     */
    //   @Test
    //   public void switchToHomeTestFail() throws IOException{
    //     clickOn("#homeButton");

    //     WaitForAsyncUtils.waitForFxEvents();
    //      verifyThat("#greetingLabel", NodeMatchers.isVisible());
    // }
  
  /**
   * {@link ProfilePageController#switchToMyPlants(javafx.event.ActionEvent)}
   * Tests if correct labels and buttons are showing when the user switches to the plants view by clicking the "My plants" button.
   * 
   * @throws IOException if an error occurs during scene switching.
  */
  @Test
  public void switchToMyPlantsTest() throws IOException{
    System.out.println("ProfilePageTest: switching sene to PlantsPage");
    Platform.runLater(() -> {
      clickOn("#myPlantsButton");
    });
    WaitForAsyncUtils.waitForFxEvents();
  
    verifyThat("#plantNameLabel", NodeMatchers.isVisible());
  }

  @AfterEach
  public void clearFile(){
    System.out.println("clearing test file.");
    try {
      Path testFilePath = Paths.get(System.getProperty("user.home"), "testFile.json");
      Files.deleteIfExists(testFilePath);
    } catch (Exception e) {
      System.out.println("failed to delete test file.");
    }

  }

}
