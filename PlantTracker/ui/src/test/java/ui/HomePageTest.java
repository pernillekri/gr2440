package ui;

import static org.testfx.api.FxAssert.verifyThat;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.framework.junit5.Start;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;

import core.CurrentProfileInfo;
import core.Profile;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Test class for verifying the functionality of the HomePage Controller {@see ui.HomePageController}.
 * This class uses the TestFX framework to simulate user interaction with GUI elements and JUnit 5 to run the tests.
*/
public class HomePageTest extends ApplicationTest {
  
  private SceneController controller;
  private Parent root;

  //Simulate a profile used in the tests
  private Profile profile = new Profile("Siri Skjørestad", 21, "siri", "hei123");

  /**
   * Initializes and sets up the scene/GUI for testing.
   * This method is executed before each test.
   * 
   * @param stage The JavaFX Stage used to set up the GUI
   * @throws IOException if an error occurs while loading the FXML file
  */
  @Override
  public void start(Stage stage) throws IOException {
    CurrentProfileInfo.setProfile(profile);
    FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("HomePage.fxml"));
    root = fxmlLoader.load();
    controller = fxmlLoader.getController();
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
   * {@link HomePageController#switchToProfile()}
   * Tests the switch to the profile.
   * Simulates clicking on the "profile" button and verifies that the switch is successfull.
   * 
   * @throws IOException if an error occurs
  */
  @Test
  public void switchToProfile() throws IOException{
    clickOn("#profileButton");
  
    verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one when possible
  }
  
  /**
   * {@link HomePageController#switchToMyPlants()}
   * Tests the switch to my plants.
   * Simulates clicking on the "myPlants" button and verifies that the switch is successfull.
   * 
   * @throws IOException if an error occurs
  */
  @Test
  public void switchToMyPlantsTest() throws IOException{
    clickOn("#myPlantsButton");

    WaitForAsyncUtils.waitForFxEvents();
  
    verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one when possible
  }

}
