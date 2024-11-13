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
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch();
    }


    private static boolean localMode = true;

    /**
     * Sets the state of {@link #localMode}.
     *
     * @param b boolean, the state of localMode
     */
    public static void setLocalMode(boolean b) {
        App.localMode = b;
    }


    /**
     * Returns the state of localMode.
     *
     * @return {@link #localMode}
     */
    public static Boolean getLocalMode() {
        return App.localMode;
    }

    /**
     * Returns an instance of the appropriate PlantTrackerPersistence based on the current state of {@code localMode}.
     *
     * @return an instance of {@link PlantTrackerPersistence}, which will be either a
     *         {@link RemotePlantTrackerPersistence} or a {@link JsonPlantTrackerPersistence},
     *         depending on the value of {@code localMode}.
     */
    public static PlantTrackerPersistence getPlantTrackerPersistence() {

        if (localMode == false) {
            return new RemotePlantTrackerPersistence();
        } else {
            return new JsonPlantTrackerPersistence();
        }
    }
}
