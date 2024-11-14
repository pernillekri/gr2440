# Plant Tracker UI

---

This module implements the UI-logic for the PlantTracker-app, using javaFX.

## Java

- **SceneController**: A superclass containing methods that make it possible to switch between two different javafx scenes. All other classes/controllers in ui extends this class to give them the ability to jump from the corresponding scene to the next one using the path to the next.

- **RegisterController**: A class containing the logic for controlling the [registerPage.fxml]("\src\main\resources\ui\Register.fxml"). This class handles the login and registering process for the app. Extends the superclass SceneController. Switches to [HomePage.fxml]("\src\main\resources\ui\HomePage.fxml") when a user has attempted to do either log in or register and was successfull.

- **HomepageController**: Class that containing the logic controlling [HomePage.fxml]("\src\main\resources\ui\HomePage.fxml"). This class shows to the user the tasks they have to perform on the current day. Extends the superclass SceneController. Is able to switch to the scenes [PlantPage.fxml]("\src\main\resources\ui\PlantPage.fxml") and [ProfilePage.fxml]("\src\main\resources\ui\ProfilePage.fxml") at the users command.

- **PlantPageController**: Class containing the logic controlling the [PlantPage.fxml]("\src\main\resources\ui\PlantPage.fxml"). In this scene, the user is presented with an overview of all the plants on its profile. It also has the ability to add new plants, delete old plants, and change the current plants saved in the profile. Is able to switch to the scenes [HomePage.fxml]("\src\main\resources\ui\Homepage.fxml") and [ProfilePage.fxml]("\src\main\resources\ui\ProfilePage.fxml") at the users command.


- **ProfilePageController**: Class containing the logic controlling the [ProfilePage.fxml]("\src\main\resources\ui\ProfilePage.fxml") which shows the user all the information that is saved in the respective profile. It also gives the user the ability to change this information. Is able to switch to the scenes [HomePage.fxml]("\src\main\resources\ui\Homepage.fxml") and [PlantPage.fxml]("\src\main\resources\ui\PlantPage.fxml") at the users command.

## Resources

This folder contains three different subfolders with resources assisting the ui controllers.

### css
This folder contains one [css stylesheet](/src/main/resources/css/PlantTrackerStylesheet.css). The stylesheet is simply used to standardise the styling of some fxml elements that are supposed to look similar. For example, a lot of the buttons in the app are designed to have the same appearance, as such they are all given the same styleclass and therefore the same styling.

### images
Contains only one image to give the appearance of a profile icon in the profilePage, see picture.

### ui
A folder containing all the fxml files connected to the ui controllers. Most of these files contains all fxml elements it uses from the beginning, while in PlantPage.fxml, elements are added using the java controller during the usage of the app.

## Architecture

[UI class diagram](../../Docs/resources/diagrams/classDiagramUI.puml).
