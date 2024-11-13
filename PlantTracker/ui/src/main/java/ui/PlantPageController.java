package ui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import core.Plant;
import core.Profile;
import core.UserToken;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import json.PlantTrackerPersistence;

/**
 * Controller class for the PlantPage view.
 *
 * <p>This class handles user interactions on the plant page and manages navigation
 *
 * <p>This class handles user interactions on the plant page and manages navigation
 * between different views such as the home page and the profile page.</p>
 *
 *
 */
public class PlantPageController extends SceneController {

    @FXML
    private Button addPlantButton, editButton, myPlantsButton, profileButton,
    homeButton, saveChangesButton, cancelButton, cancelButton2, savePlantButton, deleteButton, seeLessButton, seem;

    @FXML
    private Label plantNameLabel1, scientificNameLabel, waterDaysLabel, NameLabel, ageLabel, plantAgeLabel, daysLabel, errorLabel, errorLabel1, noPlantsLabel;

    @FXML
    private TextField changeNameField, changeAgeField, newNameField, speciesNameField, newAgeField;

    @FXML
    private MenuButton daysDropdownMenu, newDaysDropdownMenu;

    @FXML
    private Pane moreInfoPane;

    @FXML
    private AnchorPane newPlantAnchor, scrollPaneAnchor;

    private int layoutY = 148;
    private int currentLayoutY;
    private int plantNumber;
    private String plantToken;
    // private PlantTracker tracker;

    private PlantTrackerPersistence storageWorker;
    private Plant currentPlant;
    private Profile currentProfile;

    /**
   * Initializes the plant page controller.
   *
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
        loadStorageWorker();

                if (profile.getNumberOfPlants() == 0) {
                    noPlantsLabel.setVisible(true);
                } else {
                    profile.getPlants()
                    .stream()
                    .forEach(plant -> addPlantGraphics(plant));
                }
            } catch (IOException ioe) {
                System.out.println("error loading profile");
            } catch (Exception e) {
                errorLabel.setText("No user currently logged in.");
                errorLabel.setVisible(true);
            }
    }
    moreInfoPane.setVisible(false);
    }


    /**
   * Loads an instance of the interface PlantTrackerPersistence.
   *
   *
   * <p>
   * This method gets an instance of the PlantTrackerPersistence from the {@link App} class
   * and sets {@code storageworker} to this.
   * </p>
   */
    public void loadStorageWorker(){
        storageWorker=App.getPlantTrackerPersistence();
    }

    /**
     * Handles the clicking of the button seeMoreButton.
     *
     * <p>This method makes a pane with info about a particular plant
     * visible and makes other changes in the scene to accomodate this</p>
     *
     * @param ae the event triggered by clicking the "Login" button.
     */
    @FXML
    public void handleSeeMore(ActionEvent ae) {
        handleCancel();
        if (layoutY + 56 + 236 > 551 && !moreInfoPane.isVisible()) {
            scrollPaneAnchor.setPrefHeight(scrollPaneAnchor.getPrefHeight() + 242);
        }
        moreInfoPane.setLayoutX(24);
        moreInfoPane.setLayoutY(currentLayoutY);
        moreInfoPane.toFront();
        moreInfoPane.setVisible(true);

        try {
            scrollPaneAnchor.getChildren().stream()
                .filter(e -> Boolean.TRUE.equals(e.getProperties().get("moved")))
                .forEach(e -> {
                    e.setLayoutY(e.getLayoutY() - 236);
                    e.getProperties().put("moved", false);
            });
            Profile profile = storageWorker.loadProfile(UserToken.getToken());
            currentPlant = profile.getPlants().stream().filter(p -> p.getToken()
            .equals(plantToken)).findAny().orElseThrow();

            plantNumber = 0;
            for (Node elem : scrollPaneAnchor.getChildren()) {
                if (elem.getId().equals("listObject")) {
                    plantNumber += 1;
                }
                if (currentPlant.getToken().equals((String) elem.getUserData())) {
                    break;
                }
            }

            scrollPaneAnchor.getChildren().stream().filter(e -> ("listObject".equals(e.getId())))
            .skip(plantNumber).forEach(e -> {
                e.setLayoutY(e.getLayoutY() + 236);
                e.getProperties().put("moved", true);
            });

            changeNameField.setVisible(false);
            changeAgeField.setVisible(false);
            daysDropdownMenu.setVisible(false);
            saveChangesButton.setVisible(false);
            cancelButton2.setVisible(false);
            errorLabel.setVisible(false);
            deleteButton.setVisible(false);

            daysLabel.setVisible(true);
            plantAgeLabel.setVisible(true);
            plantNameLabel1.setVisible(true);seeLessButton.setVisible(true);
            editButton.setVisible(true);

            plantNameLabel1.setText(currentPlant.getName());
            scientificNameLabel.setText(currentPlant.getType());
            plantAgeLabel.setText(String.valueOf(currentPlant.getAge()));

            daysLabel.setText("");
            currentPlant.getWateringDays().stream().forEach(day -> daysLabel.setText(daysLabel.getText() + day + ", "));
            daysLabel.setText(daysLabel.getText().substring(0, daysLabel.getText().length() - 2));
        } catch (IOException ioe) {
            System.out.println(ioe.getCause());
        }
    }

