package ui;

import java.io.IOException;

import core.CurrentProfileInfo;
import core.PlantTracker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

/**
 * Controller class for the HomePage view.
 * 
 * <p>This class handles user interactions on the home page and manages 
 * navigation between different views.
 * It updates the greeting label with the current user's name and 
 * allows the user to switch to the "My Plants" and "Profile" pages.</p>
 * 
 */
public class HomePageController extends SceneController {

    private PlantTracker tracker;

    @FXML
    private Button upcomingButton;

    @FXML
    private Button todayButton;

    @FXML
    private Button myPlantsButton;

    @FXML
    private Button profileButton;

    @FXML
    private Button homeButton;

    @FXML
    private Label tasksLabel;

    @FXML
    private Label taskDescriptionLabel;

    @FXML
    private Label greetingLabel;

    @FXML
    private Pane taskPane;

    @FXML
    private Pane navigationPane;

    /**
     * Initializes the home page controller.
     * 
     * <p>
     * This method is called automatically when the FXML is loaded. It sets up the
     * initial view,
     * including displaying a greeting message with the current user's first name
     * and activating
     * the navigation button for the home page.
     * </p>
     */
    @FXML
    public void initialize() {
        String name = CurrentProfileInfo.getProfile().getFirstName();
        greetingLabel.setText("Hello " + name + ",");

        activateButton();
        
    }

    /**
     * Activates the "Home" button in the navigation pane.
     * 
     * <p>Sets the ID of the home button to "activeNavigationButton".</p>
     */
    public void activateButton() {
        homeButton.setId("activeNavigationButton");
    }

    /**
     * Deactivates the "Home" button in the navigation pane.
     * 
     * <p>This method removes the ID from the home button.</p>
     */
    public void deactivateButton() {
        homeButton.setId(null);
    }

    /**
     * Switches the scene to the "My Plants" page.
     * 
     * <p>When the user clicks the "My Plants" button, it changes the current scene to
     * the plant page ("PlantPage.fxml").</p>
     * 
     * <li> @param event the action event triggered by clicking 
     *                   the "My Plants" button
     */
    @FXML
    public void switchToMyPlants(ActionEvent event) {
        try {
            //deactivateButton();
            switchToScene(event, "PlantPage.fxml");

        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
      
    }

    /**
     * Switches the scene to the "Profile" page.
     * 
     * <p>When the user clicks the "Profile" button, it changes the current scene to
     * the user's profile page ("ProfilePage.fxml").</p>
     * 
     * <li> @param event the action event triggered by clicking the "Profile" button
     */
    @FXML
    public void switchToProfile(ActionEvent event) {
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
