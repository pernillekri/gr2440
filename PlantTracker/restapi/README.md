## Restapi

The development of the PlantTracker REST API focused on creating a modular system, dividing the application into a backend REST API and a client interface. Implemented in Spring Boot, the REST API manages operations such as profile creation, plant tracking, and JSON-based storage.

### Project Structure and File Interaction

The key components of the PlantTracker application interact as follows:

1. **RemotePlantTrackerPersistence**  
   This class acts as the intermediary between the client interface and the REST API. It sends HTTP requests (e.g., GET, POST, PUT, DELETE) to the `RestApiController`, depending on the required operation.

2. **RestApiController**  
   The `RestApiController` is the main entry point for handling HTTP requests sent by `RemotePlantTrackerPersistence`. Each request is processed according to the operation type, and the controller calls on `JsonPlantTrackerPersistence` to make changes to the JSON file or retrieve data.

3. **JsonPlantTrackerPersistence**  
   This class handles all data persistence. When called by the `RestApiController`, it:
   - Reads from or writes to the JSON file to store and manage profile and plant data.
   - Once operations are complete, it returns the required data or operation status to the `RestApiController`.

4. **Data and Response Flow**  
   Once `JsonPlantTrackerPersistence` has completed the requested data operation, it returns the results to `RestApiController`, which then sends the appropriate HTTP response (status and, if applicable, data) back to `RemotePlantTrackerPersistence`.

5. **PlantTrackerApp**  
   This class is responsible for starting the Spring Boot server, initializing the REST API and enabling it to handle requests from the client.
