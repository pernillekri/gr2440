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


/**
 * Test class for the ProfilePageController {@see ui.ProfilePageController}.
 * This class uses the TestFX framework to simulate user interaction with 
 * GUI elements and JUnit 5 to run the tests.
 * 
 * <li> @author Siri Skjørestad
 * <li> @author Jessica Liu
*/
public class ProfilePageTest extends ApplicationTest {
  
    private Parent root;

    /**
     * Starts the application by loading the "ProfilePage.fxml" file and setting up the stage.
     * This method is executed before each test.
     * 
     * <li> @param stage The JavaFX Stage used to set up the application scene.
     * <li> @throws IOException if an error occurs during the loading of the FXML file.
    */
    @Override
    public void start(Stage stage) throws IOException {
        CurrentProfileInfo.setProfile(new Profile("Test Name", 0, "testUsername", "1"));
        System.out.println("resource" + this.getClass().getResource("ProfilePage.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("ProfilePage.fxml"));
        root = fxmlLoader.load();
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
     * Tests if correct labels and buttons are showing when 
     * the user switches to the home view by clicking the "Home" button.
     * 
     * <li> @throws IOException if an error occurs during scene switching.
    */
    @Test
    public void switchToHomeTest() throws IOException {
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
     * Tests if correct labels and buttons are showing when the user 
     * switches to the plants view by clicking the "My plants" button.
     * 
     * <li> @throws IOException if an error occurs during scene switching.
    */
    @Test
    public void switchToMyPlantsTest() throws IOException {
        Platform.runLater(() -> {
            clickOn("#myPlantsButton");
        });
        WaitForAsyncUtils.waitForFxEvents();
    
        verifyThat("#plantNameLabel", NodeMatchers.isVisible());
    }


}
