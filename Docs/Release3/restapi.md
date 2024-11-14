# PlantTracker API

## Running the app

To run the project with the REST API, follow these steps:

1. Navigate to the `PlantTracker` folder and run the command `mvn clean install`.
2. Start the server: Navigate to the `restapi` folder with `cd restapi` and then run `mvn spring-boot:run`
3. To run the application with API integration, use the command `mvn javafx:run` from the `PlantTracker/ui` folder in another terminal. Click the "Enable remote mode"-button to connect the app to the server.

If several computers want to connect to a server hosted on another computer, modify the `Uri` in the `RemotePlantTrackerPersistence` baseURL-field to the IPv4 address of the server host on both the hosts computer and on the clients computer. Format: `http://<ip-address>:<port>/api/`.

---

## Overview

### Endpoints

#### Base Endpoint

There are no available methods at the base endpoint.

#### Some important profile endpoints

**URL:** `http://localhost:8080/api/profile`

- **POST** `/create` - Creates a new user profile.
  - **URI:** `http://localhost:8080/api/profile/create`
  - **Body:** JSON object containing `name`, `age`, `username`, `password`, and `token`.
  - **Returns:** 201 CREATED and the profile’s unique `token` if created successfully, or 409 CONFLICT if the username already exists.

- **GET** `/loadAll` - Retrieves all profiles.
  - **URI:** `http://localhost:8080/api/profile/loadAll`
  - **Returns:** 200 OK and JSON array of all profiles or 404 NOT FOUND if none are found.

- **POST** `/login` - Authenticates a user profile.
  - **URI:** `http://localhost:8080/api/profile/login`
  - **Body:** JSON object containing `username` and `password`.
  - **Returns:** 200 OK and the profile’s `token` if authentication is successful, otherwise 401 UNAUTHORIZED.

- **POST** `/loadProfile` - Retrieves a profile by `username` and `password`.
  - **URI:** `http://localhost:8080/api/profile/loadProfile`
  - **Body:** JSON object containing `username` and `password` fields.
  - **Returns:** 200 OK and JSON object of the profile if found, or 404 NOT FOUND if not found.

#### Some important plant endpoints

**URL:** `http://localhost:8080/api/plant`

- **POST** `/add` - Adds a plant to a profile.
  - **URI:** `http://localhost:8080/api/plant/add`
  - **Body:** JSON object with `profileToken`, `plantToken`, `plantName`, `plantType`, `plantWateringdays` and `plantAge`.
  - **Returns:** 201 CREATED and `true` if plant is successfully added, 409 CONFLICT and `false` if there’s a conflict.

- **GET** `/load/{plantToken}/{profileToken}` - Retrieves a plant by its `plantToken` and the associated `profileToken`.
  - **URI:** `http://localhost:8080/api/plant/load/{plantToken}/{profileToken}`
  - **Returns:** 200 OK and JSON object of the plant if found, otherwise 404 NOT FOUND.

- **PUT** `/change/name` - Changes the name of a plant.
  - **URI:** `http://localhost:8080/api/plant/change/name`
  - **Body:** JSON object with `profileToken`, `plantToken`, and `newName`.
  - **Returns:** 200 OK and `true` if the update is successful, otherwise 409 CONFLICT.

- **PUT** `/change/age` - Changes the age of a plant.
  - **URI:** `http://localhost:8080/api/plant/change/age`
  - **Body:** JSON object with `profileToken`, `plantToken`, and `newAge`.
  - **Returns:** 200 OK and`true` if the update is successful, otherwise 400 BAD REQUEST.

- **DELETE** `/delete` - Deletes a plant from a profile.
  - **URI:** `http://localhost:8080/api/plant/delete`
  - **Body:** JSON object with `profileToken` and `plantToken`.
  - **Returns:** 200 OK and `true` if deletion is successful, otherwise 409 CONFLICT.

#### Watering Days endpoints

- **POST** `/add/day` - Adds a watering day to a plant in a profile.
  - **URI:** `http://localhost:8080/api/plant/add/day`
  - **Body:** JSON object with `profileToken`, `plantToken`, and `day`.
  - **Returns:** 200 OK and `true` if the day is successfully added, otherwise 409 CONFLICT.

- **DELETE** `/remove/day` - Removes a watering day from a plant in a profile.
  - **URI:** `http://localhost:8080/api/plant/remove/day`
  - **Body:** JSON object with `profileToken`, `plantToken`, and `day`.
  - **Returns:** 200 OK and `true` if the day is successfully removed, otherwise 409 CONFLICT.
