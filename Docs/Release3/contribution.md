# Contributions to PlantTracker Project

This file describes each team member’s contributions to the PlantTracker project. Below is a brief summary describing their main contributions.

---

## Member 1: Emma Ventsislavova Ruhcheva

- **Main Responsibilities:** Responsible for persistence, testing, REST API, and methods in Profile and Plant classes in core.
- **Contributions:**  During the project I took the lead on designing and implementing the persistence module, which involved creating methods for serializing and deserializing plant and profile data in JSON format. This module enables data storage and retrieval, ensuring user data is consistently saved and loaded across sessions. During release 3 I collaborated with Siri Skjørestad to implement the REST API, allowing data interaction between frontend and backend.
I further developed and refined numerous methods in both the Profile.java and Plant.java classes, managing core functionalities like validation, profile/plant comparison, managing plants within profiles, and handling profiles within the PlantTracker instance. I was responisible for testing the persistence module (both local and remote) and a portion of the core layer to ensure reliability, creating JUnit tests to validate data handling across modules.

---

## Member 2: Siri Skjørestad

- **Main Responsibilities:** Led the setup and implementation of the REST API, managed persistence files, and created extensive testing for both the REST API and UI controllers.
- **Contributions:** Together with Emma, I worked on setting up the Spring Boot server and implementing the REST API controller to enable communication between RemotePlantTrackerPersistence and JsonPlantTrackerPersistence. This setup allows the application to function in both local mode (direct JSON file access) and remote mode (access via the REST API). My main responsibility was implementing the REST API, including organizing secure and consistent data handling by using unique tokens for profiles and plants. I also created tests for the REST API to verify correct server handling of requests and data. I have also made UI tests together with Jessica (primarly in release 2).

---

## Member 3: Jessica Shuyue Liu

- **Main Responsibilities:** Responsible for the user interface and core modules and their testing.
- **Contributions:** I initially collaborated with Pernille Kristenten to set up the initial architecture in the core modules and implemented some of the methods and their validations. I then worked on the UI controller and core logic classes making sure the application was functional. This also included making the necessary adjustments to all modules in collaboration with the other members when there were changes in the persistence and rest-api modules. I was also responsible for testing the majority of the UI controllers and a large part of the core classes through the utilization of JUnit and Mockito mocking tools.

---

## Member 4: Pernille Sigriddatter Gulstad Kristensen

- **Main Responsibilities:** Responsible for the user interface (e.g., JavaFX, frontend).
- **Contributions:** In the beginning of the project I was responsible for developing the user interface of the app. Throughout the project I have continued working on adding and refining styles in various UI components. This included adding CSS stylesheets, developing styling features, and making UI changes for better useability and functionality. I developed the basis of all the FXML files and worked further on several of them.
I worked on the login and register features, creating and debugging related controllers as well as implemented functionalities and features in PlantPageController. In addition to this I developed the SceneController class. Most of this was done in collaboration with Jessica Shuyue Liu.
I was involved in creating and organizing the beginnings of the persistence module with Emma Ventsislavova Ruhcheva.
I was also responsible for integrating the codequality tools spotbugs and checkstyle. The latter of which was further implemented by Jessica Shuyue Liu.

---
