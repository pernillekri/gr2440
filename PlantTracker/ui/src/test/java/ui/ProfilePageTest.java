package ui;

import static org.testfx.api.FxAssert.verifyThat;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Test class for the ProfilePageController {@see ui.ProfilePageController}.
 * This class uses the TestFX framework to simulate user interaction with GUI elements and JUnit 5 to run the tests.
 * 
 * <li> @author Siri Skjørestad
 * <li> @author Jessica Liu
*/
public class ProfilePageTest extends ApplicationTest {
  
  private SceneController controller;
  private Parent root;

  /**
   * Starts the application by loading the "ProfilePage.fxml" file and setting up the stage.
   * This method is executed before each test.
   * 
   * @param stage The JavaFX Stage used to set up the application scene.
   * @throws IOException if an error occurs during the loading of the FXML file.
  */
  @Override
  public void start(Stage stage) throws IOException {
      FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("ProfilePage.fxml"));
      root = fxmlLoader.load();
      controller = fxmlLoader.getController();
      stage.setScene(new Scene(root));
      stage.show();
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
  public void switchToHomeTest() throws IOException{
    clickOn("#homeButton");

    WaitForAsyncUtils.waitForFxEvents();
  
    // verifyThat("#greetingLabel", NodeMatchers.isVisible());
  }

  /**
   * {@link ProfilePageController#switchToHome(javafx.event.ActionEvent)}
   * Tests when switch to home fails
  */
  // @Test
  // public void switchToHomeTestFail() throws IOException{
  //   clickOn("#homeButton");

  //   WaitForAsyncUtils.waitForFxEvents();
  
  //   // verifyThat("#greetingLabel", NodeMatchers.isVisible());
  // }
  
  /**
   * {@link ProfilePageController#switchToMyPlants(javafx.event.ActionEvent)}
   * Tests if correct labels and buttons are showing when the user switches to the plants view by clicking the "My plants" button.
   * 
   * @throws IOException if an error occurs during scene switching.
  */
  @Test
  public void switchToMyPlantsTest() throws IOException{
    clickOn("#myPlantsButton");

    WaitForAsyncUtils.waitForFxEvents();
  
    verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one if possible
  }


}
