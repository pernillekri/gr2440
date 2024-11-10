// package ui;

// import java.io.IOException;
// import javafx.event.ActionEvent;
// import javafx.fxml.FXMLLoader;
// import javafx.scene.Node;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.stage.Stage;

// /**
//  * SceneController is a base class that provides functionality
//  * to switch between different scenes in a JavaFX application.
//  */
// public class SceneController {
//     private Stage stage;
  
//     /**
//      * Switches the current scene to a new scene specified by the FXML file.
//      * 
//      * <p>
//      * This method handles the transition between different 
//      * scenes in the application.
//      * </p>
//      * 
//      * <li> @param event the ActionEvent triggered by the user interaction 
//      *                   (e.g., button click) that prompts the scene switch.
//      * <li> @param sceneName the name of the FXML file 
//      *                       (relative path) representing the new scene to load.
//      * <li> @throws IOException if the FXML file cannot be loaded.
//      */
//     protected void switchToScene(final ActionEvent event, final String sceneName) throws IOException {
        
//         stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        
//         try {

//             // stage.setScene(new Scene(FXMLLoader.load(ProjectApp.class.getResource(sceneName))));
//             // stage.show();
//             FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource(sceneName));
//             Parent parent = fxmlLoader.load();
//             stage.setScene(new Scene(parent));
//             stage.show();

//         } catch (Exception e) {
//             e.printStackTrace(); // Dette vil skrive ut stack trace for unntaket
//         }
        
//     }

// }
