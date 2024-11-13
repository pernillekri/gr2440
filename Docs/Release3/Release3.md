# Documentation for Release 3

This is an overview of our work for release 3.

## New Implementations

For our third release, our objective was to expand the app's functionality while simultaneously integrating the REST API. Throughout this process, we maintained a strong emphasis on code quality.

These were our goals for expansion:

<li>Functionality for the plant page and home page
<li>Create Rest API and adapt application to incorporate it
<li>Allow users to choose between remote and local mode
<li>Implement Jpackage and Jlink
<li>Create tests for both the old and new implementations

## Workflow

When planning our five week sprint for the third release, there were a couple of things we established that really contributed to the productivity and success of our team project.

### Pair programming

We found the introduction of pair programming for the second release to be an efficient way of maintaining an overview of and completing tasks. This lead to the decision to continue incorporating this work practice. However, there were certain tasks that were better suited for independent programming so a combination of both strategies was used.

### Scrum roles

Seeing as our team only consisted of four members, we decided to refrain from delegating the traditional scrum roles permanently as we found this to be somewhat inflexible. However, we still kept the role of product owner and scrum master in mind when planning and working and would take turns being responsible for facilitating the scrum process and product backlog.

During this sprint, we had weekly stand-ups on Monday mornings where we discussed what we accomplished each week, the problems we faced and our goals for the coming week. This was also where we delegated and established potential pair-programming tasks. We spent around 15 minutes on the stand-up in itself but it became part of our routine to sit and work for a couple of hours on Mondays and usually one other day of the week. Overall, these meetings were a great way of making sure we were on the same page and reaching our internal deadlines.

### Git / Gitlab

Gitlab was essential when it came to organising our work and sprint backlog. We found the use of issues to be especially valuable and would create a new one whenever we discovered the need for a new implementation or feature. During each weekly meeting we would update the issue tags related to progress (not started, in progress, completed etc.) and importance (low, mid, high). We also used tags to differentiate the issues according to the relevant user stories. The labels made it much easier to gain an overview of our project when for example viewing our issue boards.

As with the previous releases, we would always create a branch for any any issue we began to work on and push the changes we made locally. Our commits contained detailed descriptions (including a header, body and footer) of the changes made. We also noted the issue number and whether the commit/issue was co-authored by anyone else in the group in the footer. When pushing to the master branch, it was important to make sure the application and tests ran without failures, one way we solved this was through assigning group members as reviewers before merging. This was a great way to catch any errors and bugs that were missed. One small issue we encountered during the last release was not pushing, pulling and merging often enough which resulted in a slight inconvenience when it came to avoiding merge conflicts and updating versions of each other's codes. It therefore became a larger focus during this release, especially when it came to merging more regularly into the master branch.

## Persistence

Our main concerns during developing the PlantTracker app arose in the implementation of the persistence module. The persistence module, designed to store and manage user profiles, operates by loading all profiles from a JSON file into a list, iterating through this list to locate the appropriate profile, modifying it, and then saving the entire list back to the JSON file. This design choice, though functional for small-scale use, becomes unsustainable at scale. As the number of profiles grows, this process will require significant time and resources due to the need to repeatedly load, modify, and rewrite all profiles for any update.

JSON, as a data structure, is not optimized for high-frequency access and update operations on large datasets, primarily because it lacks the key-value access offered by databases. Using a database would be a more sustainable solution, as it would allow more efficient lookups and modifications without reading and writing the entire data set. However, due to time constraints and JSON being required by the course, we concluded that this is the best way. This allowed us to meet the project requirements and deadlines, but it presents potential long-term inefficiencies in data handling.

## Restapi
Our main challenges in developing the PlantTracker REST API involved designing the API structure and managing data storage. Initially, we took inspiration from the todolist example, but we quickly realized it did not align with our project’s structure as well as anticipated. Instead, we kept the `PlantTrackerPersistence.java` class as it was in release 2, renaming it to `JsonPlantTrackerPersistence.java` and converting its void methods to booleans to support HTTP responses. We also created a `PlantTrackerPersistence.java` interface, which both `JsonPlantTrackerPersistence.java` and a new `RemotePlantTrackerPersistence.java` class implement.

`RemotePlantTrackerPersistence.java` sends HTTP requests to `RestApiController.java`, which then calls the corresponding method in `JsonPlantTrackerPersistence.java` to access the JSON file and return the data or a boolean. The `RestApiController.java` constructs an HTTP status and response, returning it to `RemotePlantTrackerPersistence.java`. The REST API supports profile and plant creation, retrieval, and updates, with each profile using a unique authentication token.

## Testing

In this release we have tested the majority of the code. In each module, we have reached between 90-99% coverage, except the restapi module, where we cover 85%. The code that is not covered are a few IO-exceptions in the restapi-controller. The reason we skipped testing those exceptions is that we focused on implementing a larger scale of functionality, and since the application is working without throwing any IO-exceptions, we decided to aim for coverage below 100%.

### Test coverage for core module

### Test coverage for persistence module

### Test coverage for ui module

### Test coverage for restapi module

## Functionality / User Interface

### Logging in and Registering

![Register and login page](./screenshots/loginandreg.png)
![Register and login page](./screenshots/register1.png)
![Register and login page](./screenshots/register2.png)

The register page manages user registration and login. It guides new users through profile creation by asking for their full name, birthday, username, and password, and also facilitates the login process for returning user through the use of their username and password. Upon successfully logging in, the user is taken to the home page.

### Homepage

![Homepage](./screenshots/homepage1.png)
![Homepage](./screenshots/homepage2.png)

#### Home page functionality

The Homepage is where users can see their daily tasks related to plant care. It displays a personalized greeting with the user’s first name and  a list of plants that need watering each day. Each task can be checked off, marking the plant as "watered" or resetting the task if unchecked. From here the user can navigate to the plant page or profile page.

### Plantpage

![Plantpage](./screenshots/plantpage1.png)
![Plantpage](./screenshots/plantpage2.png)
![Plantpage](./screenshots/plantpage3.png)
![Plantpage](./screenshots/plantpage4.png)

#### Plant page functionality

The PlantPage is where users can manage individual plant details and track their growth and watering days. It displays a list of plants added by the user, each with information like name, species, and watering schedule. Each plant has an option to see more details, where users can view or edit specific attributes such as the plant's age, name, and watering days. Users can also add new plants or delete plants they no longer wish to track. From the PlantPage, users can navigate to the home page or profile page.

### Profilepage

#### Profile page functionality
