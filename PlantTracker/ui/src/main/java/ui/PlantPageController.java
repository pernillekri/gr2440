package ui;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

/**
 * Controller class for the PlantPage view.
 * 
 * <p>This class handles user interactions on the plant page and manages navigation 
 * between different views such as the home page and the profile page.</p>
 * 
 */
public class PlantPageController extends SceneController {

    @FXML
    private Button myPlantsButton;
    @FXML
    private Button profileButton;
    @FXML
    private Button homeButton;

    /**
   * Initializes the plant page controller.
   * 
   * <p>
   * This method is called automatically when the app is loaded. It activates the
   * "My Plants" button to visually indicate that the user is currently on the
   * plant page.
   * </p>
   */
    @FXML
    public void initialize() {
        activateButton();
    }

    /**
     * Activates the "My Plants" button in the navigation pane.
     * 
     * <p>This method sets the ID of the "My Plants" button to "activeNavigationButton".</p>
     */
    public void activateButton() {
        myPlantsButton.setId("activeNavigationButton");
    }

    /**
     * Switches the scene to the "Home" page.
     * 
     * <p>This method is triggered when the user clicks the "Home" button. It changes 
     * the current scene to the home page ("HomePage.fxml").</p>
     * 
     * <li> @param event the action event triggered by clicking the "Home" button
     */
    @FXML
    public void switchToHome(ActionEvent event) {
        try {
            switchToScene(event, "HomePage.fxml");

        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    /**
     * Switches the scene to the "Profile" page.
     * 
     * <p>This method is triggered when the user clicks the "Profile" button. It changes 
     * the current scene to the user's profile page ("ProfilePage.fxml").</p>
     * 
     * <li> @param event the action event triggered by clicking the "Profile" button
     */
    @FXML
    public void switchToProfile(ActionEvent event) {
        try {
            switchToScene(event, "ProfilePage.fxml");

        } catch (IOException ioe) {
            ioe.printStackTrace();
            System.out.println("feil");
        }
    }
}
