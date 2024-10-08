// package ui;

// import java.io.IOException;
// import org.junit.jupiter.api.Test;
// import org.testfx.framework.junit5.ApplicationTest;
// import org.testfx.matcher.base.NodeMatchers;
// import org.testfx.util.WaitForAsyncUtils;

// import core.CurrentProfileInfo;
// import core.Profile;

// import static org.testfx.api.FxAssert.verifyThat;

// import javafx.fxml.FXMLLoader;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.DatePicker;
// import javafx.scene.control.Label;
// import javafx.scene.input.KeyCode;
// import javafx.stage.Stage;
// import java.time.LocalDate;

// public class RegisterTest extends ApplicationTest {

//     private SceneController controller;
//     private Parent root;

//     // private Profile profile = new Profile("Siri Skjørestad", 21, "Siri", "hei123");
    
//     @Override
//     public void start(Stage stage) throws IOException {
//         // CurrentProfileInfo.setProfile(profile);
//         FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("Register.fxml"));
//         root = fxmlLoader.load();
//         controller = fxmlLoader.getController();
//         stage.setScene(new Scene(root));
//         stage.show();
//     }

//     //Test if correct buttons are showing in initial view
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
//         verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
//         verifyThat("#nameTextField", NodeMatchers.isInvisible());

//         verifyThat("#description", NodeMatchers.isInvisible());
//     }

//     //Test if correct buttons are showing in register view
//     @Test
//     public void testRegisterView() {
//         clickOn("#RegisterButton1");
        
//         verifyThat("#RegisterButton1", NodeMatchers.isInvisible());
//         verifyThat("#LogInButton1", NodeMatchers.isInvisible());
        
//         verifyThat("#RegisterButton2", NodeMatchers.isInvisible());
//         verifyThat("#birthdayPicker", NodeMatchers.isVisible());
//         verifyThat("#nameTextField", NodeMatchers.isVisible());
//         verifyThat("#Back", NodeMatchers.isVisible());

//         verifyThat("#nameLabel", NodeMatchers.isVisible());
//         verifyThat("#ageLabel", NodeMatchers.isVisible());

//         verifyThat("#description", (Label label) -> label.getText().equals("Please make your profile"));
//         verifyThat("#description", NodeMatchers.isVisible());
//     }
    
// //     //Test if correct buttons are showing in login view
//     @Test
//     public void testLoginView() {
//         clickOn("#LogInButton1");
        
//         verifyThat("#errorMessageLabel", NodeMatchers.isInvisible());
//         verifyThat("#RegisterButton1", NodeMatchers.isInvisible());
//         verifyThat("#LogInButton1", NodeMatchers.isInvisible());
        
        
//         verifyThat("#LogInButton2", NodeMatchers.isVisible());

//         verifyThat("#UsernameLabel", NodeMatchers.isVisible());
//         verifyThat("#PasswordLabel", NodeMatchers.isVisible());
//         verifyThat("#usernameTextField", NodeMatchers.isVisible());
//         verifyThat("#passwordTextField", NodeMatchers.isVisible());

//         verifyThat("#Back", NodeMatchers.isVisible());
        
//         // verifyThat("#description", (Label label) -> label.getText().equals("Please Log in"));
//         verifyThat("#description", NodeMatchers.isVisible());
//     }

// //     //Test register success
//     @Test
//     public void testHandleRegisterSuccess() {
//         clickOn("#RegisterButton1");

//         clickOn("#nameTextField").write("Siri Skjørestad");

//         DatePicker birthdayPicker = lookup("#birthdayPicker").query();
//         interact(() -> birthdayPicker.setValue(LocalDate.of(2003, 1, 22)));

//         clickOn("#NextButton");

//         // Wait for UI events to process
//         WaitForAsyncUtils.waitForFxEvents();

//         verifyThat("#usernameTextField", NodeMatchers.isVisible());

//         clickOn("#usernameTextField").write("Siri");
//         clickOn("#passwordTextField").write("hei123");

//         clickOn("#RegisterButton2");

//         // verifyThat("#errorMessageLabel", (Label label) -> !label.isVisible());
//     }
    
//     //Test register failiure
//     @Test
//     public void testHandleRegisterFailiure() {
//         clickOn("#RegisterButton1");
        
//         clickOn("#nameTextField").write("Siri123");
//         clickOn("#birthdayPicker").type(KeyCode.ENTER);
        
//         clickOn("#NextButton");
        
//         verifyThat("#errorMessageLabel", (Label label) -> label.isVisible());
//     }
    
//     //Test next button
//     @Test
//     public void testHandleNextButton() {
//         clickOn("#RegisterButton1");

//         clickOn("#nameTextField").write("Siri Skjørestad");
        
//         DatePicker birthdayPicker = lookup("#birthdayPicker").query();
//         interact(() -> birthdayPicker.setValue(LocalDate.of(2003, 1, 22)));
        
//         clickOn("#NextButton");

//         WaitForAsyncUtils.waitForFxEvents();

//         verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
//         verifyThat("#nameTextField", NodeMatchers.isInvisible());

//         verifyThat("#nameLabel", NodeMatchers.isInvisible());
//         verifyThat("#ageLabel", NodeMatchers.isInvisible());
        
//         verifyThat("#UsernameLabel", NodeMatchers.isVisible());
//         verifyThat("#PasswordLabel", NodeMatchers.isVisible());
//         verifyThat("#usernameTextField", NodeMatchers.isVisible());
//         verifyThat("#passwordTextField", NodeMatchers.isVisible());
        
//         verifyThat("#NextButton", NodeMatchers.isInvisible());

//         verifyThat("#RegisterButton2", NodeMatchers.isVisible());

//     }

//     // @Test
//     // public void testHandleBack() {
//     //     clickOn("#RegisterButton1");
        
//     //     clickOn("#Back");
        
//     //     verifyThat("#RegisterButton1", NodeMatchers.isVisible()); 
//     //     verifyThat("#LogInButton1", NodeMatchers.isVisible());

//     //     verifyThat("#nameTextField", NodeMatchers.isInvisible());
//     //     verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
//     // }
    
//     // @Test
//     // public void testHandleBack2() {
//     //     clickOn("#LogInButton1");
        
//     //     clickOn("#Back");
        
//     //     verifyThat("#RegisterButton1", NodeMatchers.isVisible()); 
//     //     verifyThat("#LogInButton1", NodeMatchers.isVisible());

//     //     verifyThat("#nameTextField", NodeMatchers.isInvisible());
//     //     verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
//     // }


//     //Test login success
//     @Test
//     public void testLogInSuccess() throws IOException {
//         clickOn("#LogInButton1");
        
//         clickOn("#usernameTextField").write("Siri");
//         clickOn("#passwordTextField").write("hei123");

//         clickOn("#LogInButton2");
        
//         //Errormessage when running test: user not found
//         // verifyThat("#errorMessageLabel", (label) -> !label.isVisible());
//     }
    
// //     //Test login failiure
// //     @Test
// //     public void testLogInFailiure() {
// //         clickOn("#LogInButton1");
        
// //         //Try to log in without writing a name or age
// //         clickOn("#LogInButton2");
        
// //         verifyThat("#errorMessageLabel", (label) -> label.isVisible());

//     // }
//     //Can also do the same with invalid name or password :)



// }
