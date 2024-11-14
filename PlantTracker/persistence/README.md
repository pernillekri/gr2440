# PlantTracker Persistence

This module manages data storage for a `PlantTracker` instance, supporting both **local** and **remote** storage options.

- **PlantTrackerPersistence**: An interface implemented by both `JsonPlantTrackerPersistence`, and `RemotePlantTrackerPersistence` used to define the required method for both local and remote data persistence.

- **JsonPlantTrackerPersistence**: The main class responsible for managing the persistence of PlantTracker data, saving and loading data in JSON format.

- **RemotePlantTrackerPersistence**: The RemotePlantTrackerPersistence class uses HTTP requests to interact with a remote server. This is done to enable saving, loading, and updating of Profile and Plant objects. It utilizes the RestTemplate to send data to and retrieve data from RESTful API endpoints for operations like adding plants, updating profile details, and checking profile existence.

- **Internal Package**: Contains the  *Plant, Profile and PlantTracker Serializers/Deserializers*. These classes, `PlantSerializer`, `PlantDeserializer`, `ProfileSerializer`,`ProfileDeserializer`, `PlantTrackerSerializer` and `PlantTrackerDeserializer` handle the specific serialization and deserialization of `Plant` ,`Profile`  and `PlantTracker`objects, converting them to and from JSON.

## Architecture

![Classdiagram for the persistence package]("../../../../Docs/resources/diagrams/classDiagramPersistence.puml")


