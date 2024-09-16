package ui;


import core.PlantTracker;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RegisterController {
    
    private PlantTracker tracker;

    @FXML
    Label Description;

    @FXML
    DatePicker birthdayPicker;

    @FXML
    TextField nameTextField;

    @FXML
    Button RegisterButton1, RegisterButton2, LogInButton1, LogInButton2, Back;

    @FXML
    void initialize() {
        tracker = new PlantTracker();

        RegisterButton1.setVisible(true);
        RegisterButton1.setLayoutX(53);
        RegisterButton1.setLayoutY(150);

        LogInButton1.setVisible(true);
        LogInButton1.setLayoutX(118);
        LogInButton1.setLayoutY(150);

        RegisterButton2.setVisible(false);
        LogInButton2.setVisible(false);
        Back.setVisible(false);
        birthdayPicker.setVisible(false);
        nameTextField.setVisible(false);
    }

    public void handleRegisterOption(){
        RegisterButton1.setVisible(false);
        LogInButton1.setVisible(false);

        RegisterButton2.setVisible(true);
        birthdayPicker.setVisible(true);
        nameTextField.setVisible(true);
        Back.setVisible(true);

        setDescription("Please make your profile");
    }

    public void handleLoginOption(){
        RegisterButton1.setVisible(false);
        LogInButton1.setVisible(false);

        LogInButton2.setVisible(true);
        nameTextField.setVisible(true);
        Back.setVisible(true);

        setDescription("Please Log in");
    }

    // public void handleRegister(){
    //     tracker.handleReg(nameTextField.getText(), birthdayPicker.getValue());
    // }

    // public void handleLogin(){
    //     tracker.handleLogin(nameTextField.getText());
    // }

    public void handleBack(){
        initialize();
    }

    public void setDescription(String text){
        Description.setText(text);
    }

}
