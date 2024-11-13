package ui;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.testfx.api.FxAssert.verifyThat;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import org.testfx.util.WaitForAsyncUtils;

import core.Profile;
import core.UserToken;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import json.JsonPlantTrackerPersistence;


/**
 * Test class for the ProfilePageController {@see ui.ProfilePageController}.
 * This class uses the TestFX framework to simulate user interaction with
 * GUI elements and JUnit 5 to run the tests.
 *
 * <li> @author Siri Skjørestad
 * <li> @author Jessica Liu
*/
public class ProfilePageTest extends ApplicationTest {

  private ProfilePageController mockController;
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

    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("ProfilePage.fxml"));
    ProfilePageController actualController = new ProfilePageController();
    mockController = Mockito.spy(actualController);

    Profile testP = new Profile("Test Name", 0, "testUsername", "1");
    JsonPlantTrackerPersistence testStorageWorker = new JsonPlantTrackerPersistence("testFile.json");
      try {
        testStorageWorker.saveProfile(testP);
        UserToken.setToken(testStorageWorker.loadProfile("testUsername", "1").getToken());
      } catch (Exception e) {
        System.out.println("failed to set test user token");
      }

      Mockito.doAnswer(invocation -> {
        Field storageWorkerField = ProfilePageController.class.getDeclaredField("storageWorker");
        storageWorkerField.setAccessible(true);
        storageWorkerField.set(mockController, testStorageWorker);
        return null;
      }).when(mockController).loadStorageWorker();

    fxmlLoader.setControllerFactory(param -> {
        if (param == ProfilePageController.class) {
            return mockController;
        }
        return null;
    });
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
   * {@link ProfilePageController#handleSave()}
   * Tests the save functionality on the profile page by verifying date, name, username,
   * and password fields' validations. This method covers error handling and updates for:
   * <ul>
   *   <li>Date validation</li>
   *   <li>Name validation</li>
   *   <li>Username validation</li>
   *   <li>Password validation</li>
   * </ul>
   *
   * @throws IOException if an error occurs during saving.
   */
    @Test
    public void testSave() throws IOException {
      DatePicker datePicker = (DatePicker) lookup("#birthdayPicker").query();
      Platform.runLater(() -> datePicker.setValue(LocalDate.of(2025, 12, 15)));
      WaitForAsyncUtils.waitForFxEvents();

      clickOn("#saveButton");
      WaitForAsyncUtils.waitForFxEvents();

      verifyThat("#errorLabel", (Label label) -> label.getText().equals("Invalid date"));

      Platform.runLater(() -> datePicker.setValue(LocalDate.of(2003, 8, 6)));
      clickOn("#saveButton");
      WaitForAsyncUtils.waitForFxEvents();
      verifyThat("#nameLabel", (Label label) -> label.getText()
      .equals("Test Name, " + Profile.calculateAge(LocalDate.of(2003, 8, 6))));

      Platform.runLater(() -> datePicker.setValue(null));

      //test name
      clickOn("#nameTextField").doubleClickOn("#nameTextField").write("!");
      clickOn("#saveButton");
      WaitForAsyncUtils.waitForFxEvents();
      verifyThat("#errorLabel", (Label label) -> label.getText().equals("Invalid name"));

      clickOn("#nameTextField").doubleClickOn("#nameTextField").write("Second Name");
      Platform.runLater(() -> {
        clickOn("#saveButton");
      });
      WaitForAsyncUtils.waitForFxEvents();
      verifyThat("#nameLabel", (Label label) -> label.getText().equals("Second Name, "
      + Profile.calculateAge(LocalDate.of(2003, 8, 6))));

      //test username
      clickOn("#usernameField").doubleClickOn("#usernameField").write("username!");
      Platform.runLater(() -> {
        clickOn("#saveButton");
      });

      WaitForAsyncUtils.waitForFxEvents();
      verifyThat("#errorLabel", (Label label) -> label.getText().equals("Username can only contain "
                     + "letters, numbers, '-' and '_'"));


      clickOn("#usernameField").doubleClickOn("#usernameField").write("username");
      Platform.runLater(() -> {
        clickOn("#saveButton");
      });
      WaitForAsyncUtils.waitForFxEvents();
      verifyThat("#errorLabel", NodeMatchers.isInvisible());

      // test password
      clickOn("#passwordField").doubleClickOn("#passwordField").press(KeyCode.BACK_SPACE);
      clickOn("#saveButton");
      WaitForAsyncUtils.waitForFxEvents();
      verifyThat("#errorLabel", (Label label) -> label.getText().equals("Password can not be null."));

      clickOn("#passwordField").doubleClickOn("#passwordField").write("pass word");
      clickOn("#saveButton");
      WaitForAsyncUtils.waitForFxEvents();
      verifyThat("#errorLabel", (Label label) -> label.getText().equals("Password cannot contain spaces"));
      WaitForAsyncUtils.waitForFxEvents();

      clickOn("#passwordField").doubleClickOn("#passwordField").write("password");
      Platform.runLater(() -> {
        clickOn("#saveButton");
      });
      WaitForAsyncUtils.waitForFxEvents();
      verifyThat("#errorLabel", NodeMatchers.isInvisible());
    }


  /**
   * {@link ProfilePageController#switchToMyPlants(javafx.event.ActionEvent)}
   * Tests if correct labels and buttons are showing when the user switches to the plants view
   * by clicking the "My plants" button.
   *
   * @throws IOException if an error occurs during scene switching.
  */
  @Test
  public void switchToMyPlantsTest() throws IOException{
    Platform.runLater(() -> {
      clickOn("#myPlantsButton");
    });
    WaitForAsyncUtils.waitForFxEvents();

    verifyThat("#myPlantsTitle1", NodeMatchers.isVisible());
  }

    /**
   * {@link ProfilePageController#switchToHome(javafx.event.ActionEvent)}.
   * Tests when user switchs to homepage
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
    * Resets after each test by deleting the test data file created during setup.
    * This method runs automatically after each test.
    */
    @AfterEach
    public void clearFile() {
      try {
        Path testFilePath = Paths.get(System.getProperty("user.home"), "testFile.json");
        Files.deleteIfExists(testFilePath);
      } catch (Exception e) {
        System.out.println("failed to delete test file.");
      }
    }
  }

}
