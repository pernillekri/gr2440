// package ui;

// import java.io.IOException;
// import java.util.ArrayList;
// import java.util.List;

// import core.Plant;
// import core.Profile;
// import core.UserToken;
// import javafx.event.ActionEvent;
// import javafx.fxml.FXML;
// import javafx.scene.Node;
// import javafx.scene.control.Button;
// import javafx.scene.control.CheckMenuItem;
// import javafx.scene.control.Label;
// import javafx.scene.control.MenuButton;
// import javafx.scene.control.TextField;
// import javafx.scene.layout.AnchorPane;
// import javafx.scene.layout.Pane;
// import javafx.scene.text.Font;
// import json.PlantTrackerPersistence;

// /**
//  * Controller class for the PlantPage view.
//  *
//  * <p>This class handles user interactions on the plant page and manages navigation
//  *
//  * <p>This class handles user interactions on the plant page and manages navigation
//  * between different views such as the home page and the profile page.</p>
//  *
//  *
//  */
// public class PlantPageController extends SceneController {

//     @FXML
//     private Button seeMoreButton, addPlantButton, editButton, myPlantsButton, profileButton,
//         homeButton, saveChangesButton, cancelButton, cancelButton2, savePlantButton, deleteButton, seeLessButton;

//     @FXML
//     private Label plantNameLabel, plantInfoLabel, plantNameLabel1, scientificNameLabel, waterDaysLabel,
//                                     nameLabel, ageLabel, plantAgeLabel, daysLabel, errorLabel;

//     @FXML
//     private TextField changeNameField, changeAgeField, newNameField, speciesNameField, newAgeField;

//     @FXML
//     private MenuButton daysDropdownMenu, newDaysDropdownMenu;

//     @FXML
//     private Pane listObjectPane, moreInfoPane;

//     @FXML
//     private AnchorPane newPlantAnchor, scrollPaneAnchor;

//     private int layoutY = 148;
//     private int currentLayoutY;
//     private int plantNumber;
//     private String plantToken;
//     // private PlantTracker tracker;

//     private PlantTrackerPersistence storageWorker;
//     private Plant currentPlant;

//     /**
//    * Initializes the plant page controller.
//    *
//    *
//    * <p>
//    * This method is called automatically when the app is loaded. It activates the
//    * "My Plants" button to visually indicate that the user is currently on the
//    * plant page.
//    * </p>
//    */
//     @FXML
//     public void initialize() {
//         activateButton();

//         try {
//             loadStorageWorker();
//             Profile profile = storageWorker.loadProfile(UserToken.getToken());

//             profile.getPlants()
//                 .stream()
//                 .forEach(plant -> addPlantGraphics(plant));

//         } catch (IOException ioe) {
//             System.out.println(ioe.getCause());
//         }
//         moreInfoPane.setVisible(false);
//     }

//     public void loadStorageWorker(){
//         storageWorker = App.getPlantTrackerPersistence();
//     }

//     @FXML
//     public void handleSeeMore(ActionEvent ae) {
//         if (layoutY + 56 + 236 > 551) {
//             scrollPaneAnchor.setPrefHeight(scrollPaneAnchor.getPrefHeight() + 242);
//         }
//         moreInfoPane.setLayoutX(24);
//         moreInfoPane.setLayoutY(currentLayoutY);
//         moreInfoPane.setVisible(true);
//         try {
//             scrollPaneAnchor.getChildren().stream()
//                 .filter(e -> Boolean.TRUE.equals(e.getProperties().get("moved")))
//                 .forEach(e -> {
//                     e.setLayoutY(e.getLayoutY() - 236);
//                     e.getProperties().put("moved", false);
//             });
//             Profile profile = storageWorker.loadProfile(UserToken.getToken());
//             currentPlant = profile.getPlants().stream()
//                         .filter(p -> p.getToken().equals(plantToken)).findAny().orElseThrow();

//             plantNumber = 0;
//             for (Node elem : scrollPaneAnchor.getChildren()) {
//                 if (elem.getId().equals("listObject")) {
//                     plantNumber += 1;
//                 }
//                 if (currentPlant.getToken().equals((String) elem.getUserData())) {
//                     break;
//                 }
//             }

//             scrollPaneAnchor.getChildren().stream()
//                 .filter(e -> ("listObject".equals(e.getId()))).skip(plantNumber).forEach(e -> {
//                 e.setLayoutY(e.getLayoutY() + 236);
//                 e.getProperties().put("moved", true);
//             });

//             changeNameField.setVisible(false);
//             changeAgeField.setVisible(false);
//             daysDropdownMenu.setVisible(false);
//             saveChangesButton.setVisible(false);
//             cancelButton2.setVisible(false);
//             errorLabel.setVisible(false);

//             plantNameLabel1.setText(currentPlant.getName());
//             scientificNameLabel.setText(currentPlant.getType());
//             daysLabel.setText("");
//             currentPlant.getWateringDays().stream().forEach(day -> daysLabel
//             .setText(daysLabel.getText() + day + ", "));

