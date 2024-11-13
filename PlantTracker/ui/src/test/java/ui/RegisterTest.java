// package ui;

// import java.io.IOException;
// import java.lang.reflect.Field;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.nio.file.Paths;
// import java.time.LocalDate;

// import org.junit.jupiter.api.AfterEach;
// import org.junit.jupiter.api.Test;
// import org.mockito.Mockito;
// import static org.testfx.api.FxAssert.verifyThat;
// import org.testfx.framework.junit5.ApplicationTest;
// import org.testfx.matcher.base.NodeMatchers;
// import org.testfx.util.WaitForAsyncUtils;

// import core.Profile;
// import javafx.application.Platform;
// import javafx.fxml.FXMLLoader;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.DatePicker;
// import javafx.scene.control.Label;
// import javafx.scene.input.KeyCode;
// import javafx.stage.Stage;
// import json.JsonPlantTrackerPersistence;

// /**
//  * Test class for verifying the functionality of the register controller
//  * {@link ui.RegisterController}.
//  * This class uses the TestFX framework to simulate user interaction with
//  * GUI elements and JUnit 5 to run the tests.
//  *
//  * <li> @author Siri Skjørestad
//  * <li> @author Jessica Liu
// */
// public class RegisterTest extends ApplicationTest {

//     private Parent root;

//     private RegisterController mockController;
//     private final JsonPlantTrackerPersistence testStorageWorker = new JsonPlantTrackerPersistence("testFile.json");

//     /**
//      * Sets up the test environment by creating and configuring a mocked
//      * instance of {@link RegisterController} and initializing the
//      * {@link JsonPlantTrackerPersistence} object for testing.
//      *
//      * @throws NoSuchFieldException if the field cannot be found.
//      * @throws IllegalAccessException if there is an error accessing the field.
//      */
//     public void setup() throws NoSuchFieldException, IllegalAccessException {
//       RegisterController actualController = new RegisterController();
//       mockController = Mockito.spy(actualController);

//       Mockito.doAnswer(invocation -> {
//           Field storageWorkerField = RegisterController.class.getDeclaredField("storageWorker");
//           storageWorkerField.setAccessible(true);
//           storageWorkerField.set(mockController, testStorageWorker);
//           return null;
//       }).when(mockController).loadStorageWorker();
//   }

//     /**
//      * Starts the application by loading the "RegisterPage.fxml" file and setting up the stage.
//      * This method is executed before each test.
//      *
//      * @param stage The JavaFX Stage used to set up the application scene.
//      * @throws IOException if an error occurs during the loading of the FXML file.
//      * @throws IllegalAccessException if there is an error setting the field value.
//      * @throws NoSuchFieldException if the field cannot be found.
//      */
//      @Override
//        public void start(Stage stage) throws IOException, NoSuchFieldException, IllegalAccessException {
//         setup();

//         FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Register.fxml"));
//         fxmlLoader.setControllerFactory(param -> {
//             if (param == RegisterController.class) {
//                 return mockController;
//             }
//             return null;
//         });
//         root = fxmlLoader.load();
//         stage.setScene(new Scene(root));
//         stage.show();
//     }

//     /**
//      * {@link RegisterController#initialize()}
//      * Tests the initialisation of the register page.
//      * This method verifies that the correct labels and buttons are visible
//      * upon loading the fxml document.
//     */
//     @Test
//     public void testInitialView() {
//         verifyThat("#nameLabel", NodeMatchers.isInvisible());
//         verifyThat("#ageLabel", NodeMatchers.isInvisible());
//         verifyThat("#errorMessageLabel", NodeMatchers.isInvisible());
//         verifyThat("#usernameTextField", NodeMatchers.isInvisible());
//         verifyThat("#passwordTextField", NodeMatchers.isInvisible());

//         verifyThat("#UsernameLabel", NodeMatchers.isInvisible());
//         verifyThat("#PasswordLabel", NodeMatchers.isInvisible());
//         verifyThat("#NextButton", NodeMatchers.isInvisible());

//         verifyThat("#RegisterButton1", NodeMatchers.isVisible());
//         verifyThat("#LogInButton1", NodeMatchers.isVisible());

//         verifyThat("#RegisterButton2", NodeMatchers.isInvisible());
//         verifyThat("#LogInButton2", NodeMatchers.isInvisible());

//         verifyThat("#Back", NodeMatchers.isInvisible());
//         verifyThat("#Back2", NodeMatchers.isInvisible());
//         verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
//         verifyThat("#nameTextField", NodeMatchers.isInvisible());
//         verifyThat("#description", NodeMatchers.isInvisible());
//     }

//     /**
//      * {@link RegisterController#handleRegisterOption()}
//      * Tests if correct labels and buttons are showing when the user switches
//      * to the registration view by clicking the "Register" button.
//     */
//     @Test
//     public void testRegisterView() {
//         clickOn("#RegisterButton1");

//         verifyThat("#RegisterButton1", NodeMatchers.isInvisible());
//         verifyThat("#LogInButton1", NodeMatchers.isInvisible());

