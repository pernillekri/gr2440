// package ui;

// import java.io.IOException;

// import core.PlantTracker;
// import core.Profile;
// import core.UserToken;
// import javafx.event.ActionEvent;
// import javafx.fxml.FXML;
// import javafx.scene.control.Button;
// import javafx.scene.control.DatePicker;
// import javafx.scene.control.Label;
// import javafx.scene.control.TextField;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.shape.Circle;
// import json.PlantTrackerPersistence;

// /**
//  * Controller class for the profile page.
//  *
//  * <p>This class manages the user's profile page, allowing the user
//  * to view and edit their profile information.
//  * It also provides navigation options to switch between different scenes,
//  * such as the home page and the plant page.</p>
//  *
//  */
// public class ProfilePageController extends SceneController {

//     private PlantTrackerPersistence storageWorker;
//     private PlantTracker tracker;
//     private Profile currentProfile;


//     @FXML
//     private Button myPlantsButton;
//     @FXML
//     private Button profileButton;
//     @FXML
//     private Button homeButton;
//     @FXML
//     private Button saveButton;
//     @FXML
//     private TextField nameTextField;
//     @FXML
//     private TextField usernameField;
//     @FXML
//     private TextField passwordField;
//     @FXML
//     private Label nameLabel;
//     @FXML
//     private Label errorLabel;
//     @FXML
//     private Circle profilePictureCircle;
//     @FXML
//     private DatePicker birthdayPicker;


//     @FXML
//     private ImageView profilePicture;

//     /**
//      * Default constructor for ProfilePageController.
//      */
//     public ProfilePageController() {
//     }

//     /**
//      * Initializes the profile page controller.
//      *
//      * <p>This method sets up the profile picture, loads profile data from the {@link PlantTracker},
//      * and displays the user's current profile information. It also sets the "Profile" button to be
//      * active in the navigation bar.</p>
//      */
//     @FXML
//     public void initialize() {
//         profilePicture.setImage(new Image("last ned (1).jpg"));
//         profilePicture.setClip(profilePictureCircle);
//         activateButton();
        
//         try {
//             loadStorageWorker();
//             currentProfile = storageWorker.loadProfile(UserToken.getToken());
//             nameLabel.setText(currentProfile.getFullName() + ", " + currentProfile.getAge());
//             errorLabel.setVisible(false);
//             nameLabel.setVisible(true);
//             nameTextField.setText(currentProfile.getFullName());
//             usernameField.setText(currentProfile.getUsername());
//             passwordField.setText(currentProfile.getPassword());

//         } catch (Exception e) {
//             errorLabel.setText("Failed to load user profile");
//             errorLabel.setVisible(true);
//         }
//     }
        
//     public void loadStorageWorker(){
//         storageWorker=App.getPlantTrackerPersistence();
//     }

//     /**
//      * Activates the "Profile" button in the navigation pane to visually indicate that
//      * the user is on the profile page.
//      */
//     public void activateButton() {
//         profileButton.setId("activeNavigationButton");
//     }


//     /**
//      * Handles the save operation for profile updates.
//      *
//      * <p>This method validates and updates the user's profile information based on the
//      * inputs in the text fields for name, username, and password.</p>
//      */
//     @FXML
//     public void handleSave() {
//         errorLabel.setVisible(false);
//         if (!nameTextField.getText().equals(currentProfile.getFullName())) {
//             try {
//                 currentProfile.setFullName(nameTextField.getText());
//                 storageWorker.changeProfileName(currentProfile, nameTextField.getText());
//             } catch (IllegalArgumentException | IOException e) {
//                 errorLabel.setText(e.getLocalizedMessage());
//                 errorLabel.setVisible(true);
//             }
//         }

//         if (birthdayPicker.getValue() != null) {
//             Integer age = Profile.calculateAge(birthdayPicker.getValue());
//             try {
//                 currentProfile.setAge(age);
//                 storageWorker.changeProfileAge(currentProfile, age);
//             } catch (IllegalArgumentException | IOException e) {
//                 errorLabel.setText(e.getLocalizedMessage());
//                 errorLabel.setVisible(true);
//             }
//         }

//         if (!usernameField.getText().equals(currentProfile.getUsername())) {
//             try {
//                 currentProfile.setUsername(usernameField.getText());
//                 storageWorker.changeProfileUsername(currentProfile, usernameField.getText());
//             }
//             catch (IllegalArgumentException | IOException e) {
//                 errorLabel.setText(e.getLocalizedMessage());
//                 errorLabel.setVisible(true);
//             }
//         }

//         if (!passwordField.getText().equals(currentProfile.getPassword())) {
//             try {
//                 currentProfile.setPassword(passwordField.getText());
//                 storageWorker.changeProfileUsername(currentProfile, passwordField.getText());
//             }
//             catch (IllegalArgumentException | IOException e) {
//                 errorLabel.setText(e.getLocalizedMessage());
//                 errorLabel.setVisible(true);
//             }
//         }
//         updateNameLabel();
//     }


//     /**
//      * Updates the label displaying the user's full name and age.
//      */
//     public void updateNameLabel() {
//         nameLabel.setText(currentProfile.getFullName() + ", " + currentProfile.getAge());
//     }

//     /**
//      * Switches the scene to the home page.
//      *
//      * <p>This method is triggered when the user clicks the "Home" button. It changes
//      * the current scene to the home page ("HomePage.fxml").</p>
//      *
//      * <li> @param event the action event triggered by clicking the "Home" button
//      */
//     @FXML
//     public void switchToHome(ActionEvent event) {
//         try {
//             profileButton.setId(null);
//             switchToScene(event, "HomePage.fxml");

//         } catch (IOException ioe) {
//             ioe.printStackTrace();
//         }
//     }

//     /**
//      * Switches the scene to the plant page.
//      *
//      * <p>This method is triggered when the user clicks the "My Plants" button. It changes
//      * the current scene to the plant page ("PlantPage.fxml").</p>
//      *
//      * <li> @param event the action event triggered by clicking the "My Plants" button
//      */
//     @FXML
//     public void switchToMyPlants(ActionEvent event) {
//         try {
//             profileButton.setId(null);
//             switchToScene(event, "PlantPage.fxml");

//         } catch (IOException ioe) {
//             ioe.printStackTrace();
//         }
//     }

//     public PlantTracker getTracker(){
//         return tracker;
//     }

// }
