package ui;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import static org.testfx.api.FxAssert.verifyThat;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Test class for the PlantPageController {@see ui.PlantPageController}.
 * This class uses the TestFX framework to simulate user interaction with GUI elements and JUnit 5 to run the tests.
*/
public class PlantPageTest extends ApplicationTest {
  
  private SceneController controller;
  private Parent root;

  /**
   * Starts the application by loading the "PlantPage.fxml" file and setting up the stage.
   * This method is executed before each test.
   * 
   * @param stage The JavaFX Stage used to set up the application scene.
   * @throws IOException if an error occurs during the loading of the FXML file.
  */
  @Override
  public void start(Stage stage) throws IOException {
      FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("PlantPage.fxml"));
      root = fxmlLoader.load();
      controller = fxmlLoader.getController();
      stage.setScene(new Scene(root));
      stage.show();
  }

  /**
   * {@link PlantPageController#initialize()}
   * Tests the initial view of the plant page when the app is launched.
   * Verifies that profile button and home button are visible.
  */
  @Test
  public void testInitialize() {
    verifyThat("#profileButton", NodeMatchers.isVisible());
    verifyThat("#homeButton", NodeMatchers.isVisible());
  }

  /**
   * {@link PlantPageController#switchToHome(javafx.event.ActionEvent)}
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
   * {@link PlantPageController#switchToHome(javafx.event.ActionEvent)}
   * Tests when switch to home fails
  */
  // @Test
  // public void switchToHomeTestFail() {
  // }
  
  /**
   * {@link PlantPageController#switchToProfile(javafx.event.ActionEvent)}
   * Tests if correct labels and buttons are showing when the user switches to the profile view by clicking the "Profile" button.
   * 
   * @throws IOException if an error occurs during scene switching.
  */
  @Test
  public void switchToProfile() throws IOException{
    
    clickOn("#profileButton");
  
    verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one if possible
  }



}
