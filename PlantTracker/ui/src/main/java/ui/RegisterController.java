package ui;

import java.io.IOException;

import core.CurrentProfileInfo;
import core.PlantTracker;
import core.Profile;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import json.PlantTrackerPersistence;

public class RegisterController extends SceneController {

    private PlantTracker tracker;
    private PlantTrackerPersistence storageWorker;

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
    private Label description, nameLabel, ageLabel, PasswordLabel, UsernameLabel, errorMessageLabel;

    @FXML
    private DatePicker birthdayPicker;

    @FXML
    private TextField nameTextField, usernameTextField, passwordTextField;

    @FXML
    private Button RegisterButton1, RegisterButton2, LogInButton1, LogInButton2, NextButton, Back, Back2;

    @FXML
    void initialize() {
        storageWorker = new PlantTrackerPersistence();
        tracker = storageWorker.loadTracker();
        //System.out.println(tracker);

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

    public void handleRegisterOption() {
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

    public void handleLoginOption() {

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

    public void handleNextButton() {
        boolean next = true;

        try {
            Profile profile = new Profile(nameTextField.getText(), birthdayPicker.getValue());
    
            CurrentProfileInfo.setProfile(profile);
    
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

   
    public void handleRegister(ActionEvent event) {
        try {
            //System.out.println(tracker);
            
            CurrentProfileInfo.getProfile().setUsername(usernameTextField.getText());CurrentProfileInfo.getProfile().setPassword(passwordTextField.getText());

            tracker.localSaveProfile(CurrentProfileInfo.getProfile());
            storageWorker.saveProfile(CurrentProfileInfo.getProfile());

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

    public void handleLogin(ActionEvent event) {
        try {

            String username = usernameTextField.getText();
            String password = passwordTextField.getText();
            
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

                CurrentProfileInfo.setProfile(profile);
            }
            
            switchToScene(event, "HomePage.fxml");

        } catch (IllegalArgumentException iae) {
            errorMessageLabel.setText(iae.getLocalizedMessage());
            errorMessageLabel.setVisible(true);
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }

    }

    public void handleBack() {
        initialize();
    }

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

    public void setDescription(String text) {
        description.setText(text);
    }

    // public void setErrorMessage(String text){
    // errorMessageLabel.setText(text);
    // }

}
