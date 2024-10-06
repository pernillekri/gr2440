package ui;

import java.io.IOException;
import ui.RegisterController;
import core.PlantTracker;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;
import static org.testfx.api.FxAssert.verifyThat;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.DatePicker;
import java.time.LocalDate;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

public class RegisterTest extends ApplicationTest{

    private SceneController controller;
    private Parent root;

    // @Mock
    // private PlantTracker mockPlantTracker;

    // @InjectMocks
    // private RegisterController registerController;
    
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("Register.fxml"));
        root = fxmlLoader.load();
        controller = fxmlLoader.getController();
        stage.setScene(new Scene(root));
        stage.show();
    }

    // @BeforeEach
    // public void setUp() {
    //     PlantTracker plantTracker = new PlantTracker();

    //     RegisterController registerController = new RegisterController();
    //     registerController.initialize();
    // }

    public Parent getRootNode() {
        return root;
    }

    //Test if correct buttons are showing in initial view
    @Test
    public void testInitialView() {
        verifyThat("#nameLabel", NodeMatchers.isInvisible());
        verifyThat("#ageLabel", NodeMatchers.isInvisible());
        verifyThat("#errorMessageLabel", NodeMatchers.isInvisible());

        verifyThat("#RegisterButton1", NodeMatchers.isVisible());

        verifyThat("#LogInButton1", NodeMatchers.isVisible());
        
        verifyThat("#RegisterButton2", NodeMatchers.isInvisible());
        verifyThat("#LogInButton2", NodeMatchers.isInvisible());
        
        verifyThat("#Back", NodeMatchers.isInvisible());
        verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
        verifyThat("#nameTextField", NodeMatchers.isInvisible());

        verifyThat("#description", NodeMatchers.isInvisible());
    }

    //Test if correct buttons are showing in register view
    @Test
    public void testRegisterView() {
        clickOn("#RegisterButton1");
        
        verifyThat("#RegisterButton1", NodeMatchers.isInvisible());
        verifyThat("#LogInButton1", NodeMatchers.isInvisible());
        
        verifyThat("#RegisterButton2", NodeMatchers.isVisible());
        verifyThat("#birthdayPicker", NodeMatchers.isVisible());
        verifyThat("#nameTextField", NodeMatchers.isVisible());
        verifyThat("#Back", NodeMatchers.isVisible());

        verifyThat("#nameLabel", NodeMatchers.isVisible());
        verifyThat("#ageLabel", NodeMatchers.isVisible());

        verifyThat("#description", (Label label) -> label.getText().equals("Please make your profile"));
        verifyThat("#description", NodeMatchers.isVisible());
    }
    
    //Test if correct buttons are showing in login view
    @Test
    public void testLoginView() {
        clickOn("#LogInButton1");
        
        verifyThat("#RegisterButton1", NodeMatchers.isInvisible());
        verifyThat("#LogInButton1", NodeMatchers.isInvisible());
        
        
        verifyThat("#LogInButton2", NodeMatchers.isVisible());
        verifyThat("#nameTextField", NodeMatchers.isVisible());
        verifyThat("#Back", NodeMatchers.isVisible());
        
        verifyThat("#nameLabel", NodeMatchers.isVisible());
        
        verifyThat("#description", (Label label) -> label.getText().equals("Please Log in"));
        verifyThat("#description", NodeMatchers.isVisible());
    }

    @Test
    public void testHandleRegisterSuccess() {
        clickOn("#RegisterButton1");

        clickOn("#nameTextField").write("Siri Skjørestad");
        clickOn("#birthdayPicker").write("22.01.2003");
        
        // clickOn("#RegisterButton2");
        
        //Remains: test if switchToScene works

        //Test if profile gets created
        verifyThat("#errorMessageLabel", (label) -> !label.isVisible());
    }
    
    @Test
    public void testHandleRegisterFailiure() {
        clickOn("#RegisterButton1");
        
        clickOn("#nameTextField").write("Siri123");
        clickOn("#birthdayPicker").type(KeyCode.ENTER);
        
        clickOn("#RegisterButton2");
        
        verifyThat("#errorMessageLabel", (label) -> label.isVisible());
        //Test if different error messages show up
    }
    
    @Test
    public void testHandleBack() {
        clickOn("#RegisterButton1");
        
        clickOn("#Back");
        
        testInitialView();
    }
    
    @Test
    public void testLogInSuccess() {
        clickOn("#LogInButton1");
        
        clickOn("#nameTextField").write("Siri Skjørestad");

        //Remains: test switchtoscene
        
        verifyThat("#errorMessageLabel", (label) -> !label.isVisible());
    }
    
    @Test
    public void testLogInFailiure() {
        clickOn("#LogInButton1");
        
        //Try to log in without writing a name or age
        clickOn("#LogInButton2");
        
        verifyThat("#errorMessageLabel", (label) -> label.isVisible());

    }

}
