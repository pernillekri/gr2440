package ui;

import java.io.IOException;

import core.Profile;
import core.UserToken;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import json.PlantTrackerPersistence;

/**
 * Controller class for handling user registration and login in the application.
 *
 * <p>
 * This class manages the registration and login process for new and existing
 * users.
 * It allows users to create a profile by providing their name and birthday, and
 * later setting
 * a username and password.
 * </p>
 */
public class RegisterController extends SceneController {

    private PlantTrackerPersistence storageWorker;
    private Profile profileInProgress;

    @FXML
    private Label description;
    @FXML
    private Label nameLabel;
    @FXML
    private Label ageLabel;
    @FXML
    private Label passwordLabel;
    @FXML
    private Label usernameLabel;
    @FXML
    private Label errorMessageLabel;
    @FXML
    private DatePicker birthdayPicker;

    @FXML
    private TextField nameTextField;
    @FXML
    private TextField usernameTextField;
    @FXML
    private TextField passwordTextField;
    @FXML
    private Button registerButton1;
    @FXML
    private Button registerButton2;
    @FXML
    private Button logInButton1;
    @FXML
    private Button logInButton2;
    @FXML
    private Button nextButton;
    @FXML
    private Button back;
    @FXML
    private Button back2;
    @FXML
    private RadioButton enableRemote;

    /**
     * Initializes the register and login scene components.
     *
     * <p>
     * This method sets the visibility of various UI elements to present
     * the registration or login options to the user.
     * It also initializes the PlantTracker and loads stored profiles if available.
     * </p>
     */
    @FXML
    void initialize() {
        enableRemote.setVisible(true);

        try {
            loadStorageWorker();
        } catch (Exception e) {
            System.out.println("Error loading PlantTrackerPersistence");
        }

        nameLabel.setVisible(false);
        ageLabel.setVisible(false);
        errorMessageLabel.setVisible(false);
        usernameTextField.setVisible(false);
        usernameTextField.setText("");
        passwordTextField.setVisible(false);
        passwordTextField.setText("");

        usernameLabel.setVisible(false);
        passwordLabel.setVisible(false);
        nextButton.setVisible(false);

        registerButton1.setVisible(true);
        registerButton1.setLayoutX(169);
        registerButton1.setLayoutY(200);

        logInButton1.setVisible(true);
        logInButton1.setLayoutX(111);
        logInButton1.setLayoutY(200);

        registerButton2.setVisible(false);
        logInButton2.setVisible(false);

        back.setVisible(false);
        back2.setVisible(false);
        birthdayPicker.setVisible(false);
        nameTextField.setVisible(false);

        description.setVisible(false);

    }

    /**
     * Sets the storage worker field as the PlantTrackerPersistence.java object from
     * App.java.
     */
    public void loadStorageWorker() {
        storageWorker = App.getPlantTrackerPersistence();
    }

    /**
     * Allows the users to decide between entering the app in local or remote mode
     * before logging in.
     */
    @FXML
    public void setLocalMode() {
        App.setLocalMode(!enableRemote.isSelected());
    }

    /**
     * Handles the option for the user to register a new account.
     *
     * <p>
     * This method updates the UI to present the registration form where users can
     * enter
     * their name, birthday, and to set a username and password.
     * </p>
     */
    public void handleRegisterOption() {
        setLocalMode();
        try {
            loadStorageWorker();
        } catch (Exception e) {
            System.out.println("Error loading PlantTrackerPersistence");
        }
        enableRemote.setVisible(false);

        registerButton1.setVisible(false);
        logInButton1.setVisible(false);

        registerButton2.setVisible(false);
        birthdayPicker.setVisible(true);
        nameTextField.setVisible(true);
        back.setVisible(true);

        nameLabel.setVisible(true);
        ageLabel.setVisible(true);

        nextButton.setVisible(true);

        setDescription("Please make your profile");
        description.setVisible(true);
    }

    /**
     * Handles the option for the user to log in.
     *
     * <p>
     * This method updates the UI to display login fields
     * where users can input their username and password.
     * </p>
     */
    public void handleLoginOption() {
        setLocalMode();
        try {
            loadStorageWorker();
        } catch (Exception e) {
            System.out.println("Error loading PlantTrackerPersistence");
        }

        enableRemote.setVisible(false);

        errorMessageLabel.setVisible(false);
        registerButton1.setVisible(false);
        logInButton1.setVisible(false);

        logInButton2.setVisible(true);

        usernameLabel.setVisible(true);
        passwordLabel.setVisible(true);
        usernameTextField.setVisible(true);
        passwordTextField.setVisible(true);

        back.setVisible(true);
        back2.setVisible(false);

        setDescription("Please log in");
        description.setVisible(true);
    }

