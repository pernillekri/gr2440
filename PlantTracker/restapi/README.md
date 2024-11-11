# PlantTracker Restapi

The restapi module provides a set of RESTful endpoints for managing user profiles and plant data in the PlantTracker application.

## Profile Management

- **Create a new profile** with name, age, username, and password.
- **Log in** using username and password, returning a user token.
- **Load or update profile details** (e.g., change name, age, username, or password), or **check if a profile exists** based on token or username.

## Plant Management

- **Add plants** to a user's profile.
- **Retrieve or update plant details** using a plant token and a profile token.

The module is built using Spring Boot and leverages the `JsonPlantTrackerPersistence` class to interact with the backend storage for both profiles and plants.
Each endpoint is designed to handle different operations, with HTTP status codes returned based on the success or failure of the operations.
