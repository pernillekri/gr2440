# PlantTracker 

This project is an application that helps the user keep track of plants and watering times, developed in Java 17, using JavaFX for the user interface.

## Project Structure 
The project is divided into two main modules: 

- **core**: Contains the core functionality and logic of the application. Contains the code for the project. 
- **ui**: Contains the user interface and controllers.
- **persistence**: Contains a all logic that pertains to storing data using json.

### "core" 
This is the core of the project and contains the following files and classes:  

- "PlantTracker": The main class for the plant tracker. 
- "Plant": Plant class containing name, type, age, and watering days.
- "Profile": Profile class containing name, age, and a list of plants.
- "CurrentProfileInfo.java": contains the information for the profile that is currently logged in the app.
- "module-info.java": Module definition for the core component.

### "ui"
This is the user interface for the project and includes: 

- "App.java": The main entry point for the user interface. 
- "ProfilePageController.java": Controller for profile viewing. 
- "RegisterController.java": Controller for the registration function of the app.
- "HomePageController": Controller for the homepage of the app.
- "PlantPageController": Controller for the page displaying all the plant objects.
- "SceneController": Controller which assists the other controllers in switching between two different scenes.

### "persistence"
This is the data storage part of the project and includes:

- "PlantTrackerPersistence": The main persistence class that contains all the logic for saving and loading data from a json file.
- "internal": a package containing all the deserializers and serializers used by "PlantTrackerPersistence".
- "internal/PlantTrackerSerializer": Class which serializes a PlantTracker object.
- "internal/ProfileSerializer": Class which serializes a Profile object.
- "internal/PlantSerializer": Class which serializes a Plant object.
- "internal/PlantTrackerDeserializer": Class which deserializes a PlantTracker object.
- "internal/PlantTrackerDeserializer": Class which deserializes a Profile object.
- "internal/PlantTrackerDeserializer": Class which deserializes a Plant object.
- "internal/PlantTrackerModule": Class which registers custom serializers and deserializers for the PlantTracker, Profile, and Plant classes which allows ObjectMapper to correctly handle objects related to the PlantTracker application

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
Testing has been conducted using JUnit for unit testing, and JaCoCo for code coverage analysis, which verifies the extent of code executed during testing.

## Codequality
Codequality is ensured by using tools that checks for inconsistent language and violations of coding conventions in java. We have installed checkstyle and imported the Google's Java Style Checkstyle Coverage. Possible violations will be reported in the terminal, as we have not been able to generate a html report. We have also taken to use spotbugs, which reports possible neglect in our code in the terminal. Lastly we use the Jacoco-plugin to report the level of coverage that our jUnit tests reach and generate a html-page.

## Open in eclipse che
Follow this link to open the project in eclipse che: https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2440/gr2440/-/tree/master?ref_type=heads?new

## Run the project
All projects can be tried out by cd-ing into the corresponding folder and using `mvn`:

- compile with `mvn compile` (after `cd javafx-template` of course)
- test with `mvn test` (it should fail until you complete the RPN calculator)
- run with `mvn javafx:run` (it should open, but not work properly)
