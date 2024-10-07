## Domain Logic

## User Interface



## Persistence

### Overview
The PlantTracker persistence classes are designed to handle the storage and retrieval of user profiles and their associated plants in a JSON file format. This functionality enables users to maintain their data between sessions and provides a straightforward way to manage profiles and their respective plants.

### File Storage
All profiles created in the PlantTracker application are stored in a JSON file located in the user's home directory. The default filename is PlantTracker.json. The application creates the file if it does not exist and ensures that it is organized in a way that can be easily loaded and modified. 

### Hierarchy
The main logic for the persistance is contained in the PlantTrackerPersistence.java class. 