//         verifyThat("#RegisterButton2", NodeMatchers.isInvisible());
//         verifyThat("#birthdayPicker", NodeMatchers.isVisible());
//         verifyThat("#NextButton", NodeMatchers.isVisible());
//         verifyThat("#nameTextField", NodeMatchers.isVisible());
//         verifyThat("#Back", NodeMatchers.isVisible());

//         verifyThat("#nameLabel", NodeMatchers.isVisible());
//         verifyThat("#ageLabel", NodeMatchers.isVisible());

//         verifyThat("#description", (Label label) -> label.getText()
//                                         .equals("Please make your profile"));
//         verifyThat("#description", NodeMatchers.isVisible());
//     }

//     /**
//      * {@link RegisterController#handleLoginOption()}
//      * Tests if correct UI components are showing when the user switches to
//      * the login view by clicking the "Log In" button.
//     */
//     @Test
//     public void testLoginView() {
//         clickOn("#LogInButton1");
//         WaitForAsyncUtils.waitForFxEvents();

//         verifyThat("#errorMessageLabel", NodeMatchers.isInvisible());
//         verifyThat("#RegisterButton1", NodeMatchers.isInvisible());
//         verifyThat("#LogInButton1", NodeMatchers.isInvisible());

//         verifyThat("#LogInButton2", NodeMatchers.isVisible());

//         verifyThat("#UsernameLabel", NodeMatchers.isVisible());
//         verifyThat("#PasswordLabel", NodeMatchers.isVisible());
//         verifyThat("#usernameTextField", NodeMatchers.isVisible());
//         verifyThat("#passwordTextField", NodeMatchers.isVisible());

//         verifyThat("#Back", NodeMatchers.isVisible());

//         verifyThat("#description", (Label label) -> label.getText().equals("Please log in"));
//         verifyThat("#description", NodeMatchers.isVisible());
//     }

//     /**
//      * {@link RegisterController#handleNextButton()}
//      * {@link RegisterController#handleRegister(javafx.event.ActionEvent)}
//      * Tests the behavior of the "Next" and "Register" button during the registration process.
//      * Verifies the transition from the name and date of birth to the username and password screen
//      * to the app's homepage.
//     */
//     @Test
//     public void testHandleRegisterSuccess() {
//         clickOn("#RegisterButton1");
//         clickOn("#nameTextField").write("Kari Olsen");

//         DatePicker birthdayPicker = lookup("#birthdayPicker").query();
//         interact(() -> birthdayPicker.setValue(LocalDate.of(2003, 1, 22)));

//         clickOn("#NextButton");

//         WaitForAsyncUtils.waitForFxEvents();

//         verifyThat("#UsernameLabel", NodeMatchers.isVisible());
//         verifyThat("#PasswordLabel", NodeMatchers.isVisible());
//         verifyThat("#RegisterButton2", NodeMatchers.isVisible());

//         verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
//         verifyThat("#nameTextField", NodeMatchers.isInvisible());
//         verifyThat("#nameLabel", NodeMatchers.isInvisible());
//         verifyThat("#ageLabel", NodeMatchers.isInvisible());
//         verifyThat("#NextButton", NodeMatchers.isInvisible());

//         clickOn("#usernameTextField").write("KariO");
//         clickOn("#passwordTextField").write("hei123");

//         clickOn("#RegisterButton2");

//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#greetingLabel", NodeMatchers.isVisible());
//     }


//     /**
//      * {@link RegisterController#handleRegisterOption()}
//      * {@link RegisterController#handleNext()}
//      * Tests the registration process when it fails.
//      * Simulates entering invalid information in the name and birthday fields
//      * and verifies that the error message is displayed when the "Next" button is clicked.
//      * @throws IOException
//      */
//          @Test
//          public void testHandleNextFailure() {
//             clickOn("#RegisterButton1");

//             clickOn("#nameTextField").write("Kari Olsen");
//             clickOn("#birthdayPicker").type(KeyCode.ENTER);

//             clickOn("#NextButton");

//             verifyThat("#errorMessageLabel", (Label label) -> label.getText().equals("please choose a date"));

//             DatePicker birthdayPicker = lookup("#birthdayPicker").query();
//             interact(() -> birthdayPicker.setValue(LocalDate.of(2003, 1, 22)));
//             clickOn("#nameTextField").doubleClickOn().eraseText(1);

//             clickOn("#NextButton");
//             verifyThat("#errorMessageLabel", (Label label) -> label.getText().equals("Invalid name"));
//     }

//     /**
//      * {@link RegisterController#handleRegisterOption()}
//      * {@link RegisterController#handleRegister(javafx.event.ActionEvent)}
//      * Tests the registration process when it fails.
//      * Simulates entering invalid information in the username and password fields
//      * and verifies that the error message is displayed when the "Register" button is clicked.
//      * @throws IOException
//      */
//     @Test
//     public void testRegisterFailure() throws IOException {
//       testStorageWorker.saveProfile(new Profile("Kim Petterson", 20, "KimP", "hei123"));

//       clickOn("#RegisterButton1");

//       clickOn("#nameTextField").write("Kari Olsen");
//       DatePicker birthdayPicker = lookup("#birthdayPicker").query();
//       interact(() -> birthdayPicker.setValue(LocalDate.of(2003, 1, 22)));
//       clickOn("#NextButton");

