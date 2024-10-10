package ui;

import java.io.IOException;

import core.CurrentProfileInfo;
import core.PlantTracker;
import core.Profile;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import json.PlantTrackerPersistence;

public class ProfilePageController extends SceneController {


    private PlantTrackerPersistence storageWorker;
    private PlantTracker tracker;
    private Profile currentProfile;


    @FXML
    private Button myPlantsButton, profileButton, homeButton, saveButton;

    @FXML
    private TextField nameTextField, usernameField, passwordField;

    @FXML
    private Label nameLabel, errorLabel;

    @FXML
    private Circle profilePictureCircle;

    @FXML
    private ImageView profilePicture;

    public ProfilePageController() {
        
    }

    @FXML
    public void initialize() {
        profilePicture.setImage(new Image("last ned (1).jpg"));
        profilePicture.setClip(profilePictureCircle);
        activateButton();

        loadTracker();

        tracker.setCurrentProfile(CurrentProfileInfo.getProfile());
        currentProfile = tracker.getCurrentProfile();

        errorLabel.setVisible(false);
        nameLabel.setText(currentProfile.getFullName() + ", " + currentProfile.getAge());
        nameTextField.setText(currentProfile.getFullName());
        usernameField.setText(currentProfile.getUsername());
        passwordField.setText(currentProfile.getPassword());
    }

    public void activateButton() {
        profileButton.setId("activeNavigationButton");
    }

    public void loadTracker(){
        storageWorker = new PlantTrackerPersistence();
        tracker = storageWorker.loadTracker();
    }

    @FXML
    public void handleSave(){
        errorLabel.setVisible(false);
        if(nameTextField.getText()!=currentProfile.getFullName()){
            try{currentProfile.setFullName(nameTextField.getText());
            }
            catch (IllegalArgumentException e){
                errorLabel.setText(e.getLocalizedMessage());
                errorLabel.setVisible(true);
            }
            
        }
        if(usernameField.getText()!=currentProfile.getUsername()){
            try{currentProfile.setUsername(usernameField.getText());
            }
            catch (IllegalArgumentException e){
                errorLabel.setText(e.getLocalizedMessage());
                errorLabel.setVisible(true);
            }

        }
        if(passwordField.getText()!=currentProfile.getPassword()){
            try{currentProfile.setPassword(passwordField.getText());
            }
            catch (IllegalArgumentException e){
                errorLabel.setText(e.getLocalizedMessage());
                errorLabel.setVisible(true);
            }
        }
        try{
            storageWorker.saveAllProfiles(tracker.getProfiles());
        }
        catch (Exception e){
            errorLabel.setText("Failed to save to file, changes won't be saved when you leave the app. Please try again.");
            errorLabel.setVisible(true);
        }
        updateNameLabel();
    }

    public void updateNameLabel(){
        nameLabel.setText(currentProfile.getFullName() + ", " + currentProfile.getAge());
    }

    @FXML
    public void switchToHome(ActionEvent event){
        try {
        switchToScene(event, "HomePage.fxml");

        } catch (IOException ioe) {
        ioe.printStackTrace();
        }
    }

    @FXML
    public void switchToMyPlants(ActionEvent event){
        try {
        switchToScene(event, "PlantPage.fxml");

        } catch (IOException ioe) {
        ioe.printStackTrace();
        }
    }

    public PlantTracker getTracker(){
        return tracker;
    }


    // @FXML
    // private

}
    

