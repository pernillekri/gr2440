# Release1.md

## Domain Logic

We have implemented the start of our app’s domain logic through the classes: PlantTracker.java, Profile.java, and Plant.java. We began with creating PlantTracker.java as a moderator between the persistence function and the rest of the domain logic. We did this by creating a parent-child relationship pointer going from PlantTracker.java to Profile.java and from Profile.java to Plant.java. The preliminary constructors and member variables of these three classes are finished, however, we are missing a couple of hods (e.g. getters and setters) which we intend to implement in our next release.

## User Interface

We have a plan for how our user interface is structured and have implemented two of the screens/panes: the register/login page and the homepage. The user is now able to attempt logging in and registering an account and will either enter the homepage or receive an error message depending on whether they have made an account (in the same name) previously or not.

## Persistence

All profiles created in the app get stored in a CSV-file. The class “CSVPlantTrackerStorage.java” handles all file-operations, and a profile gets written to the file in the format: “first name, last name, age”. All methods in the “CSVPlantTrackerStorage”-class are accessed by the “PlantTracker”-class. The methods in the “CSVPlantTrackerStorage”-class are used by the “PlantTracker”-class to manage file storage when a profile is created, and its information is saved to files. Therefore, the first class is not used directly but serves as a helper class for the “PlantTracker”-class. We are also planning to store the plants in a file, but this will not be implemented in this version.