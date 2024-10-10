package ui;

import java.io.IOException;

import core.CurrentProfileInfo;
import core.PlantTracker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import json.PlantTrackerPersistence;

public class HomePageController extends SceneController{

  private PlantTracker tracker;
  private PlantTrackerPersistence storageWorker;

  @FXML
  private Button upcomingButton, todayButton, myPlantsButton, profileButton, homeButton;

  @FXML
  private Label tasksLabel, taskDescriptionLabel, greetingLabel;

  @FXML
  private Pane taskPane, navigationPane;

    @FXML
  public void initialize() {
    storageWorker = new PlantTrackerPersistence();
    tracker = storageWorker.loadTracker();
    String name = CurrentProfileInfo.getProfile().getFirstName();
    greetingLabel.setText("Hello " + name + ",");


    activateButton();
      
  }

  public void activateButton() {
    homeButton.setId("activeNavigationButton");
  }

  public void deactivateButton() {
    homeButton.setId(null);
  }

  @FXML
  public void switchToMyPlants(ActionEvent event){
    try {
      //deactivateButton();
      switchToScene(event, "PlantPage.fxml");

    } catch (IOException ioe) {
      ioe.printStackTrace();
    }
    
  }

  @FXML
  public void switchToProfile(ActionEvent event){
    try {
      //deactivateButton();
      switchToScene(event, "ProfilePage.fxml");

    } catch (IOException ioe) {
      ioe.printStackTrace();
    }
    
  }

  public PlantTracker getTracker(){
    return tracker;
}


}
