# Contributions to PlantTracker Project

This file describes each team member’s contributions to the PlantTracker project. Below is a brief summary describing their main contributions.

---

## Member 1: Emma Ventsislavova Ruhcheva

- **Main Responsibilities:** Responsible for persistence, testing, REST API, and methods in Profile and Plant classes in core.
- **Contributions:**  During the project I took the lead on designing and implementing the persistence module, which involved creating methods for serializing and deserializing plant and profile data in JSON format. This module enables data storage and retrieval, ensuring user data is consistently saved and loaded across sessions. During release 3 I collaborated with Siri Skjørestad to implement the REST API, allowing data interaction between frontend and backend.
I further developed and refined numerous methods in both the Profile.java and Plant.java classes, managing core functionalities like validation, profile/plant comparison, managing plants within profiles, and handling profiles within the PlantTracker instance. I was responisible for testing the persistence and a portion of the core layer to ensure reliability, creating JUnit tests to validate data handling across modules.

---

## Member 2: Siri Skjørestad

- **Main Responsibilities:** Led the setup and implementation of the REST API, managed persistence files, and created extensive testing for both the REST API and UI controllers.
- **Contributions:** Together with Emma, I worked on setting up the Spring Boot server and implementing the REST API controller to enable communication between RemotePlantTrackerPersistence and JsonPlantTrackerPersistence. This setup allows the application to function in both local mode (direct JSON file access) and remote mode (access via the REST API). My main responsibility was implementing the REST API, including organizing secure and consistent data handling by using unique tokens for profiles and plants. I also created tests for the REST API to verify correct server handling of requests and data. I have also made UI tests together with Jessica (primarly in release 2).

---

## Member 3: Jessica Shuyue Liu

- **Main Responsibilities:** Responsible for the user interface (e.g., JavaFX, frontend).
- **Contributions:**

---

## Member 4: Pernille Sigriddatter Gulstad Kristensen

- **Main Responsibilities:** Responsible for the user interface (e.g., JavaFX, frontend).
- **Contributions:**

---
