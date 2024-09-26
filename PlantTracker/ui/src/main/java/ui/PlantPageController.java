package ui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class PlantPageController extends SceneController{

  @FXML
  public void initialize() {
      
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
