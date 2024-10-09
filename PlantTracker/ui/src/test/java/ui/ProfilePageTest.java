package ui;

import static org.testfx.api.FxAssert.*;

import core.CurrentProfileInfo;
import core.Profile;
import java.io.IOException;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;


public class ProfilePageTest extends ApplicationTest {
  
  private SceneController controller;
  private Parent root;

  @Override
  public void start(Stage stage) throws IOException {
    CurrentProfileInfo.setProfile(new Profile("Test Name", 0, "testUsername", "1"));
    System.out.println("resource" + this.getClass().getResource("ProfilePage.fxml"));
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

  // Test switch to home
  @Test
  public void switchToHomeTest() throws IOException {
    Platform.runLater(() -> {
      clickOn("#homeButton");
    });
    WaitForAsyncUtils.waitForFxEvents();
    verifyThat("#greetingLabel", NodeMatchers.isVisible());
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
    Platform.runLater(() -> {
      clickOn("#myPlantsButton");
    });
    WaitForAsyncUtils.waitForFxEvents();
  
    verifyThat("#plantNameLabel", NodeMatchers.isVisible());
  }


}