    /**
     * Handles the clicking of the button seeLessButton.
     *
     * <p>This method clposes the pane with info about a particular plant
     * and makes other changes in the scene to accomodate this</p>
     *
     */
    @FXML
    public void handleSeeLess() {
        scrollPaneAnchor.getChildren().stream()
        .filter(e -> Boolean.TRUE.equals(e.getProperties().get("moved")))
        .forEach(e -> {
            e.setLayoutY(e.getLayoutY() - 236);
            e.getProperties().put("moved", false);
        });

        if (scrollPaneAnchor.getHeight() > 551 + 242) {
            scrollPaneAnchor.setPrefHeight(scrollPaneAnchor.getHeight() - 242);
        }

        changeNameField.setVisible(false);
        changeAgeField.setVisible(false);
        daysDropdownMenu.setVisible(false);
        errorLabel.setVisible(false);

        daysLabel.setVisible(true);
        plantAgeLabel.setVisible(true);
        plantNameLabel1.setVisible(true);

        saveChangesButton.setVisible(false);
        editButton.setVisible(true);

        moreInfoPane.setVisible(false);
    }

    /**
     * Handles the clicking of the button {@link #editButton}.
     *
     * <p>This method changes the pane with info about a particular plant
     * so that the user can make changes to it</p>
     *
     */
    @FXML
    public void handleEditButton() {
        changeNameField.setVisible(true);
        changeNameField.setText(currentPlant.getName());
        changeAgeField.setVisible(true);
        changeAgeField.setText(String.valueOf(currentPlant.getAge()));
        daysDropdownMenu.setVisible(true);

        List<String> oldWateringDays = currentPlant.getWateringDays();
        daysDropdownMenu.getItems().stream().filter(s -> oldWateringDays.contains(s.getText())).forEach(item -> {
            ((CheckMenuItem) item).setSelected(true);
        });

        daysLabel.setVisible(false);
        plantAgeLabel.setVisible(false);
        plantNameLabel1.setVisible(false);

        seeLessButton.setVisible(false);
        cancelButton2.setVisible(true);

        saveChangesButton.setVisible(true);
        editButton.setVisible(false);
        deleteButton.setVisible(true);
    }

    /**
     * Handles the clicking of the button {@link #cancelButton2}.
     *
     * <p>This method changes the the pane with info about a particular plant
     * when a user want to abort changing the plant</p>
     *
     */
    @FXML
    public void handleCancel2() {
        changeNameField.setVisible(false);
        changeAgeField.setVisible(false);
        daysDropdownMenu.setVisible(false);
        errorLabel.setVisible(false);

        daysLabel.setVisible(true);
        plantAgeLabel.setVisible(true);
        plantNameLabel1.setVisible(true);

        seeLessButton.setVisible(true);
        cancelButton2.setVisible(false);

        saveChangesButton.setVisible(false);
        editButton.setVisible(true);
    }

