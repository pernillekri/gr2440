package ui;

import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

import core.Plant;
import core.Profile;
import core.UserToken;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import json.PlantTrackerPersistence;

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

    private PlantTrackerPersistence storageWorker;
    private Profile currentProfile;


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
    private VBox taskBox;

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
        activateButton();
        loadStorageWorker();
        if (UserToken.getToken()!=null){
            try {
                currentProfile = storageWorker.loadProfile(UserToken.getToken());
                String name = currentProfile.getFirstName();
                greetingLabel.setText("Hello " + name + ",");
                setUpTasks();
            } catch (IOException e) {
                greetingLabel.setText("Hello,");
                System.out.println("no current profile");
            } catch (IllegalArgumentException iae) {
                greetingLabel.setText("Hello,");
                System.out.println("Failed to load profile");
            }
        }
        else{
            greetingLabel.setText("Hello,");
            System.out.println("Failed to load profile");
        }
        greetingLabel.setVisible(true);
    }

    /**
     * Sets the storage worker field as the PlantTrackerPersistence.java object from App.java.
     */
    public void loadStorageWorker() {
        storageWorker = App.getPlantTrackerPersistence();
    }


    /**
     * Sets up the task list for the day.
     *
     * Generates checkboxes for plants that need watering today based on the
     * current day of the week. Each task is displayed as a checkbox, allowing
     * users to mark plants as watered. If no plants need watering today, a
     * "No plants need watering today" message is displayed.</p>
     */
    public void setUpTasks() {
        taskPane.getChildren().forEach(node -> {
            if ("taskBox".equals(node.getId())) {
                    ((VBox) node).getChildren().clear();
            }
        });
        LocalDate currentDate = LocalDate.now();
        DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
        String today = dayOfWeek.toString().substring(0, 1)
                        + dayOfWeek.toString().substring(1).toLowerCase();

        List<Plant> plants = currentProfile.getPlants();

        int tasknr = 1;

        for (Plant plant : plants) {
            if (plant.getWateringDays().contains(today)) {
                CheckBox checkBox = new CheckBox("Task" + tasknr);
                checkBox.setId(plant.getName() + "box");
                taskBox.getChildren().add(checkBox);
                checkBox.setText("Water " + plant.getName());
                checkBox.setVisible(true);
                tasknr += 1;
                checkBox.setOnAction(event -> taskInteract(event));
            }
        }
        if (tasknr == 1) {
            Label noTasksLabel = new Label("No plants need watering today.");
            taskPane.getChildren().add(noTasksLabel);
            noTasksLabel.setTranslateX(40);
            noTasksLabel.setTranslateY(20);
        }
    }

    /**
     * Handles interactions with task checkboxes.
     *
     * <p>When a task checkbox is selected, it updates the label to indicate
     * that the plant has been watered. Unchecking the box reverts the label
     * to its original state.</p>
     *
     * @param event the action event triggered by selecting or deselecting the checkbox
     */
    public void taskInteract(ActionEvent event) {
        CheckBox source = (CheckBox) event.getSource();
        if (source.isSelected()) {
            String name = source.getText().split(" ")[1];
            source.setText(name + " has been watered!");
        } else {
            String name = source.getText().split(" ")[0];
            source.setText("Water " + name);
        }
    }

    /**
     * Activates the "Home" button in the navigation pane.
     *
     * Sets the ID of the home button to "activeNavigationButton".
     */
    public void activateButton() {
        homeButton.setId("activeNavigationButton");
    }

    /**
     * Deactivates the "Home" button in the navigation pane.
     *
     * This method removes the ID from the home button.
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
     * @param event the action event triggered by clicking
     *                   the "My Plants" button
     */
    @FXML
    public void switchToMyPlants(ActionEvent event) {
        try {
            //deactivateButton();
            switchToScene(event, "PlantPage.fxml");

        } catch (IOException ioe) {
            System.out.println("Couldn't switch scene");
        }
    }

    /**
     * Switches the scene to the "Profile" page.
     *
     * When the user clicks the "Profile" button, it changes the current scene to
     * the user's profile page ("ProfilePage.fxml").
     *
     * @param event the action event triggered by clicking the "Profile" button
     */
    @FXML
    public void switchToProfile(ActionEvent event) {
        try {
            deactivateButton();
            switchToScene(event, "ProfilePage.fxml");

        } catch (IOException ioe) {
            System.out.println("Couldn't switch scene");
        }
    }

}