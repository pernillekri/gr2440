package ui;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import json.JsonPlantTrackerPersistence;
import json.PlantTrackerPersistence;
import json.RemotePlantTrackerPersistence;

/**
 * Main application class for launching the JavaFX application.
 * Is the entry point of the JavaFX application.
 * Loads the initial FXML file and sets up the primary stage.
 * The application displays the "Register" page as its initial scene.
 *
 */
public class App extends Application {

    /**
     * Starts the JavaFX application by setting up the primary stage.
     *
     * <p>This method is automatically called when the application is launched.
     * It loads the "Register.fxml" file, creates a new scene, and attaches
     * the scene to the primary stage, which is then displayed to the user.</p>
     *
     * <li> @param stage the primary stage for this application
     * <li> @throws IOException if an error occurs while loading the FXML file
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource("Register.fxml"));
        Parent parent = fxmlLoader.load();
        stage.setScene(new Scene(parent));
        stage.show();
    }

    /**
     * The main entry point for the Java application.
     * When the application is launched, this method calls {@link #launch()}.
     *
     * <li> @param args command line arguments
     */
    public static void main(String[] args) {
        launch();
    }


    //Choose if you want to use the app locally with JsonPlantTrackerPersistence or with rest api using RestPlantTrackerPersistence
    //Set PlantTrackerPersistence as an interface that the two other files inherits
    //In UI-controllers: Use app.getPlantTrackerPersistence().*method*

    public boolean localMode = false;

    public PlantTrackerPersistence getPlantTrackerPersistence() { 
     
        if (localMode == false) {
	        // REST app
	     	return new RemotePlantTrackerPersistence(); 
        } else {
	        // Change to this to make app operate locally without REST API. 
  		    return new JsonPlantTrackerPersistence();
	    }
     	
    }
}
    