package ui;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.testfx.api.FxAssert.verifyThat;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;

import javafx.stage.Stage;
import json.RemotePlantTrackerPersistence;



/**
 * {@see ui.App}
 * Test class for verifying the initial state of the Register.fxml view when the app starts.
 * This class uses the TestFX framework to simulate user interaction with GUI elements
 * and JUnit 5 to run the tests.
*/
public class AppTest extends ApplicationTest {

    /**
     * Starts the application by loading the "Register.fxml" file and setting up the stage.
     * This method is executed before each test.
     *
     * <li> @param stage The JavaFX Stage used to set up the application scene.
     * <li> @throws Exception if an error occurs during the loading of
     *                        the FXML file or application startup.

     * <li> @author Siri Skjørestad
     * <li> @author Jessica Liu
    */
    @Override
    public void start(Stage stage) throws Exception {
        App app = new App();
        app.start(stage);
    }

    /**
     * {@link App#start(Stage)}
     * Tests that correct GUI elements are visible when the application starts.
     * This method verifies that the correct labels and buttons are visible.
    */
    @Test
    public void testAppStart() {

        verifyThat("#nameLabel", NodeMatchers.isInvisible());
        verifyThat("#ageLabel", NodeMatchers.isInvisible());
        verifyThat("#errorMessageLabel", NodeMatchers.isInvisible());
        verifyThat("#usernameTextField", NodeMatchers.isInvisible());
        verifyThat("#passwordTextField", NodeMatchers.isInvisible());

        verifyThat("#usernameLabel", NodeMatchers.isInvisible());
        verifyThat("#passwordLabel", NodeMatchers.isInvisible());
        verifyThat("#nextButton", NodeMatchers.isInvisible());

        verifyThat("#registerButton1", NodeMatchers.isVisible());

        verifyThat("#logInButton1", NodeMatchers.isVisible());

        verifyThat("#registerButton2", NodeMatchers.isInvisible());
        verifyThat("#logInButton2", NodeMatchers.isInvisible());

        verifyThat("#back", NodeMatchers.isInvisible());
        verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
        verifyThat("#nameTextField", NodeMatchers.isInvisible());

        verifyThat("#description", NodeMatchers.isInvisible());
    }


    /**
     * {@link getPlantTrackerPersistence()}
     * Tests that the correct PlantTrackerPersistence object is returned by the App.java class according
     * to whether to user is in local or remote mode.
    */
    @Test
    public void testGetPlantTrackerPersistence() throws NoSuchFieldException,
    IllegalArgumentException, IllegalAccessException {
        App actualApp = new App();
        App mockApp = Mockito.spy(actualApp);
        Field field = App.class.getDeclaredField("localMode");
        field.setAccessible(true);
        field.set(mockApp, false);

        assertEquals(RemotePlantTrackerPersistence.class, App.getPlantTrackerPersistence().getClass());

        field.set(actualApp, true);
    }
}

