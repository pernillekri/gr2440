// package ui;

// import java.io.IOException;
// import java.util.ArrayList;
// import java.util.List;

// import core.Plant;
// import core.PlantTracker;
// import core.Profile;
// import core.UserToken;
// import javafx.event.ActionEvent;
// import javafx.fxml.FXML;
// import javafx.scene.control.Button;
// import javafx.scene.control.CheckMenuItem;
// import javafx.scene.control.Label;
// import javafx.scene.control.MenuButton;
// import javafx.scene.control.TextField;
// import javafx.scene.layout.AnchorPane;
// import javafx.scene.layout.Pane;
// import javafx.scene.text.Font;
// import json.JsonPlantTrackerPersistence;

// /**
//  * Controller class for the PlantPage view.
//  * 
//  * <p>This class handles user interactions on the plant page and manages navigation 
//  * between different views such as the home page and the profile page.</p>
//  * 
//  */
// public class PlantPageController extends SceneController {

//     @FXML
//     private Button seeMoreButton, addPlantButton, editButton, myPlantsButton, profileButton, homeButton, saveChangesButton, cancelButton, savePlantButton;

//     @FXML
//     private Label plantNameLabel, plantInfoLabel, plantNameLabel1, scientificNameLabel, waterDaysLabel, NameLabel, ageLabel, plantAgeLabel, daysLabel;

//     @FXML
//     private TextField changeNameField, changeAgeField, newNameField, speciesNameField, newAgeField;

//     @FXML
//     private MenuButton daysDropdownMenu, newDaysDropdownMenu;

//     @FXML
//     private Pane listObjectPane, moreInfoPane;

//     @FXML
//     private AnchorPane newPlantAnchor, scrollPaneAnchor;

//     private int layoutY = 148;
//     private String plantToken;
//     private PlantTracker tracker;
//     private JsonPlantTrackerPersistence storageWorker;
//     private Profile currentProfile;
//     private Plant currentPlant;


//     /**
//    * Initializes the plant page controller.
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

//         storageWorker = new JsonPlantTrackerPersistence();
//         tracker = storageWorker.loadTracker();
//         currentProfile = tracker.getProfiles().stream()
//             .filter(profile -> profile.getToken()
//             .equals(UserToken.getToken()))
//             .findFirst()
//             .get();
                                                  

//         currentProfile.getPlants()
//             .stream()
//             .forEach(plant -> addPlantGraphics(plant));

//         // plantNameLabel.setVisible(true);
//         // plantInfoLabel.setVisible(true);
//         // listObjectPane.setVisible(true);
//         // seeMoreButton.setVisible(true);
        
//         moreInfoPane.setVisible(false);
//         // plantNameLabel1.setVisible(false);
//         // scientificNameLabel.setVisible(false);
//         // waterDaysLabel.setVisible(false);
//         // daysLabel.setVisible(false);
//         // editButton.setVisible(false);
//         // NameLabel.setVisible(false);
//         // ageLabel.setVisible(false);
//         // plantAgeLabel.setVisible(false);

//         // changeNameField.setVisible(false);
//         // changeAgeField.setVisible(false);
//         // daysDropdownMenu.setVisible(false);
//         // saveChangesButton.setVisible(false);
//     }

//     @FXML
//     public void handleSeeMore(ActionEvent ae) {
//         listObjectPane.setVisible(false);

//         moreInfoPane.setLayoutX(listObjectPane.getLayoutX());
//         moreInfoPane.setLayoutY(listObjectPane.getLayoutY());

//         moreInfoPane.setVisible(true);
//         changeNameField.setVisible(false);
//         changeAgeField.setVisible(false);
//         daysDropdownMenu.setVisible(false);
//         saveChangesButton.setVisible(false);

//         try {
//             Profile profile = storageWorker.loadProfile(UserToken.getToken());
            
//             System.out.println(listObjectPane.getUserData());

//             currentPlant = profile.getPlants().stream().filter(p -> p.getToken().equals(plantToken)).findAny().orElseThrow();

//             plantNameLabel1.setText(currentPlant.getName());
//             scientificNameLabel.setText(currentPlant.getType());
//             currentPlant.getWateringDays().stream().forEach(day -> waterDaysLabel
//             .setText(waterDaysLabel.getText() + ", " + day));

//             System.out.println(currentPlant);
            
//         } catch (IOException ioe) {
//             System.out.println(ioe.getCause());
//         }
        

    
        
//         changeNameField.setVisible(false);
//         changeAgeField.setVisible(false);
//         daysDropdownMenu.setVisible(false);
//         saveChangesButton.setVisible(false);
//     }

//     @FXML
//     public void handleSeeLess() {
//         listObjectPane.setVisible(true);

//         moreInfoPane.setVisible(false);

//     }


//     @FXML
//     public void handleEditButton() {

//         changeNameField.setVisible(true);
//         changeAgeField.setVisible(true);
//         daysDropdownMenu.setVisible(true);

//         daysLabel.setVisible(false);
//         plantAgeLabel.setVisible(false);
//         plantNameLabel1.setVisible(false);

//         saveChangesButton.setVisible(true);
//         editButton.setVisible(false);

//     }

//     @FXML
//     public void handleSaveChangesButton() {

//         try {
//             storageWorker.changePlantName(currentProfile, currentPlant, changeNameField.getText());
//             storageWorker.changePlantAge(currentProfile, currentPlant, Integer.parseInt(changeAgeField.getText()));
//             List<String> newDays = new ArrayList<String>();
            
//             daysDropdownMenu.getItems().stream()
//                                     .filter(item -> ((CheckMenuItem) item)
//                                     .isSelected())
//                                     .forEach(item -> newDays.add(((CheckMenuItem) item).getText()));
            
//             newDays.stream().forEach(day -> {
//                 try {
//                     storageWorker.addDayToPlant(currentProfile, currentPlant, day);
//                 } catch (IOException ioe) {
//                     ioe.printStackTrace();
//                 }
//             });

//         } catch (IOException ioe) {
//             System.out.println(ioe.getCause());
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
//         Plant plant = new Plant(newNameField.getText(), speciesNameField.getText(), Integer.parseInt(newAgeField.getText()));

//         newDaysDropdownMenu.getItems().stream()
//                                     .filter(item -> ((CheckMenuItem) item)
//                                     .isSelected())
//                                     .forEach(item -> plant.addWateringDay(((CheckMenuItem) item).getText()));
        
        

//         addPlantGraphics(plant);

//         try {
//             // TODO: change to token
//             storageWorker.savePlantToProfile(plant, currentProfile);

//         } catch (Exception e) {
//             System.out.println(e.getCause());
//         }
        
        
        
//         newPlantAnchor.setVisible(false);

//     }

//     @FXML
//     public void addPlantGraphics(Plant plant) {

//         Pane listObjectPane = new Pane();
//         listObjectPane.setUserData(plant.getToken());
//         listObjectPane.setLayoutX(24);
//         listObjectPane.setLayoutY(layoutY);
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
//      * <li> @param event the action event triggered by clicking the "Home" button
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
