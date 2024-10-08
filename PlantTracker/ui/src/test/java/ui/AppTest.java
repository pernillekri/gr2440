package ui;

import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.NodeMatchers;

import static org.testfx.api.FxAssert.verifyThat;

public class AppTest extends ApplicationTest {

    @Override
    public void start(Stage stage) throws Exception {
        App app = new App();
        app.start(stage);
    }

    @Test
    public void testAppStart() {
        verifyThat("#nameLabel", NodeMatchers.isInvisible());
        verifyThat("#ageLabel", NodeMatchers.isInvisible());
        verifyThat("#errorMessageLabel", NodeMatchers.isInvisible());
        verifyThat("#usernameTextField", NodeMatchers.isInvisible());
        verifyThat("#passwordTextField", NodeMatchers.isInvisible());
        
        verifyThat("#UsernameLabel", NodeMatchers.isInvisible());
        verifyThat("#PasswordLabel", NodeMatchers.isInvisible());
        verifyThat("#NextButton", NodeMatchers.isInvisible());

        verifyThat("#RegisterButton1", NodeMatchers.isVisible());

        verifyThat("#LogInButton1", NodeMatchers.isVisible());
        
        verifyThat("#RegisterButton2", NodeMatchers.isInvisible());
        verifyThat("#LogInButton2", NodeMatchers.isInvisible());
        
        verifyThat("#Back", NodeMatchers.isInvisible());
        verifyThat("#birthdayPicker", NodeMatchers.isInvisible());
        verifyThat("#nameTextField", NodeMatchers.isInvisible());

        verifyThat("#description", NodeMatchers.isInvisible());
    }
}
