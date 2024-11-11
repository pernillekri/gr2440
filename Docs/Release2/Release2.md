# Release2.md

## Domain Logic

We have added username and password as the requirements to log into the app. To achieve this we have changed some of the logic in the profile class. For this release we have also added the ability to manage plants in the Profile class, as well as added methods in the Plant class.

## Architecture

The projectstructure and architecture is explained and updated in the readme for the PlantTracker project.
[Link to overview of the project structure.](../../PlantTracker/README.md#project-structure)

[Link to uml class diagram](../../PlantTracker/README.md#uml-diagrams)

## User Interface

For this release we have not changed the interface a very considerable amount. We have made the HomepageController, RegisterController and the profilePage controllers available for the user to enter. Going forward, we plan to extend the existing controllers as well as implementing the plantPageController. We have added som responsive button visuals which makes the app more user friendly. We did this using css, but have not utilised this to the fullest extent, but plan on taking more advantage of this going forward. We have added som more steps to the registration process which came as a consequence of adding username and password as the login parameters.

## Persistence

We have decided to use implicit persistence. For this release we have implemented persistence using json file storage. The persistence module contains a package called json which again contains the class file PlantTrackerPersistence. This file is responsible for managing the storage of input data and loading of said data, which it has methods to accomplish. The package also contains a subpackage with all serializers and deserializers that make it possible to convert the classobjects to json objects using a jackson objectmapper. These serializer classes are heavily inspired by those in the Todolist-example we were provided in the subject repositry.

### Overview

The PlantTracker persistence classes are designed to handle the storage and retrieval of user profiles and their associated plants in a JSON file format. This functionality enables users to maintain their data between sessions and provides a straightforward way to manage profiles and their respective plants.

### File Storage

All profiles created in the PlantTracker application are stored in a JSON file located in the user's home directory. The default filename is PlantTracker.json. The application creates the file if it does not exist and ensures that it is organized in a way that can be easily loaded and modified.

### Hierarchy

The main logic for the persistance is contained in the PlantTrackerPersistence.java class. this class uses deserializers and serializer classes to save and read data from a json file. tha PlantTrackerDeserializer class uses the ProfileDeserializer to decode each profile contained in the planttracker. In turn the ProfileDeserializer uses the PlantDeserializer class to decode each individual plant in the profile. This explains the hierarcy of the persistence (de)serializers.

The structure in the JSON- file is similar to the hierarchy of the serializers and deserializers. In the file, a plantTracker JSON-object contains a list of Profile JSON- objects, and each Profile JSON- object can contain a list of Plant JSON- objects, in a pyramid like structure.

```json
{
  "profiles" : [ {
    "first_name" : "Jonathan",
    "last_name" : "Johnson",
    "username" : "JonnyBoy",
    "password" : "jonny79",
    "age" : 20,
    "plants" : [ ]   //Jonathan does not own any plants yet.
  }, {
    "first_name" : "Jenny",
    "last_name" : "Johnson",
    "username" : "JenJen",
    "password" : "jenni03",
    "age" : 21,
    "plants" : [ {
      "name" : "Patricia",
      "type" : "orchid",
      "age" : 1,
      "watering_days" : [ "Monday", "Tuesday" ]
    } ]
  }
}
```

## Testing
In this release we have tested the majority of the codes(about 70%). In the ui module tests, our testing ability has been limited by the controllers not being fully completed during the developement of this release. This will be completed before the 3rd release. Some of the tests in the ui module lack some validation testing because that requires a larges use of mocking, which is something we will get further into during the implementation of the 3rd deliverable.

## Working habits

During the period of this deliverable we have been working quite consistently and distributed work evenly to all the participants in this project. We have also been working in pairs where two of us have concentrated on certain issues while the others on different issues. This have allowed us to be more efficient solving certain problems. However we have reflected over the fact that we could have made a more precise plan in advance. In addition to this we realise that we should have added codequality plugins earlier in process, as this is something we should have been working on from the beginning and spent a lot of time in the end fixing. Testing was something that we started implementing into our project quite early, which we are happy about.
When it comes to issues, we have been working with these consistently. However for the next deliverable we plan to be more concise with our issues in the beginning of the working period so that we can distribute them evenly.  