//       WaitForAsyncUtils.waitForFxEvents();

//       clickOn("#RegisterButton2");
//       verifyThat("#errorMessageLabel", (Label label) -> label.getText().equals("Username can not be null."));

//       clickOn("#usernameTextField").doubleClickOn().write("!");
//       clickOn("#RegisterButton2");
//       verifyThat("#errorMessageLabel", (Label label) -> label.getText().equals("Username can only contain "
//                     + "letters, numbers, '-' and '_'"));


//       clickOn("#usernameTextField").doubleClickOn().eraseText(1);
//       clickOn("#usernameTextField").write("KimP");
//       clickOn("#passwordTextField").write("123");
//       clickOn("#RegisterButton2");
//       verifyThat("#errorMessageLabel", (Label label) -> label.getText().equals("Username is taken"));
//     }

//     /**
//      * {@link RegisterController#handleBack}
//      * Tests the behavior of the "Back" button during the registration process.
//      * Verifies the transition from entering the name and date of birth to the register screen.
//      */
//     @Test
//     public void testHandleBack() {
//         clickOn("#RegisterButton1");

//         WaitForAsyncUtils.waitForFxEvents();

//         clickOn("#Back");
//         WaitForAsyncUtils.waitForFxEvents();

//         verifyThat("#RegisterButton1", NodeMatchers.isVisible());
//         verifyThat("#LogInButton1", NodeMatchers.isVisible());

//         verifyThat("#nameTextField", NodeMatchers.isInvisible());
//         verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
//     }


//     /**
//      * {@link RegisterController#handleBack2}
//      * Tests the behavior of the other "Back" button during the registration process.
//      * Verifies the transition from the username and password to the name and birthdate view.
//     */
//     @Test
//     public void testHandleBack2() {
//         clickOn("#RegisterButton1");

//         clickOn("#nameTextField").write("Kari Olsen");
//         DatePicker birthdayPicker = lookup("#birthdayPicker").query();
//         interact(() -> birthdayPicker.setValue(LocalDate.of(2003, 1, 22)));

//         clickOn("#NextButton");

//         verifyThat("#usernameTextField", NodeMatchers.isVisible());
//         verifyThat("#passwordTextField", NodeMatchers.isVisible());

//         clickOn("#Back2");
//         verifyThat("#nameTextField", NodeMatchers.isVisible());
//         verifyThat("#birthdayPicker", NodeMatchers.isVisible());
//     }


//     /**
//      * {@link RegisterController#handleLogin(javafx.event.ActionEvent)}
//      * {@link RegisterController#handleLoginOption()}
//      *
//      * Tests a successful login by entering valid username and password.
//      *
//      * <li>@throws IOException if an error occurs during the login process.
//     */
//     @Test
//     public void testLogInSuccess() throws IOException {
//         testStorageWorker.saveProfile(new Profile("Kari Olsen", 20, "KariO", "hei123"));

//         clickOn("#LogInButton1");

//         clickOn("#usernameTextField").write("KariO");
//         clickOn("#passwordTextField").write("hei123");
//         clickOn("#LogInButton2");

//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#greetingLabel", NodeMatchers.isVisible());
//     }

//     /**
//      * {@link RegisterController#handleLogin(javafx.event.ActionEvent)}
//      * {@link RegisterController#handleLoginOption()}
//      *
//      * Tests login failure by attempting to use invalid an username and password and a blank field.
//      *
//      * <li>@throws IOException if an error occurs during the login process.</li>
//     */
//     @Test
//     public void testLogInFailiure() throws IOException {
//         testStorageWorker.saveProfile(new Profile("Kari Olsen", 20, "KariO", "123"));
//         Platform.runLater(() -> {
//           clickOn("#LogInButton1");
//           WaitForAsyncUtils.waitForFxEvents();
//         });
//         WaitForAsyncUtils.waitForFxEvents();

//         clickOn("#LogInButton2");
//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#errorMessageLabel", (Label label) ->
//           label.getText().equals("Username and/or password can not be null."));

//         clickOn("#usernameTextField").write("KariOl");
//         clickOn("#passwordTextField").write("hei123");
//         clickOn("#LogInButton2");
//         verifyThat("#errorMessageLabel", (Label label) -> label.getText()
//           .equals("The provided profile does not exist."));

//         clickOn("#usernameTextField").doubleClickOn().write("KariO");
//         clickOn("#LogInButton2");
//         WaitForAsyncUtils.waitForFxEvents();
//         verifyThat("#errorMessageLabel", (Label label) ->
//           label.getText().equals("Username and password does not match"));
//     }

//   /**
//    * Deletes the test file "testFile.json" from the local system after each test
//    * method so that the environment is reset.
//    */
//   @AfterEach
//   public void clearFile() {
//     try {
//       Path testFilePath = Paths.get(System.getProperty("user.home"), "testFile.json");
//       Files.deleteIfExists(testFilePath);
//     } catch (Exception e) {
//       System.out.println("failed to delete test file.");
//     }

//   }

// }
