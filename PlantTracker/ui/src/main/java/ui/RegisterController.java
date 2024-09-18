package ui;


import java.io.IOException;
import java.time.LocalDate;

import core.PlantTracker;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RegisterController extends SceneController{
    
    private PlantTracker tracker;


    @FXML
    private Label description, nameLabel, ageLabel, errorMessageLabel;

    @FXML
    private DatePicker birthdayPicker;

    @FXML
    private TextField nameTextField;

    @FXML
    private Button RegisterButton1, RegisterButton2, LogInButton1, LogInButton2, Back;

    @FXML
    void initialize() {
        tracker = new PlantTracker();

        nameLabel.setVisible(false);
        ageLabel.setVisible(false);
        errorMessageLabel.setVisible(false);

        RegisterButton1.setVisible(true);
        RegisterButton1.setLayoutX(169);
        RegisterButton1.setLayoutY(200);

        LogInButton1.setVisible(true);
        LogInButton1.setLayoutX(111);
        LogInButton1.setLayoutY(200);

        RegisterButton2.setVisible(false);
        LogInButton2.setVisible(false);

        Back.setVisible(false);
        birthdayPicker.setVisible(false);
        nameTextField.setVisible(false);

        description.setVisible(false);


    }

    public void handleRegisterOption(){
        RegisterButton1.setVisible(false);
        LogInButton1.setVisible(false);

        RegisterButton2.setVisible(true);
        birthdayPicker.setVisible(true);
        nameTextField.setVisible(true);
        Back.setVisible(true);

        nameLabel.setVisible(true);
        ageLabel.setVisible(true);

        setDescription("Please make your profile");
        description.setVisible(true);
    }

    public void handleLoginOption(){
        RegisterButton1.setVisible(false);
        LogInButton1.setVisible(false);

        LogInButton2.setVisible(true);
        nameTextField.setVisible(true);
        Back.setVisible(true);

        nameLabel.setVisible(true);

        setDescription("Please Log in");
        description.setVisible(true);
    }

    public void handleRegister(ActionEvent event){
        int age;
        String name;

        try {
            age = calculateAge();
            name = prosessName();

            if (!tracker.profileExists(nameTextField.getText(), age)) {
                tracker.saveProfile(name, age);
            }
            switchToScene(event, "HomePage.fxml");

        } catch (IllegalArgumentException iae) {
            errorMessageLabel.setText(iae.getLocalizedMessage());
            errorMessageLabel.setVisible(true);
            
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
        
    }

    public void handleLogin(){
        //tracker.handleLogin(nameTextField.getText());
    }

    public String prosessName() {
        String regex = "^[A-ZÆØÅa-zæøåÉéÈèÜü]+([- ][A-ZÆØÅa-zæøåÉéÈèÜü]+)*$";

        if (!nameTextField.getText().matches(regex)) {
            throw new IllegalArgumentException("Invalid name");
        }

        return nameTextField.getText();
    }

    
    
    public int calculateAge() {
        LocalDate dateOfBirth = birthdayPicker.getValue();
        LocalDate today = LocalDate.now();        

        int birthYear = dateOfBirth.getYear();
        int birthMonth = dateOfBirth.getMonthValue();
        int birthDay = dateOfBirth.getDayOfMonth();

        int currentYear = today.getYear();
        int currentMonth = today.getMonthValue();
        int currentDay = today.getDayOfMonth();
        
        
        if (currentYear - birthYear < 0) {
            throw new IllegalArgumentException("Invalid date");
        } else if (currentYear - birthYear == 0 && currentMonth - birthMonth < 0) {
            throw new IllegalArgumentException("Invalid date");
        } else if (currentYear - birthYear == 0 && currentMonth - birthMonth == 0 && currentDay - birthDay < 0) {
            throw new IllegalArgumentException("Invalid date");
        }

        int age = currentYear - birthYear;

        if (currentMonth < birthMonth) {
            age--;
        } else if (currentMonth == birthMonth) {
            if (currentDay < birthDay) {
                age--;
            }
        }

        return age;
    }

    public void handleBack(){
        initialize();
    }

    public void setDescription(String text){
        description.setText(text);
    }

    // public void setErrorMessage(String text){
    //     errorMessageLabel.setText(text);
    // }

}
