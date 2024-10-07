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

public class HomePageTest extends ApplicationTest{
  
  private SceneController controller;
  private Parent root;

  // @Override
  // public void start(Stage stage) throws IOException {
  //   FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("\\gr2440\\PlantTracker\\ui\\src\\main\\resources\\ui\\HomePage.fxml"));
  //   root = fxmlLoader.load();
  //   controller = fxmlLoader.getController();
  //   stage.setScene(new Scene(root));
  //   stage.show();
  // }

  // @Test
  // public void testInitialize() {
  //   verifyThat("#profileButton", NodeMatchers.isVisible());
  //   verifyThat("#homeButton", NodeMatchers.isVisible());
  //   verifyThat("#upcomingButton", NodeMatchers.isVisible());
  //   verifyThat("#todayButton", NodeMatchers.isVisible());
  //   verifyThat("#myPlantsButton", NodeMatchers.isVisible());
  // }

  // @Test
  // public void switchToProfile() throws IOException{
  //   clickOn("#profileButton");
  
  //   verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one if possible
  // }
  
  // @Test
  // public void switchToMyPlantsTest() throws IOException{
  //   clickOn("#myPlantsButton");

  //   WaitForAsyncUtils.waitForFxEvents();
  
  //   verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one if possible
  // }

}
