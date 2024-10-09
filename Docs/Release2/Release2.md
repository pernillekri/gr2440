## Domain Logic
We have added username and password as the requirements to log into the app. To achieve this we have changed some of the logic in the profile class. For this release we have also added the ability to manage plants in the Profile class, as well as added methods in the Plant class.

## User Interface
For this release we have not changed the interface a very considerable amount. We have made the HomepageController, RegisterController and the profilePage controllers available for the user to enter. Going forward, we plan to extend the existing controllers as well as implementing the plantPageController. We have added som responsive button visuals which makes the app more user friendly. We did this using css, but have not utilised this to the fullest extent, but plan on taking more advantage of this going forward. We have added som more steps to the registration process which came as a consequence of adding username and password as the login parameters.

## Persistence
For this release we have implemented persistence using json file storage. The persistence module contains a package called json which again contains the class file PlantTrackerPersistence. This file is responsible for managing the storage of input data and loading of said data, which it has methods to accomplish. The package also contains a subpackage with all serializers and deserializers that make it possible to convert the classobjects to json objects using a jackson objectmapper. These serializer classes are heavily inspired by those in the Todolist-example we were provided in the subject repositry. 

### Overview
The PlantTracker persistence classes are designed to handle the storage and retrieval of user profiles and their associated plants in a JSON file format. This functionality enables users to maintain their data between sessions and provides a straightforward way to manage profiles and their respective plants.

### File Storage
All profiles created in the PlantTracker application are stored in a JSON file located in the user's home directory. The default filename is PlantTracker.json. The application creates the file if it does not exist and ensures that it is organized in a way that can be easily loaded and modified. 

### Hierarchy
The main logic for the persistance is contained in the PlantTrackerPersistence.java class. this class uses deserializers and serializer classes to save and read data from a json file. tha PlantTrackerDeserializer class uses the ProfileDeserializer to decode each profile contained in the planttracker. In turn the ProfileDeserializer uses the PlantDeserializer class to decode each individual plant in the profile. This explains the hierarcy of the persistence (de)serializers.

### Testing
In this release we have tested the majority of the codes(about 70%). In the ui module tests, our testing ability has been limited by the controllers not being fully completed during the developement of this release. This will be completed before the 3rd release. Some of the tests in the ui module lack some validation testing because that requires a larges use of mocking, which is something we will get further into during the implementation of the 3rd deliverable.