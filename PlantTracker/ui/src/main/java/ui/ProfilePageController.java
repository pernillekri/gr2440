package ui;

import java.io.IOException;

import core.PlantTracker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import json.PlantTrackerPersistence;


public class ProfilePageController extends SceneController {


    private PlantTrackerPersistence storageWorker;
    private PlantTracker tracker;


    @FXML
    private Button myPlantsButton, profileButton, homeButton, saveButton;

    @FXML
    private Label nameLabel;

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
    }

    public void activateButton() {
        profileButton.setId("activeNavigationButton");
    }

    @FXML
    public void handleSave(){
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
