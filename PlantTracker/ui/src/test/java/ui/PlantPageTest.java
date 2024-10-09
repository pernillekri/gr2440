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

public class PlantPageTest extends ApplicationTest {
  
  private SceneController controller;
  private Parent root;

  @Override
  public void start(Stage stage) throws IOException {
      FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("PlantPage.fxml"));
      root = fxmlLoader.load();
      controller = fxmlLoader.getController();
      stage.setScene(new Scene(root));
      stage.show();
  }

  //Test initial view
  @Test
  public void testInitialize() {
    verifyThat("#profileButton", NodeMatchers.isVisible());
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
  
  //Test switch to profile
  @Test
  public void switchToProfile() throws IOException{
    
    clickOn("#profileButton");
  
    verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one if possible
  }



}
