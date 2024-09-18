package ui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class SceneController {
  private Stage stage;
  
    protected void switchToScene(final ActionEvent event, final String sceneName) throws IOException {
        
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        
        try {

            // stage.setScene(new Scene(FXMLLoader.load(ProjectApp.class.getResource(sceneName))));
            // stage.show();
            
            FXMLLoader fxmlLoader = new FXMLLoader(this.getClass().getResource(sceneName));
            Parent parent = fxmlLoader.load();
            stage.setScene(new Scene(parent));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace(); // Dette vil skrive ut stack trace for unntaket
        }
        
    }

}