    /**
     * Handles the clicking of the button {@link #deleteButton}.
     *
     * <p>This method deletes a particular plant from the file and also removes
     * all graphics related to the plant</p>
     *
     */
    @FXML
    public void handleDelete() {
        try {
            handleCancel2();
            handleSeeLess();

            Profile profile = storageWorker.loadProfile(UserToken.getToken());
            storageWorker.deletePlantFromProfile(profile, currentPlant);

            Node element = scrollPaneAnchor.getChildren().stream().filter(p -> plantToken.equals((String) p.getUserData())).findAny().orElseThrow(() -> new IllegalArgumentException("Unable to find object."));

            scrollPaneAnchor.getChildren().remove(element);

            layoutY -= 66;

            scrollPaneAnchor.getChildren().stream().filter(e -> ("listObject".equals(e.getId()))).skip(plantNumber - 1).forEach(e -> {
                e.setLayoutY(e.getLayoutY() - 66);
            });
        } catch (IOException ioe) {
            ioe.getCause();
        }
       

    }

    /**
     * saves changes to a plant after method {@link #handleAddPlant}.
     *
     * <p>This method takes in all changes written by the user and calls on
     * persistence classes to make the changes in storage after being called on by {@link #handleAddPlant}</p>
     *
     */
    @FXML
    public void handleSaveChangesButton() {
        errorLabel.setVisible(false);
        try {
            daysLabel.setText("");

            Pane plantElement = (Pane) scrollPaneAnchor.getChildren().stream()
                .filter(e -> currentPlant.getToken().equals((String) e.getUserData()))
                .findAny()
                .orElseThrow(() -> new IllegalArgumentException("Unable to find object"));

            Label nameLabel = (Label) plantElement.getChildren().stream()
                .filter(e -> currentPlant.getName().equals(e.getId()))
                .findAny()
                .orElseThrow(() -> new IllegalArgumentException("Unable to find object"));

            if (!changeNameField.getText().equals(currentPlant.getName())) {
                currentPlant.setName(changeNameField.getText());
                storageWorker.changePlantName(currentProfile, currentPlant, currentPlant.getName());
                plantNameLabel1.setText(currentPlant.getName());
                nameLabel.setText(changeNameField.getText());
            }

            if (!changeAgeField.getText().equals(String.valueOf(currentPlant.getAge()))) {
                currentPlant.setAge(Integer.parseInt(changeAgeField.getText()));
                storageWorker.changePlantAge(currentProfile, currentPlant, Integer.parseInt(changeAgeField.getText()));
                plantAgeLabel.setText(changeAgeField.getText());
            }

            if (daysDropdownMenu.getItems() != null) {
                List<String> newDays = new ArrayList<>();

                daysDropdownMenu.getItems().stream()
                                    .filter(item -> ((CheckMenuItem) item).isSelected())
                                    .forEach(item -> newDays.add(((CheckMenuItem) item).getText()));
                newDays.stream().forEach(day -> {
                    try {
                        currentPlant.addWateringDay(day);
                        storageWorker.addDayToPlant(currentProfile, currentPlant, day);
                        String newWateringText = daysLabel.getText() + day + ", ";
                        daysLabel.setText(newWateringText);
                    } catch (IOException ioe) {
                        ioe.printStackTrace();
                    }
            });
            daysLabel.setText(daysLabel.getText().substring(0, daysLabel.getText().length() - 2));
        }

        } catch (IOException ioe) {
            System.out.println(ioe.getCause());
        } catch (IllegalArgumentException e) {
            errorLabel.setText(e.getLocalizedMessage());
            errorLabel.setVisible(true);
        }
        changeNameField.setVisible(false);
        changeAgeField.setVisible(false);
        daysDropdownMenu.setVisible(false);

        daysLabel.setVisible(true);
        plantAgeLabel.setVisible(true);
        plantNameLabel1.setVisible(true);

        saveChangesButton.setVisible(false);
        editButton.setVisible(true);
    }

    /**
     * Handles the clicking of the button {@link #addPlantButton}.
     *
     * <p>This method sets visible a pane with fields that need to be filled out
     * when the user want add a new plant to its profile</p>
     *
     */
    @FXML
    public void handleAddPlant() {
        handleCancel2();
        handleSeeLess();

        newNameField.setText("");
        speciesNameField.setText("");
        newAgeField.setText("");
        errorLabel1.setVisible(false);

        newDaysDropdownMenu.getItems().stream().forEach(item -> {
            ((CheckMenuItem) item).setSelected(false);
        });

        newPlantAnchor.setVisible(true);
    }

