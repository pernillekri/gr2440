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

        storageWorker = new PlantTrackerPersistence();
        tracker = storageWorker.loadTracker();
        currentProfile = CurrentProfileInfo.getProfile();

        errorLabel.setVisible(false);
        nameLabel.setText(currentProfile.getFullName() + ", " + currentProfile.getAge());
        nameTextField.setText(currentProfile.getFullName());
        usernameField.setText(currentProfile.getUsername());
        passwordField.setText(currentProfile.getPassword());
    }

    public void activateButton() {
        profileButton.setId("activeNavigationButton");
    }

    @FXML
    public void handleSave(){
        if(nameTextField.getText()!=currentProfile.getFullName()){
            try{currentProfile.setFullName(nameTextField.getText());
            }
            catch (IllegalArgumentException e){
                errorLabel.setText(e.getLocalizedMessage());
            }
            //TODO
            //change fullname
        }
        if(usernameField.getText()!=currentProfile.getUsername()){
            //TODO
            //change username
        }
        
        updateNameLabel();
        
    }

    public void updateNameLabel(){
        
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


    // @FXML
    // private
}