//         } catch (IOException ioe) {
//             System.out.println(ioe.getCause());
//         }
//     }


//     @FXML
//     public void handleSeeLess() {
//         scrollPaneAnchor.getChildren().stream()
//         .filter(e -> Boolean.TRUE.equals(e.getProperties().get("moved")))
//         .forEach(e -> {
//             e.setLayoutY(e.getLayoutY() - 236);
//             e.getProperties().put("moved", false);
//         });

//         if (scrollPaneAnchor.getHeight() > 551 + 242) {
//             scrollPaneAnchor.setPrefHeight(scrollPaneAnchor.getHeight() - 242);
//         }

//         changeNameField.setVisible(false);
//         changeAgeField.setVisible(false);
//         daysDropdownMenu.setVisible(false);
//         errorLabel.setVisible(false);

//         daysLabel.setVisible(true);
//         plantAgeLabel.setVisible(true);
//         plantNameLabel1.setVisible(true);

//         saveChangesButton.setVisible(false);
//         editButton.setVisible(true);

//         moreInfoPane.setVisible(false);
//     }

//     @FXML
//     public void handleEditButton() {
//         changeNameField.setVisible(true);
//         changeNameField.setText(currentPlant.getName());
//         changeAgeField.setVisible(true);
//         changeAgeField.setText(String.valueOf(currentPlant.getAge()));
//         daysDropdownMenu.setVisible(true);

//         List<String> oldWateringDays = currentPlant.getWateringDays();
//         daysDropdownMenu.getItems().stream().filter(s -> oldWateringDays.contains(s.getText())).forEach(item -> {
//             ((CheckMenuItem) item).setSelected(false);
//         });

//         daysLabel.setVisible(false);
//         plantAgeLabel.setVisible(false);
//         plantNameLabel1.setVisible(false);

//         seeLessButton.setVisible(false);
//         cancelButton2.setVisible(true);

//         saveChangesButton.setVisible(true);
//         editButton.setVisible(false);
//         deleteButton.setVisible(true);
//     }

//     @FXML
//     public void handleCancel2() {
//         changeNameField.setVisible(false);
//         changeAgeField.setVisible(false);
//         daysDropdownMenu.setVisible(false);
//         errorLabel.setVisible(false);

//         daysLabel.setVisible(true);
//         plantAgeLabel.setVisible(true);
//         plantNameLabel1.setVisible(true);

//         seeLessButton.setVisible(true);
//         cancelButton2.setVisible(false);

//         saveChangesButton.setVisible(false);
//         editButton.setVisible(true);
//     }

//     @FXML
//     public void handleDelete() {
//         try {
//             handleSeeLess();

//             Profile profile = storageWorker.loadProfile(UserToken.getToken());
//             storageWorker.deletePlantFromProfile(profile, currentPlant);

//             Node element = scrollPaneAnchor.getChildren().stream()
//                     .filter(p -> plantToken.equals((String) p.getUserData())).findAny().get();

//             scrollPaneAnchor.getChildren().remove(element);

//             layoutY -= 66;

//             scrollPaneAnchor.getChildren().stream()
//                     .filter(e -> ("listObject".equals(e.getId()))).skip(plantNumber - 1).forEach(e -> {
//                 System.out.println(1);
//                 e.setLayoutY(e.getLayoutY() - 66);
//             });
//         } catch (IOException ioe) {
//             ioe.getCause();
//         }


//     }

//     @FXML
//     public void handleSaveChangesButton() {
//         errorLabel.setVisible(false);
//         try {
//             daysLabel.setText("");

//             Profile profile = storageWorker.loadProfile(UserToken.getToken());

//             if (!changeNameField.getText().equals(currentPlant.getName())) {
//                 System.out.println("name changed");
//                 currentPlant.setName(changeNameField.getText());
//                 storageWorker.changePlantName(profile, currentPlant, currentPlant.getName());
//                 plantNameLabel1.setText(currentPlant.getName());
//             }

//             if (!changeAgeField.getText().equals(currentPlant.getName())) {
//                 currentPlant.setAge(Integer.parseInt(changeAgeField.getText()));
//                 storageWorker.changePlantAge(profile, currentPlant, Integer.parseInt(changeAgeField.getText()));
//                 plantAgeLabel.setText(changeAgeField.getText());
//             }

//             if (daysDropdownMenu.getItems()!=null) {
//                 List<String> newDays = new ArrayList<String>();

//                 daysDropdownMenu.getItems().stream()
//                                     .filter(item -> ((CheckMenuItem) item)
//                                     .isSelected())
//                                     .forEach(item -> newDays.add(((CheckMenuItem) item).getText()));
//                 newDays.stream().forEach(day -> {
//                     try {
//                         currentPlant.addWateringDay(day);
//                         storageWorker.addDayToPlant(profile, currentPlant, day);
//                         String newWateringText = daysLabel.getText() + day + ", ";
//                         daysLabel.setText(newWateringText);
//                     } catch (IOException ioe) {
//                         ioe.printStackTrace();
//                     }
//             });
//         }

