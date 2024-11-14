# Description of the App

**PlantTracker** is a user-friendly app designed to make plant care simple and organized. The app allows users to keep track of all their plants and their individual watering needs, ensuring that plants receive the right care at the right time.

## Functionality

PlantTracker offers registration and login for multiple users. Upon logging in, each user can create their own plant collection and set watering days for each plant. The registration process is straightforward, it requires the user to fill out four fields: name, birth date, username and password. Upon filling out the required information correctly, a user account is created allowing entry to the homepage.

On the app's homepage, the user receives a daily overview of which plants need watering which updates automatically when a new day begins. This overview is in the form of checkboxes that can be checked off to indicate that the task has been done.

Users also have the option to add new plants to their collection by clicking the "+" icon in the plantpage (which can be accessed through clicking on the button in the centre of navigation bar). Users can also click on pre-existing plants to modify their information, including watering days, age or name.

The profile page can be accessed through clicking on the rightmost icon in the navigation bar. The page gives users the ability to change the following account information: name, age, username and password.

## Project Structure

The project is divided into three main modules:

- **core**: Contains the core functionality and logic of the application. Contains the code for the project.
- **ui**: Contains the user interface and controllers.
- **persistence**: Contains a all logic that pertains to storing data using json. All seriealizer and deseriealizer classes are heavily inspired by those in the
todo-list-example(https://gitlab.stud.idi.ntnu.no/it1901/todo-list)

- **restapi**: This package contains REST API controllers which handles various HTTP requests to the application. This controller provides endpoints that enable CRUD (create, read, update, and delete) operations on both profile and plant objects.

### Directory structure

```
PlantTracker
├── core
│   └── src
│       ├── main
│       │   └── java
│       │       └── core
│       │           -- The Profile, Plant, and other main logic classes are in 
│       │              this package.
│       │           -- They are responsible for the main application logic.
│       └── test
│           └── java
│               └── core
│                   -- The test files for the core module are located in 
│                      this directory.
├── persistence
│   └── src
│       ├── main
│       │   └── java
│       │       └── json
│       │           -- The file-handling for the project, especially 
│       │              JSON persistence, is located in this directory.
│       └── test
│           └── java
│               └── json
│                   -- The test files for the persistence module are located in 
│                      this directory.
├── restapi
│   └── src
│       ├── main
│       │   └── java
│       │       └── controller
│       │           -- The Rest API controller for the project are located       
│       │              in this directory.
│       └── test
│           └── java
│               └── controller
│                   -- The test files for the REST API module are located in 
│                     this directory.
├── ui
│   └── src
│       ├── main
│       │   ├── java
│       │   │   └── ui
│       │   │       -- The user interface logic classes for the project are 
│       │   │            located in this directory.
│       │   └── resources
│       │       -- Contains the resources such as stylesheets and fxml files for 
│       │          the user interface.
│       └── test
│           └── java
│               └── ui
│                   -- The test files for the UI module are located in this directory.
```

### "core" 

This is the core of the project and contains the following files and classes:

- "PlantTracker": The main class for the plant tracker.
- "Plant": Plant class containing name, type, age, and watering days.
- "Profile": Profile class containing name, age, and a list of plants.
- "UserToken": contains token of the profile that is currently logged in to the app.
- "module-info.java": Module definition for the core component.

### "ui"

This is the user interface for the project and includes:

- "App.java": The main entry point for the user interface.
- "ProfilePageController.java": Controller for profile viewing.
- "RegisterController.java": Controller for the registration function of the app.
- "HomePageController": Controller for the homepage of the app.
- "PlantPageController": Controller for the page displaying all the plant objects.
- "SceneController": Controller which assists the other controllers in switching between two different scenes.

#### Resources

The resources folder ("resources") contains FXML files for the user interface:

- "ProfilePage.fxml": The interface for the profile page.
- "HomePage.fxml": The interface for the home page.
- "PlantPage.fxml": The interface for the plant page.
- "Register.fxml": The interface for the register page.

### "persistence"

This is the data storage part of the project and it includes:

- "PlantTrackerPersistence": The main persistence interface that contains all the logic for saving and loading data from a json file.
- "JsonPlantTrackerPersistence": class containing logic for saving directly to a json file.
- "RemotePlantTrackerPersistence": class that sends http requests to the restapi controller.
- "internal": a package containing all the deserializers and serializers used by "PlantTrackerPersistence".
- "internal/PlantTrackerSerializer": Class which serializes a PlantTracker object.
- "internal/ProfileSerializer": Class which serializes a Profile object.
- "internal/PlantSerializer": Class which serializes a Plant object.
- "internal/PlantTrackerDeserializer": Class which deserializes a PlantTracker object.
- "internal/PlantTrackerDeserializer": Class which deserializes a Profile object.
- "internal/PlantTrackerDeserializer": Class which deserializes a Plant object.
- "internal/PlantTrackerModule": Class which registers custom serializers and deserializers for the PlantTracker, Profile, and Plant classes which allows ObjectMapper to correctly handle objects related to the PlantTracker application

#### Persistence structure

The structure in the JSON- file is similar to the hierarchy of the serializers and deserializers. In the file, a plantTracker JSON-object contains a list of Profile JSON- objects, and each Profile JSON- object can contain a list of Plant JSON- objects, in a pyramid like structure. Each profile has a unique profile token of type `UUID`, that is used as a key to said profile. A plant object that a profile owns contains also a token field of the same type.

```json
{
  "profiles" : {
    "564f5669-dd80-487e-a5ac-da97ffa3e9cc" : {
      "first_name" : "Ola", 
      "last_name" : "Nordmann", 
      "username" : "olanordmann", 
      "password" : "hemmelig123", 
      "age" : 17, 
      "plants" : [ ]
    },
    "0c89d7a6-839f-4b0c-b8df-5f456b34341b" : {
      "first_name" : "Kari", 
      "last_name" : "Olsen", 
      "username" : "kariolsen03", 
      "password" : "topSecret", 
      "age" : 21, 
      "plants" : [ {
        "name" : "Rosaline", 
        "token" : "2dbe2fd5-4b63-4043-8fdd-44c07dcbba1a",
        "type" : "rose", 
        "age" : 0, 
        "watering_days" : [ "Monday", "Thursday", "Saturday" ]
      }, {
        "name" : "Zayn", 
        "token" : "8fe2a50f-ad3f-47a5-ac52-a46c5c2980be",
        "type" : "kaktus",
        "age" : 8,
        "watering_days" : [ "Sunday" ] 
      } ]
    }
  }
}
```

### RestAPI

This is the REST part of our project and contains the following classes:

- "PlantTrackerApp.java": The class that launches the REST server.
- "RestApiController": The main entrypoint for handling HTTP requests.

#### Logs

- "spring-boot-app.log": Is where log messages are stored, as defined in "application.properties", helping with debugging and tracking the server's activity.

#### Resources

- "application.properties": Sets logging levels to DEBUG and specifies where to save log files. It also enables web endpoint exposure for easier debugging.

## User Stories

The following user stories will represent the motives behind the features in the PlantTracker application.

**User Story 1:**
As a hobby gardner, I want to be able to log onto the app and view my homescreen. When I register a profile, my information (name and age) should be saved. This is because i want to be able to log into the plantTracker at later times, and not have to register every time i enter the app.

**User Story 2:**
As a indoor vegetable gardner, I want to add plants to my plant inventory, including details such as their name, age, and watering schedule. This is because i want to have an overview over all my plants, which will make it easier to take care of the plants. I also want to be able to change my user information in the app, in case i want to make a change to my personal information.

**User Story 3:**
As a grounds keeper, I want to have an overview of all my plants and see the specific days they need to be watered. This will make it easier for me to manage the care of the many plants that i am in charge of and be reminded when i need to water them in case i forget.

**User Story 4:**
As a beginner plantmom, I want to be able to change my profile's details, such as the profile name, age, username and password because this information might change in the future or i will want to change it for other reasons.

**User Story 5:**
As a user flower gardner, I want to be able to modify a plant's attributes, such as its watering days, name, age, and type. I also want the option to delete a plant from my inventory. This is important because i might want to change this in future in case i made mistakes when making the plant. This is also relevant for when i change the location or the environment that my plants are in and I they need different care routines.

**User story 6:**
As a greenhouse gardener, i want to see a homepage with an overview of all the tasks i need to complete during the day, and be able to check off the tasks when i am done. This makes it easier for me to have oversight over all my plants needs.

## UML diagrams

### Class Diagrams

![Classdiagram for the core package](../Docs/resources/diagrams/classDiagramCore.puml)

![Classdiagram for the persistence package](../Docs/resources/diagrams/classDiagramPersistence.puml)

![Classdiagram for the ui package](../Docs/resources/diagrams/classDiagramUI.puml)

### Sequence diagrams

**Diagram showing the proccess that happens in the system when user tries to log into the app, i.e. loading a profile object from storage using the rest server.**
[Login sequence diagram](../Docs/resources/diagrams/sequenceDiagramLogin.puml)

**Diagram showing the proccess that happens in the system when user tries to add a plant to their profile saving a saving a new plant object, in storage file using the rest server.**
[Adding plant sequence diagram](../Docs/resources/diagrams/sequenceDiagramSavePlant.puml)

### Package diagram

**Diagram showing the package structure in the PlantTracker app**
[PlantTracker package diagram](../Docs/resources/diagrams/packageDiagram.puml)

## Testing

The project also includes tests for the different classes to ensure that the app is working as it is supposed to work.
Testing has been conducted using JUnit for unit testing, and JaCoCo for code coverage analysis, which verifies the extent of code executed during testing.

**The test classes that test the performance of the code are the following:**

In the core module:

- "PlantTest.java": tests the Plant.java class
- "ProfileTest.java": tests the Profile.java class
- "PlantTrackerTest.java": tests the PlantTracker.java class

In the persistence module:

- "JsonPlantTrackerPersistenceTest.java": tests the JsonPlantTrackerPersistence.java class
- "RemotePersistenceTest.java": tests the RemotePlantTrackerPersistence.java class

In the ui module:

- "AppTest.java": tests the App.java class
- "HomePageTest.java": tests the HomePageController.java class
- "PlantPageTest.java": tests the PlantPageController.java class
- "ProfilePageTest.java": tests the ProfilePageController.java class
- "RegisterTest.java": tests the RegisterController.java class

In the restapi module:

- "RestApiControllerTest.java": tests the RestApiController.java and PlantTrackerApp.java classes

## Codequality

Codequality is ensured by using tools that checks for inconsistent language and violations of coding conventions in java. We have installed checkstyle and imported the Sun's Java Style Checkstyle Coverage. Possible violations will be reported in the terminal. We have also taken to use spotbugs, which reports possible neglect in our code in the terminal. Lastly we use the Jacoco-plugin to report the level of coverage that our jUnit tests reach and generate a html-page.

## Depencies and requirements

These are the requirements for the project:

- Java version: 17.0.0
- Maven version: 3.9.4
- JavaFX version: 17.0.8
- JUnit version: 5.10.0
- TestFX version 4.0.16-alpha
- Hamcrest version 2.2
- Mockito version 4.2.0
- JaCoCo version 0.8.8
- Checkstyle version 3.5.0
- Spotbugs 4.8.6.0
- SpringFramework version 3.3.4
- asm version 9.3
- Jpackage version 1.4.0

**Notes:**
*Link to Eclipse Che, Java version and build: Maven version is referred in the outermost READ.ME file*
