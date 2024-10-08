// package ui;

// import static org.testfx.api.FxAssert.verifyThat;

// import java.io.IOException;

// import org.junit.jupiter.api.Test;
// import org.testfx.framework.junit5.ApplicationTest;
// import org.testfx.framework.junit5.Start;
// import org.testfx.matcher.base.NodeMatchers;
// import org.testfx.util.WaitForAsyncUtils;

// import core.CurrentProfileInfo;
// import core.Profile;
// import javafx.fxml.FXMLLoader;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.stage.Stage;

// public class HomePageTest extends ApplicationTest {
  
//   private SceneController controller;
//   private Parent root;

//   private Profile profile = new Profile("Siri Skjørestad", 21, "siri", "hei123");

//   @Override
//   public void start(Stage stage) throws IOException {
//     CurrentProfileInfo.setProfile(profile);
//     FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("HomePage.fxml"));
//     root = fxmlLoader.load();
//     controller = fxmlLoader.getController();
//     stage.setScene(new Scene(root));
//     stage.show();
//   }

//   //Test initial view
//   @Test
//   public void testInitialize() {

//     verifyThat("#profileButton", NodeMatchers.isVisible());
//     verifyThat("#myPlantsButton", NodeMatchers.isVisible());
//   }

//   //Test switch to profile
//   @Test
//   public void switchToProfile() throws IOException{
//     clickOn("#profileButton");
  
//     verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one if possible
//   }
  
//   //Test switch to my plants
//   @Test
//   public void switchToMyPlantsTest() throws IOException{
//     clickOn("#myPlantsButton");

//     WaitForAsyncUtils.waitForFxEvents();
  
//     verifyThat("#homeButton", NodeMatchers.isVisible()); //Change the button to a more specific one if possible
//   }

// }
