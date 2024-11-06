package ui;

import java.io.IOException;

import core.PlantTracker;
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
 * <p>This class manages the registration and login process for new and existing users.
 * It allows users to create a profile by providing their name and birthday, and later setting
 * a username and password.</p>
 */
public class RegisterController extends SceneController {

    private PlantTracker tracker;
    private PlantTrackerPersistence storageWorker;
    private Profile profileInProgress;

    /**
     * Sets the PlantTracker instance for this RegisterController.
     * Only used for testing to be able to make dummy-controllers.
     *
     * <li>@param tracker the PlantTracker instance to be set.
     *
     * <li>@throws IllegalArgumentException if the provided tracker is null.
    */
    public void setTracker(PlantTracker tracker) {
        if (tracker == null) {
            throw new IllegalArgumentException("Tracker cannot be null");
        }
        this.tracker = tracker;
    }

    @FXML
    private Label description;
    @FXML
    private Label nameLabel;
    @FXML
    private Label ageLabel;
    @FXML
    private Label PasswordLabel;
    @FXML
    private Label UsernameLabel;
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
    private Button RegisterButton1;
    @FXML
    private Button RegisterButton2;
    @FXML
    private Button LogInButton1;
    @FXML
    private Button LogInButton2;
    @FXML
    private Button NextButton;
    @FXML
    private Button Back;
    @FXML
    private Button Back2;
    @FXML
    private RadioButton enableRemote;

    /**
     * Initializes the register and login scene components.
     *
     * <p>This method sets the visibility of various UI elements to present
     * the registration or login options to the user.
     * It also initializes the PlantTracker and loads stored profiles if available.</p>
     */
    @FXML
    void initialize() {
        // storageWorker = new JsonPlantTrackerPersistence();
        // try {
        //     tracker = storageWorker.loadTracker();
        // } catch (IOException e) {
        //     // TODO Auto-generated catch block
        //     e.printStackTrace();
        // }
        // //System.out.println(tracker);

        nameLabel.setVisible(false);
        ageLabel.setVisible(false);
        errorMessageLabel.setVisible(false);
        usernameTextField.setVisible(false);
        passwordTextField.setVisible(false);

        UsernameLabel.setVisible(false);
        PasswordLabel.setVisible(false);
        NextButton.setVisible(false);

        RegisterButton1.setVisible(true);
        RegisterButton1.setLayoutX(169);
        RegisterButton1.setLayoutY(200);

        LogInButton1.setVisible(true);
        LogInButton1.setLayoutX(111);
        LogInButton1.setLayoutY(200);

        RegisterButton2.setVisible(false);
        LogInButton2.setVisible(false);

        Back.setVisible(false);
        birthdayPicker.setVisible(false);
        nameTextField.setVisible(false);

        description.setVisible(false);

    }

    @FXML
    public void setLocalMode() {
        App.localMode = !enableRemote.isSelected();
    }

    @FXML
    public PlantTrackerPersistence setStorage() {
        return App.getPlantTrackerPersistence();
    }

    /**
     * Handles the option for the user to register a new account.
     *
     * <p>This method updates the UI to present the registration form where users can enter
     * their name, birthday, and to set a username and password.</p>
     */
    public void handleRegisterOption() {
        setLocalMode();
        storageWorker = setStorage();
        try {
            tracker = storageWorker.loadTracker();
        } catch (IOException e) {
            e.printStackTrace();
        }

        enableRemote.setVisible(false);
        
        RegisterButton1.setVisible(false);
        LogInButton1.setVisible(false);

        RegisterButton2.setVisible(false);
        birthdayPicker.setVisible(true);
        nameTextField.setVisible(true);
        Back.setVisible(true);

        nameLabel.setVisible(true);
        ageLabel.setVisible(true);

        NextButton.setVisible(true);



        setDescription("Please make your profile");
        description.setVisible(true);
    }