    /**
     * Handles the next button click after entering basic profile information.
     *
     * <p>
     * This method validates the user's name and birthday input,
     * and if valid, proceeds to the next step
     * where the user can set their username and password.
     * </p>
     */
    public void handleNextButton() {
        boolean next = true;

        try {
            profileInProgress = new Profile(nameTextField.getText(), birthdayPicker.getValue());
            UserToken.setToken(profileInProgress.getToken());

        } catch (IllegalArgumentException iae) {
            next = false;
            errorMessageLabel.setText(iae.getLocalizedMessage());
            errorMessageLabel.setVisible(true);
        }
        if (next) {

            birthdayPicker.setVisible(false);
            nameTextField.setVisible(false);

            nameLabel.setVisible(false);
            ageLabel.setVisible(false);
            birthdayPicker.setVisible(false);
            nameTextField.setVisible(false);

            usernameLabel.setVisible(true);
            passwordLabel.setVisible(true);
            usernameTextField.setVisible(true);
            passwordTextField.setVisible(true);

            back.setVisible(false);
            back2.setVisible(true);

            nextButton.setVisible(false);

            registerButton2.setVisible(true);

        }

    }

    /**
     * Handles the registration process after the user has entered their username
     * and password.
     *
     * @param event the event triggered by clicking the "Register" button.
     */
    public void handleRegister(ActionEvent event) {
        try {
            if (usernameTextField.getText().isEmpty() || passwordTextField.getText().isEmpty()) {
                throw new IllegalArgumentException("Please enter username and password");
            }

            if (storageWorker.profileExists(usernameTextField.getText())) {
                errorMessageLabel.setText("Username is taken");
                errorMessageLabel.setVisible(true);
            } else {
                profileInProgress.setUsername(usernameTextField.getText());
                profileInProgress.setPassword(passwordTextField.getText());

                storageWorker.saveProfile(profileInProgress);
                switchToScene(event, "HomePage.fxml");
            }
        } catch (IllegalArgumentException iae) {
            errorMessageLabel.setText(iae.getLocalizedMessage());
            errorMessageLabel.setVisible(true);

        } catch (IOException ioe) {
            System.out.println("Error saving profile");
        }
    }

    /**
     * Handles the login process by validating the entered username and password.
     *
     * <p>
     * If the credentials match an existing profile,
     * the user is logged in and redirected to the home page.
     * </p>
     *
     * @param event the event triggered by clicking the "Login" button.
     */
    public void handleLogin(ActionEvent event) {
        try {
            if (usernameTextField.getText().isEmpty() || passwordTextField.getText().isEmpty()) {
                throw new IllegalArgumentException("Please fill out all fields");
            }
            String username = usernameTextField.getText();
            String password = passwordTextField.getText();

            Profile profile = storageWorker.loadProfile(username, password);

            if (!password.equals(profile.getPassword())) {
                throw new IllegalArgumentException("Username and password does not match");
            } else {
                System.out.println("profile does exist");

                UserToken.setToken(profile.getToken());
            }
            switchToScene(event, "HomePage.fxml");
        } catch (IllegalArgumentException iae) {
            errorMessageLabel.setText(iae.getLocalizedMessage());
            errorMessageLabel.setVisible(true);
        } catch (IOException ioe) {
            System.out.println("Error loading profile");
        }
    }

    /**
     * Handles the back button action to reset the scene to its initial state.
     */
    public void handleBack() {
        initialize();
    }

    /**
     * Handles the back button action when navigating between profile creation
     * steps.
     *
     * <p>
     * Allows the user to return to the profile creation
     * step from the username and password entry step.
     * </p>
     */
    public void handleBack2() {

        registerButton2.setVisible(false);
        birthdayPicker.setVisible(true);
        nameTextField.setVisible(true);

        back2.setVisible(false);
        back.setVisible(true);

        nameLabel.setVisible(true);
        ageLabel.setVisible(true);

        nextButton.setVisible(true);

        setDescription("Please make your profile");

        description.setVisible(true);

        usernameLabel.setVisible(false);
        passwordLabel.setVisible(false);
        usernameTextField.setVisible(false);
        passwordTextField.setVisible(false);

        nextButton.setVisible(true);

        registerButton2.setVisible(false);
    }

    /**
     * Sets the description label text on the registration or login screen.
     *
     * @param text the description text to be displayed.
     */
    public void setDescription(String text) {
        description.setText(text);
    }

}