    /**
     * Handles the clicking of the button {@link #cancelButton}.
     *
     * <p>This method sets the {@link #newPlantAnchor} to invisible when the user want to
     * abort making a new plant</p>
     *
     */
    @FXML
    public void handleCancel() {
        newPlantAnchor.setVisible(false);
    }

    /**
     * Handles the clicking of the button {@link #savePlantButton}.
     *
     * <p>This method takes in the updates that the user has filled out and
     * calls on persistence to make these changes in storage. Shows user
     * error message in case any of the information is invalid</p>
     *
     */
    @FXML
    public void handleSavePlant() {

        try {
            if (newNameField.getText().equals("") || speciesNameField.getText().equals("") || newAgeField.getText().equals("")) {
                throw new IllegalArgumentException("Please fill in all fields");
            }

            Plant plant = new Plant(newNameField.getText(), speciesNameField.getText(), Integer.parseInt(newAgeField.getText()));

            newDaysDropdownMenu.getItems().stream()
                                        .filter(item -> ((CheckMenuItem) item)
                                        .isSelected())
                                        .forEach(item -> plant.addWateringDay(((CheckMenuItem) item).getText()));
            addPlantGraphics(plant);

            //TODO: adf if success
            storageWorker.savePlantToProfile(plant, UserToken.getToken());
            newPlantAnchor.setVisible(false);
        } catch (NumberFormatException nfe) {
            errorLabel1.setText("Please enter the age as a number");
            errorLabel1.setVisible(true);
        } catch (Exception e) {
            errorLabel1.setText(e.getLocalizedMessage());
            errorLabel1.setVisible(true);
        }

    }

    /**
     * Adds fxml elements for a new plant object.
     *
     * <p>This method adds many different fxml elements and
     * sets needed id's and methods to these elements</p>
     *
     * @param plant takes in the plant to make graphics for
     */
    @FXML
    public void addPlantGraphics(Plant plant) {
        int yCoordinate = layoutY;
        if (yCoordinate > 494) {
            scrollPaneAnchor.setPrefHeight(551 + (551 - yCoordinate + 56));
        }

        Pane listObjectPane = new Pane();
        listObjectPane.setId("listObject");
        listObjectPane.setUserData(plant.getToken());
        listObjectPane.setLayoutX(24);
        listObjectPane.setLayoutY(yCoordinate);
        listObjectPane.setPrefSize(275, 56);
        listObjectPane.setStyle("-fx-background-radius: 50; -fx-background-color: white;");
        scrollPaneAnchor.getChildren().add(listObjectPane);

        layoutY += 66;

        Label plantNameLabel = new Label(plant.getName());
        plantNameLabel.setId(plant.getName());
        Label plantInfoLabel = new Label(plant.getType());
        Button seeMoreButton = new Button("See more");
        seeMoreButton.setId("seeMoreButton");
        listObjectPane.getChildren().addAll(plantNameLabel, plantInfoLabel, seeMoreButton);

        plantNameLabel.setLayoutX(29);
        plantNameLabel.setLayoutY(17);
        plantNameLabel.setFont(new Font(15));

        plantInfoLabel.setLayoutX(85);
        plantInfoLabel.setLayoutY(19);
        plantInfoLabel.setPrefSize(98, 17);
        plantInfoLabel.setFont(new Font(13));

        seeMoreButton.setLayoutX(198);
        seeMoreButton.setLayoutY(13);
        seeMoreButton.setPrefSize(74, 29);
        seeMoreButton.setStyle("-fx-text-fill: #c4dea4;");
        seeMoreButton.setFont(new Font(13));
        seeMoreButton.getStyleClass().add("genericButton");

        if (noPlantsLabel.isVisible()) {
            noPlantsLabel.setVisible(false);
        }

        seeMoreButton.setOnAction(event -> {
            currentLayoutY = yCoordinate;
            plantToken = plant.getToken();
            handleSeeMore(event);

        });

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