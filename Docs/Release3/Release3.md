# Documentation for Release 3

This is an overview of our work for release 3.

## New Implementations

For our third release, our objective was to expand the app's functionality while simultaneously integrating the REST API. Throughout this process, we maintained a strong emphasis on code quality.

These were our goals for expansion:

- Functionality for the plant page and home page ([Userstory 5, userstory 2 and userstory 3](../../PlantTracker/README.md#user-stories))
- Create Rest API and adapt application to incorporate it
- Allow users to choose between remote and local mode
- Implement Jpackage and Jlink
- Create tests for both the old and new implementations

### IMPORTANT: about creating .exe file and implementing restapi module

When starting with implementing the RestApi module we landed on the use of `RestTemplate` rather than `HttpClient` in RemotePlantTrackerPersistence.java. This idea came from the documentation for SpringBoot: [Spring RestTemplate Documentation](https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/web/client/RestTemplate.html). However, while trying to create the executional file, **though we managed to create the .exe file as the project explicitly states** using jpackage commands, we were unable to run it. We were then informed by multiple sources that this is due to our use of RestTemplate, and its incompatibility with jlink.

`RestTemplate` integrated well into our application so we assumed that it was interchangeable with `HttpClient`. We tested each method in the implementation with both Postman and unit tests (using Junit), so we were quite certain that this interpretation would fulfil the project requirements despite the slight deviation. We ended up spending a lot of time trying to figure this out but failed to find a solution. To conclude, we managed to create the .exe file in two different ways and the following are the steps needing to do so:

### Attempt 1: using jpackage instead of jlink

1. Navigate to the plantTracker folder: `cd PlantTracker`
2. Run the command mvn clean package
3. Navigate to the ui folder: `cd ui`
4. Run the command: `jpackage --input target --name PlantTracker --main-jar ui-0.0.1-SNAPSHOT.jar --main-class ui.App --type exe`
5. Now, there is a .exe file called `PlantTracker-1.0.exe` in the ui-folder

### Attempt 2:
The results of this attempt can be found and tested in the 50-jlink branch

1. Download the installasjons mentioned bellow with the following versions
- WiX Toolset version 3.14
- JavaFX SDK version 23.0.1

JavaFX SDK was downloaded from Gluon: https://gluonhq.com/products/javafx/

2. When the folder has been downloaded, extract it and copy the file path. %your file path%/javafx-sdk-23.0.1/lib (this will be refered to as %your file path% from here on out)

Here is an example of %your file path% = C:\javafx-sdk-23.0.1\lib

3.Navigate to the PlantTracker directory in terminal:
Commands:
- `cd PlantTracker`
- `mvn clean install`
- `cd ui`

To get a Java-runtime-folder in the target folder use the following command:

- `jlink --module-path "%your file path%;target/jar/ui.jar" --add-modules javafx.controls,javafx.fxml,javafx.graphics --output target/java-runtime`

To get a dist folder in target that contains the .exe file:

- `jpackage --name PlantTracker --app-version 1.0.0 --input target/jar --main-jar ui.jar --main-class ui.App --dest target/dist --runtime-image target/java-runtime`

Open the dist-folder in the file explorer, this is where the `PlantTracker-1.0.0.exe` file can be found.

Open C:\Program Files\PlantTracker\app, opening the ui.jar file found within this folder should run the app.

## Workflow

When planning our five week sprint for the third release, there were a couple of things we established that really contributed to the productivity and success of our team project.

### Pair programming

We found the introduction of pair programming for the second release to be an efficient way of maintaining an overview of and completing tasks. This lead to the decision to continue incorporating this work practice. However, there were certain tasks that were better suited for independent programming so a combination of both strategies was used. We would still like to point out that most of the code was written using pair-programming.

### Scrum roles

Seeing as our team only consisted of four members, we decided to refrain from delegating the traditional scrum roles permanently as we found this to be somewhat inflexible. However, we still kept the role of product owner and scrum master in mind when planning and working and would take turns being responsible for facilitating the scrum process and product backlog.

During this sprint, we had weekly stand-ups on Monday mornings where we discussed what we accomplished each week, the problems we faced and our goals for the coming week. This was also where we delegated and established potential pair-programming tasks. We spent around 15 minutes on the stand-up in itself but it became part of our routine to sit and work for a couple of hours on Mondays and usually one other day of the week. Overall, these meetings were a great way of making sure we were on the same page and reaching our internal deadlines.

### Git / Gitlab

Gitlab was the backbone organising our work and sprint backlog, and we used it for all types of planning code. We found the use of issues to be especially valuable and would create a new one whenever we discovered the need for a new implementation or feature. During each weekly meeting we would update the issue tags related to progress (not started, in progress, completed etc.) and importance (low, mid, high). We also used tags to differentiate the issues according to the relevant user stories. The labels made it much easier to gain an overview of our project when for example viewing our issue boards.

As with the previous releases, we would always create a branch for any any issue we began to work on and push the changes we made locally. Our commits contained detailed descriptions (including a header, body and footer) of the changes made. We also noted the issue number and whether the commit/issue was co-authored by anyone else in the group in the footer. When pushing to the master branch, it was important to make sure the application and tests ran without failures, one way we solved this was through assigning group members as reviewers before merging. This was a great way to catch any errors and bugs that were missed. One small issue we encountered during the last release was not pushing, pulling and merging often enough which resulted in a slight inconvenience when it came to avoiding merge conflicts and updating versions of each other's codes. It therefore became a larger focus during this release, especially when it came to merging more regularly into the master branch.

## Persistence

Our main concerns during developing the PlantTracker app arose in the implementation of the persistence module. The persistence module, designed to store and manage user profiles, operates by loading all profiles from a JSON file into a list, iterating through this list to locate the appropriate profile, modifying it, and then saving the entire list back to the JSON file. This design choice, though functional for small-scale use, becomes unsustainable at scale. As the number of profiles grows, this process will require significant time and resources due to the need to repeatedly load, modify, and rewrite all profiles for any update.

JSON, as a data structure, is not optimized for high-frequency access and update operations on large datasets, primarily because it lacks the key-value access offered by databases. Using a database would be a more sustainable solution, as it would allow more efficient lookups and modifications without reading and writing the entire data set. However, due JSON being in the course's requirements, we concluded that this is the only way. This allowed us to meet the project requirements and deadlines, but it presents potential long-term inefficiencies in data handling.

## Restapi

Our main challenges in developing the PlantTracker REST API was designing the API structure and managing data storage. Initially, we took inspiration from the todolist example, but we quickly realized it did not align with our project’s structure as well as anticipated (read "Important" above in this file). Instead, we kept the `PlantTrackerPersistence.java` class as it was in release 2, renaming it to `JsonPlantTrackerPersistence.java` and converting its void methods to booleans to support HTTP responses. We also created a `PlantTrackerPersistence.java` interface, which both `JsonPlantTrackerPersistence.java` and a new `RemotePlantTrackerPersistence.java` class implement.

`RemotePlantTrackerPersistence.java` sends HTTP requests to `RestApiController.java`, which then calls the corresponding method in `JsonPlantTrackerPersistence.java` to access the JSON file and return the data or a boolean. The `RestApiController.java` constructs an HTTP status and response, returning it to `RemotePlantTrackerPersistence.java`. The REST API supports profile and plant creation, retrieval, and updates, with each profile and plant using a unique authentication token.

## Testing

In this release we have tested the majority of the code. In each module, we have reached between 90-99% coverage, except the restapi module, where we cover about 85%. The code that is not covered are a few IO-exceptions in the restapi-controller. The reason we skipped testing those exceptions is that we focused on implementing a larger scale of functionality, and since the application is working without throwing any IO-exceptions, we decided to aim for coverage below 100%.

For this release we were motivated to use **Test-driven development (TDD)**, though because of lack of experience in projects of this size, we were afraid to create tests for a number of methods that is too ambitious. Therefore we settled for testing in the following iteration:

1. Plan the feature and the methods needed to implement it.
2. Plan the required unit-tests.
3. Write the methods, and then the test code (immediately), to test the methods.
4. Update the methods if they do not meet the unit-test requirements.

This testing approach allowed us to identify non-functional code early in the process, inspired by Test-driven development.

### Integration testing

Integration testing was implemented in the restapi tests, as they need both the core and persistence modules to work correctly together with the restapi module.

### Test coverage for core module
![core jacoco report](../resources/images/coretestcoverage.png)

### Test coverage for persistence module
![persistence jacoco report](../resources/images/persistencetestcoverage.png)

### Test coverage for ui module
![ui jacoco report](../resources/images/uitestcoverage.png)

### Test coverage for restapi module
![restapi jacoco report](../resources/images/restapitesstcoverage.png)

## Functionality / User Interface

### Logging in and Registering

The register page manages user registration and login. It guides new users through profile creation by asking for their full name, birthday, username, and password, and also facilitates the login process for returning user through the use of their username and password. Upon successfully logging in, the user is taken to the home page.

![Register and login page](./screenshots/registerdiagram.jpg)

### Homepage

The Homepage is where users can see their daily tasks related to plant care. It displays a personalized greeting with the user’s first name and  a list of plants that need watering each day. Each task can be checked off, marking the plant as "watered" or resetting the task if unchecked. From here the user can navigate to the plant page or profile page.
![Homepage](./screenshots/homepage_diagram1.jpg)

### Plantpage

The PlantPage is where users can manage individual plant details and track their growth and watering days. It displays a list of plants added by the user, each with information like name, species, and watering schedule. Each plant has an option to see more details, where users can view or edit specific attributes such as the plant's age, name, and watering days. Users can also add new plants or delete plants they no longer wish to track. From the PlantPage, users can navigate to the home page or profile page.
![Plantpage](./screenshots/plantpagediagram.jpg)

### Profilepage

The ProfilePage allows users to view and edit their profile details, such as name, username, password, and birthday. It displays the user's full name, age, and profile picture and has input fields for making updates. From the Profile page, users can navigate to the home page or plant page.

![Profilepage](./screenshots/profilepagediagram.jpg)

### UML diagrams for release 3

[Package diagram](/Docs/resources/diagrams/packageDiagram.puml). More info about the structure of the project can be found [here](../../PlantTracker/README.md#directory-structure).

Class diagrams for [core](../resources/diagrams/classDiagramCore.puml), [persistence](../resources//diagrams/classDiagramPersistence.puml), and [ui](../resources/diagrams/classDiagramUI.puml). More info about the classes can be found in their respective README.md files.


Sequence diagrams showing important use cases, which shows the link between user interaction and what happens inside the system including REST calls can be found [here](../../PlantTracker/README.md#uml-diagrams)