//         } catch (IOException ioe) {
//             System.out.println(ioe.getCause());
//         } catch (IllegalArgumentException e){
//             errorLabel.setText(e.getLocalizedMessage());
//             errorLabel.setVisible(true);

//         }

//         changeNameField.setVisible(false);
//         changeAgeField.setVisible(false);
//         daysDropdownMenu.setVisible(false);

//         daysLabel.setVisible(true);
//         plantAgeLabel.setVisible(true);
//         plantNameLabel1.setVisible(true);

//         saveChangesButton.setVisible(false);
//         editButton.setVisible(true);
//     }

//     @FXML
//     public void handleAddPlant() {
//         newNameField.setText(null);
//         speciesNameField.setText(null);
//         newAgeField.setText(null);

//         newDaysDropdownMenu.getItems().stream().forEach(item -> {
//             ((CheckMenuItem) item).setSelected(false);
//         });

//         newPlantAnchor.setVisible(true);
//     }

//     @FXML
//     public void handleCancel() {
//         newPlantAnchor.setVisible(false);
//     }

//     @FXML
//     public void handleSavePlant() {
//         Plant plant = new Plant(newNameField.getText(), speciesNameField.getText(),
//                                     Integer.parseInt(newAgeField.getText()));

//         newDaysDropdownMenu.getItems().stream()
//                                     .filter(item -> ((CheckMenuItem) item)
//                                     .isSelected())
//                                     .forEach(item -> plant.addWateringDay(((CheckMenuItem) item).getText()));
//         addPlantGraphics(plant);

//         try {
//             storageWorker.savePlantToProfile(plant, UserToken.getToken());
//         } catch (Exception e) {
//             System.out.println(e.getCause());
//         }
//         newPlantAnchor.setVisible(false);
//     }

//     @FXML
//     public void addPlantGraphics(Plant plant) {
//         int yCoordinate = layoutY;

//         if (yCoordinate > 494) {
//             scrollPaneAnchor.setPrefHeight(551 + (551 - yCoordinate + 56));

//         }

//         Pane listObjectPane = new Pane();
//         listObjectPane.setId("listObject");
//         listObjectPane.setUserData(plant.getToken());
//         listObjectPane.setLayoutX(24);
//         listObjectPane.setLayoutY(yCoordinate);
//         listObjectPane.setPrefSize(275, 56);
//         listObjectPane.setStyle("-fx-background-radius: 50; -fx-background-color: white;");
//         scrollPaneAnchor.getChildren().add(listObjectPane);

//         layoutY += 66;

//         Label plantNameLabel = new Label(plant.getName());
//         Label plantInfoLabel = new Label(plant.getType());
//         Button seeMoreButton = new Button("See more");
//         listObjectPane.getChildren().addAll(plantNameLabel, plantInfoLabel, seeMoreButton);

//         plantNameLabel.setLayoutX(29);
//         plantNameLabel.setLayoutY(17);
//         plantNameLabel.setFont(new Font(15));

//         plantInfoLabel.setLayoutX(85);
//         plantInfoLabel.setLayoutY(19);
//         plantInfoLabel.setPrefSize(98, 17);
//         plantInfoLabel.setFont(new Font(13));

//         seeMoreButton.setLayoutX(198);
//         seeMoreButton.setLayoutY(13);
//         seeMoreButton.setPrefSize(74, 29);
//         seeMoreButton.setStyle("-fx-background-radius: 30; -fx-background-color: ffffff00; -fx-text-fill: #c4dea4;");
//         seeMoreButton.setFont(new Font(13));

//         seeMoreButton.setOnAction(event -> {
//             currentLayoutY = yCoordinate;
//             plantToken = plant.getToken();
//             handleSeeMore(event);

//         });

//     }




//     /**
//      * Activates the "My Plants" button in the navigation pane.
//      *
//      * <p>This method sets the ID of the "My Plants" button to "activeNavigationButton".</p>
//      */
//     public void activateButton() {
//         myPlantsButton.setId("activeNavigationButton");
//     }

//     /**
//      * Switches the scene to the "Home" page.
//      *
//      * <p>This method is triggered when the user clicks the "Home" button. It changes
//      * the current scene to the home page ("HomePage.fxml").</p>
//      *
//      * @param event the action event triggered by clicking the "Home" button
//      */
//     @FXML
//     public void switchToHome(ActionEvent event) {
//         try {
//             switchToScene(event, "HomePage.fxml");

//         } catch (IOException ioe) {
//             ioe.printStackTrace();
//         }
//     }

//     /**
//      * Switches the scene to the "Profile" page.
//      *
//      * <p>This method is triggered when the user clicks the "Profile" button. It changes
//      * the current scene to the user's profile page ("ProfilePage.fxml").</p>
//      *
//      * <li> @param event the action event triggered by clicking the "Profile" button
//      */
//     @FXML
//     public void switchToProfile(ActionEvent event) {
//         try {
//             switchToScene(event, "ProfilePage.fxml");

//         } catch (IOException ioe) {
//             ioe.printStackTrace();
//             System.out.println("feil");
//         }
//     }
// }
