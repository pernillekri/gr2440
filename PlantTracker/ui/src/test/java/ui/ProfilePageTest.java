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

public class ProfilePageTest extends ApplicationTest {
  
  private SceneController controller;
  private Parent root;

  @Override
  public void start(Stage stage) throws IOException {
      FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("ProfilePage.fxml"));
      root = fxmlLoader.load();
      controller = fxmlLoader.getController();
      stage.setScene(new Scene(root));
      stage.show();
  }

  //Test initial view
  @Test
  public void testInitialize() {
    verifyThat("#profilePicture", NodeMatchers.isVisible());
    verifyThat("#myPlantsButton", NodeMatchers.isVisible());
    verifyThat("#homeButton", NodeMatchers.isVisible());
  }

  //Test switch to home
  @Test
  public void switchToHomeTest() throws IOException{
    clickOn("#homeButton");

    WaitForAsyncUtils.waitForFxEvents();
  
    // verifyThat("#greetingLabel", NodeMatchers.isVisible());
  }

  //Test switch to home fail
  // @Test
  // public void switchToHomeTestFail() throws IOException{
  //   clickOn("#homeButton");

  //   WaitForAsyncUtils.waitForFxEvents();
  
  //   // verifyThat("#greetingLabel", NodeMatchers.isVisible());
  // }
  
  //Test switch to my plants
  @Test
  public void switchToMyPlantsTest() throws IOException{
    clickOn("#myPlantsButton");

    WaitForAsyncUtils.waitForFxEvents();
  
    verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one if possible
  }


}
