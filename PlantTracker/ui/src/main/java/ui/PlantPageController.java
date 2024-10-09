package ui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class PlantPageController extends SceneController{

  @FXML
  private Button myPlantsButton, profileButton, homeButton;

  @FXML
  public void initialize() {
    activateButton();
  }

  public void activateButton() {
    myPlantsButton.setId("activeNavigationButton");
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
  public void switchToProfile(ActionEvent event){
    try {
      switchToScene(event, "ProfilePage.fxml");

    } catch (IOException ioe) {
      ioe.printStackTrace();
      System.out.println("feil");
    }
  }
}
