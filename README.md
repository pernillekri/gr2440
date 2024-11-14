# PlantTracker

This project is an application that helps the user keep track of plants and watering times, developed in Java 17, using JavaFX for the user interface.

## Build System

The project uses Maven 3.9.9 as the build system, with a "pom.xml" file that defines dependencies and build steps.

## Testing

The project also includes tests for the different classes in all modules to ensure that the app is working as it is supposed to work.
Testing has been conducted using JUnit for unit testing, and JaCoCo for code coverage analysis, which verifies the extent of code executed during testing.

## Codequality

Codequality is ensured by using tools that checks for inconsistent language and violations of coding conventions in java. We have installed checkstyle and imported the Google's Java Style Checkstyle Coverage. Possible violations will be reported in the terminal, as we have not been able to generate a html report. We have also taken to use spotbugs, which reports possible neglect in our code in the terminal. Lastly we use the Jacoco-plugin to report the level of coverage that our jUnit tests reach and generate a html-page.

## Open in eclipse che

Follow this link to open the project in eclipse che: https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2440/gr2440/-/tree/master?ref_type=heads?new

## Run the project

All projects can be tried out by cd-ing into the PlantTracker folder and using `mvn`:

1. Find the file `PlantTracker.json` in gr2440\Docs\Release3\PlantTracker.json and move it to user.home (ThisPC -> OS -> users -> "your username")
2. Run the command `mvn clean install`

If you do not want to run the app remotely, skip part 3.

1. Navigate to the restapi folder: `cd restapi`, and run the command `mvn spring-boot:run`, and wait for the server to run. ACCEPTING TRAFFIC will appear. [Restapi](gr2440\Docs\Release3\restapi.md) for more information.

2. In another terminal, run the command `mvn javafx:run`
   Note: if you chose to run the server, klick on the check to `enable remote mode` button on the opening page.
        Note that this button will not work if the server is not running.

### Testing the code

To test the code, run the command `mvn clean verify`. In the target/site/jacoco folder in each module, and open the index.html.

## Create a shippable product

To create the configuration for a shippable product, do the following steps. [Release3.md](Docs\Release3\Release3.md)

1. Navigate to the plantTracker folder: `cd PlantTracker`
2. Run the command mvn clean package
3. Navigate to the ui folder: `cd ui`
4. Run the command: `jpackage --input target --name PlantTracker --main-jar ui-0.0.1-SNAPSHOT.jar --main-class ui.App --type exe`
5. Now, there is a .exe file called `PlantTracker-1.0.exe` in the ui-folder