    /**
     * Handles the option for the user to log in.
     *
     * <p>This method updates the UI to display login fields
     * where users can input their username and password.</p>
     */
    public void handleLoginOption() {
        setLocalMode();
        storageWorker = setStorage();
        try {
            tracker = storageWorker.loadTracker();
        } catch (IOException e) {
            e.printStackTrace();
        }

        enableRemote.setVisible(false);

        errorMessageLabel.setVisible(false);
        RegisterButton1.setVisible(false);
        LogInButton1.setVisible(false);

        LogInButton2.setVisible(true);

        UsernameLabel.setVisible(true);
        PasswordLabel.setVisible(true);
        usernameTextField.setVisible(true);
        passwordTextField.setVisible(true);

        UsernameLabel.setVisible(true);
        PasswordLabel.setVisible(true);
        usernameTextField.setVisible(true);
        passwordTextField.setVisible(true);

        Back.setVisible(true);

        setDescription("Please log in");
        description.setVisible(true);
    }

    /**
     * Handles the next button click after entering basic profile information.
     *
     * <p>This method validates the user's name and birthday input,
     * and if valid, proceeds to the next step
     * where the user can set their username and password.</p>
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

            UsernameLabel.setVisible(true);
            PasswordLabel.setVisible(true);
            usernameTextField.setVisible(true);
            passwordTextField.setVisible(true);

            Back.setVisible(false);
            Back2.setVisible(true);

            NextButton.setVisible(false);

            RegisterButton2.setVisible(true);

        }

    }

    /**
     * Handles the registration process after the user has entered their username and password.
     *
     * <li> @param event the event triggered by clicking the "Register" button.
     */
    public void handleRegister(ActionEvent event) {
        try {
            //System.out.println(tracker);

            profileInProgress.setUsername(usernameTextField.getText());
            profileInProgress.setPassword(passwordTextField.getText());

            tracker.localSaveProfile(profileInProgress);
            storageWorker.saveProfile(profileInProgress);

            System.out.println(UserToken.getToken());

            switchToScene(event, "HomePage.fxml");


        } catch (IllegalArgumentException iae) {
            errorMessageLabel.setText(iae.getLocalizedMessage());
            errorMessageLabel.setVisible(true);

        } catch (IOException ioe) {
            ioe.printStackTrace();

        } catch (NullPointerException npe) {
            System.out.println(npe.getMessage());
            errorMessageLabel.setText("Please enter username and password");
            errorMessageLabel.setVisible(true);
        }
    }

    /**
     * Handles the login process by validating the entered username and password.
     *
     * <p>If the credentials match an existing profile,
     * the user is logged in and redirected to the home page.</p>
     *
     * <li> @param event the event triggered by clicking the "Login" button.
     */
    public void handleLogin(ActionEvent event) {
        try {

            String username = usernameTextField.getText();
            String password = passwordTextField.getText();

            System.out.println(tracker);

            Profile profile = tracker.getProfiles().stream()
                    .filter(p -> p.getUsername().equals(username))
                    .findAny()
                    .orElse(null);

            if (profile == null) {
                throw new IllegalArgumentException("User not found");
            } else if (!password.equals(profile.getPassword())) {
                throw new IllegalArgumentException("Username and password does not match");
            } else {
                profile.setUsername(username);
                profile.setPassword(password);

                UserToken.setToken(profile.getToken());
            }

            switchToScene(event, "HomePage.fxml");

        } catch (IllegalArgumentException iae) {
            errorMessageLabel.setText(iae.getLocalizedMessage());
            errorMessageLabel.setVisible(true);
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }


    /**
     * Handles the back button action to reset the scene to its initial state.
     */
    public void handleBack() {
        initialize();
    }


    /**
     * Handles the back button action when navigating between profile creation steps.
     * 
     * <p>Allows the user to return to the profile creation 
     * step from the username and password entry step.</p>
     */
    public void handleBack2() {

        RegisterButton2.setVisible(false);
        birthdayPicker.setVisible(true);
        nameTextField.setVisible(true);

        Back2.setVisible(false);
        Back.setVisible(true);

        nameLabel.setVisible(true);
        ageLabel.setVisible(true);

        NextButton.setVisible(true);

        setDescription("Please make your profile");

        description.setVisible(true);

        UsernameLabel.setVisible(false);
        PasswordLabel.setVisible(false);
        usernameTextField.setVisible(false);
        passwordTextField.setVisible(false);

        NextButton.setVisible(true);

        RegisterButton2.setVisible(false);
    }

    /**
     * Sets the description label text on the registration or login screen.
     * 
     * <li> @param text the description text to be displayed.
     */
    public void setDescription(String text) {
        description.setText(text);
    }

}
