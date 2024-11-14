# PlantTracker Core

---

This package contains the core logic for the PlantTracker application.

It consists of the [PlantTracker](../../PlantTracker/core/src/main/java/core/PlantTracker.java) class, which manages profiles saved in the application and the profile currently logged in.

The class [Profile](../../PlantTracker/core/src/main/java/core/Profile.java) represents user profiles in the app, while [Plant](../../PlantTracker/core/src/main/java/core/Plant.java) represents a plant object that each profile can own in its inventory.

[UserToken](../../PlantTracker/core/src/main/java/core/UserToken.java) is used to store the token of the profile currently logged in.

## Architecture

![Classdiagram for the persistence package]("../../../../Docs/resources/diagrams/classDiagramCore.puml")
