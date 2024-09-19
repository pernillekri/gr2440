# PlantTracker 

This project is an application that helps the user keep track of plants and watering times, developed in Java 17, using JavaFX for the user interface.

## Project Structure 
The project is divided into two main modules: 
- **core**: Contains the core functionality and logic of the application. Contains the code for the project. 
- **ui**: Contains the user interface and controllers. 

### "core" 
This is the core of the project and contains the following files and classes: 
- "PlantTrackerStorage": The storage system for user profiles. 
- "PlantTracker": The main class for the plant tracker. 
- "Plant": Plant class containing name, type, age, and watering days. 
- "Profile": Profile class containing name, age, and a list of plants. 
- "module-info.java": Module definition for the core component. 

### "ui"
This is the user interface for the project and includes: 
- "App.java": The main entry point for the user interface. 
- "ProfilePageController.java": Controller for profile viewing. 
- "RegisterController.java": Controller for the registration function of the app. 

### Resources 
The resources folder ("resources") contains FXML files for the user interface: 
- "ProfilePage.fxml": The interface for the profile page. 
- "HomePage.fxml": The interface for the home page. 
- "PlantPage.fxml": The interface for the plant page. 
- "Register.fxml": The interface for the register page. 

### Build System 
The project uses Maven 3.9.9 as the build system, with a "pom.xml" file that defines dependencies and build steps. 

## Testing 
The project also includes tests for the different classes to ensure that the app is working as it is supposed to work.

## Open in eclipse che
Follow this link to open the project in eclipse che: https://che.stud.ntnu.no/dashboard/#/load-factory?policies.create=perclick&url=https%3A%2F%2Fgitlab.stud.idi.ntnu.no%2Fit1901%2Fgroups-2024%2Fgr2440%2Fgr2440?new

## Run the project
All projects can be tried out by cd-ing into the corresponding folder and using `mvn`:

- compile with `mvn compile` (after `cd javafx-template` of course)
- test with `mvn test` (it should fail until you complete the RPN calculator)
- run with `mvn javafx:run` (it should open, but not work properly)
