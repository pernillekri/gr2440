# Description of the App

**PlantTracker** is a user-friendly app designed to make plant care simple and organized. The app allows users to keep track of all their plants and their individual watering needs, ensuring that plants receive the right care at the right time.

## Functionality

PlantTracker offers registration and login for multiple users. Upon logging in, each user can create their own plant collection and set watering days for each plant. The login process is straightforward, requiring only the user's name and age for registration.

On the app's homepage, the user receives a daily overview of which plants need watering, day by day. The week is clearly labeled with a week number, and the overview updates automatically when a new week begins. Users also have the option to add new plants to their collection by clicking a "+" icon in the navigation bar on the page.

The app also includes a dedicated page for managing the logged-in user's plants. Here, a complete list of all registered plants is displayed. Users can click on each plant to modify information, including watering days, age, name, or to add notes about the plant.

## Project Structure

The project is divided into three main modules:

- **core**: Contains the core functionality and logic of the application. Contains the code for the project.
- **ui**: Contains the user interface and controllers.
- **persistence**: Contains a all logic that pertains to storing data using json. All seriealizer and deseriealizer classes are heavily inspired by those in the
todo-list-example(https://gitlab.stud.idi.ntnu.no/it1901/todo-list)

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
This is the data storage part of the project and it includes:

- "PlantTrackerPersistence": The main persistence class that contains all the logic for saving and loading data from a json file.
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

### Resources 
The resources folder ("resources") contains FXML files for the user interface:

- "ProfilePage.fxml": The interface for the profile page.
- "HomePage.fxml": The interface for the home page.
- "PlantPage.fxml": The interface for the plant page.
- "Register.fxml": The interface for the register page.


## UI: how the app looks like

### Log in/register

![Registration page](\ui\src\main\resources\image.png)
Figure 1: When an user opens the app, they are met with the screen above. The user can choose wither they want to register into the app, or log into an existing profile.

![Registration](./ui/src/main/resources/images/firstpage.png)
Figure 2: If the user chooses to register for the first time, they are met with the screen above. Here, the user must fill out their name and age.

![Registration](./ui/src/main/resources/images/register1.png)
Figure 3: After choosing their name and age, they will enter the page above after clicking next. Here they will have to choose a username and a password.

![Login](./ui/src/main/resources/images/login.png)
Figure 3: If the uses chooses to log in instead of registering, they only need to fill out their username and password to enter the app.

### Home screen

![homepage](/ui/src/main/resources/images/homepage.png)
Figure 4: The current appearance of the home screen is shown here. Each day, the user sees the tasks for that day, including which plants need watering.

### Plants
![Plantpage](./ui/src/main/resources/images/plantpage.png)
Figure 5: Displays all the plant you have added to your profile

### Profile

![profilepage](./ui/src/main/resources/images/profilepage.png)
Figure 5: by opening your own profile, the user is able to change their name and/or their age. The log out function is alo located here.

## User Stories
The following user stories will represent the motives behind the features in the PlantTracker application.

**User Story 1:**
As a user, I want to be able to log onto the app and view my homescreen. When I register a profile, my information (name and age) should be saved. This is because i want to be able to log into the plantTracker at later times, and not have to register every time i enter the app.

**User Story 2:**
As a user, I want to add plants to my plant inventory, including details such as their name, age, and watering schedule. This is because i want to have an overview over all my plants, which will make it easier to take care of the plants. I also want to be able to change my user information in the app, in case i want to make a change to my personal information.

**User Story 3:**
As a user, I want to have an overview of all my plants and see the specific days they need to be watered. This will make it easier for me to manage the care of my plants and be reminded when i need to water them in case i forget.

**User Story 4:**
As a user, I want to be able to change my profile's details, such as the profile name, age, username and password because this information might change in the future or i will want to change it for other reasons.

**User Story 5:**
As a user, I want to be able to modify a plant's attributes, such as its watering days, name, age, and type. I also want the option to delete a plant from my inventory. This is important because i might want to change this in future in case i made mistakes when making the plant. This is also relevant for when i change the location or the environment that my plants are in and I they need different care routines. Or in case they die.

**User story 6:**
As a user i want to see a homepage with an overview of all the tasks i need to complete during the day, and be able to check off the tasks when i am done. This makes it easier for me to have oversight over all my plants needs.

## UML diagrams
**Class Diagrams**
![Classdiagram for the core package](./ui/src/main/resources/images/umlClassDiagram.png)

## Testing 
The project also includes tests for the different classes to ensure that the app is working as it is supposed to work.
Testing has been conducted using JUnit for unit testing, and JaCoCo for code coverage analysis, which verifies the extent of code executed during testing.

**The test classes that test the performance of the code are the following:**

In the core module:

- "PlantTest.java": tests the Plant.java class
- "ProfileTest.java": tests the Profile.java class
- "PlantTrackerTest.java": tests the PlantTracker.java class

In the persistence module:

- "PlantTrackerPersistenceTest.java": tests the PlantTrackerPersistence.java class

In the ui module:

- "AppTest.java": tests the App.java class
- "HomePageTest.java": tests the HomePageController.java class
- "PlantPageTest.java": tests the PlantPageController.java class
- "ProfilePageTest.java": tests the ProfilePageController.java class
- "RegisterTest.java": tests the RegisterController.java class

## Codequality
Codequality is ensured by using tools that checks for inconsistent language and violations of coding conventions in java. We have installed checkstyle and imported the Google's Java Style Checkstyle Coverage. Possible violations will be reported in the terminal, as we have not been able to generate a html report. We have also taken to use spotbugs, which reports possible neglect in our code in the terminal. Lastly we use the Jacoco-plugin to report the level of coverage that our jUnit tests reach and generate a html-page.

**Notes:**
*Link to Eclipse Che, Java version and build: Maven version is referred in the outermost READ.ME file*

*Additional user stories or pages (such as an overview of all owned plants) will be added as the app's development progresses*

*The "+" icon to add more plants to the users inventory is not yet implemented, hence no picture is attached*
