# PlantTracker

This project is an application that helps the user keep track of plants and watering times, developed in Java 17, using JavaFX for the user interface.

### Build System 
The project uses Maven 3.9.9 as the build system, with a "pom.xml" file that defines dependencies and build steps.

## Testing 
The project also includes tests for the different classes to ensure that the app is working as it is supposed to work.
Testing has been conducted using JUnit for unit testing, and JaCoCo for code coverage analysis, which verifies the extent of code executed during testing.

## Codequality
Codequality is ensured by using tools that checks for inconsistent language and violations of coding conventions in java. We have installed checkstyle and imported the Google's Java Style Checkstyle Coverage. Possible violations will be reported in the terminal, as we have not been able to generate a html report. We have also taken to use spotbugs, which reports possible neglect in our code in the terminal. Lastly we use the Jacoco-plugin to report the level of coverage that our jUnit tests reach and generate a html-page.

## Open in eclipse che

Follow this link to open the project in eclipse che: https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2440/gr2440/-/tree/31-impement-shippable-product?ref_type=heads?new

## Run the project

All projects can be tried out by cd-ing into the corresponding folder and using `mvn`:

- compile with `mvn compile` (after `cd javafx-template` of course)
- test with `mvn test` (it should fail until you complete the RPN calculator)
- run with `mvn javafx:run` (it should open, but not work properly)

//TODO: how to use example files etc.
//TODO: ENDRE NAVM PÅ example.json FILA TIL PlantTracker.json i RELEASE 3 MAPPA.
//TODO: Skriv oppskrift for å starte app, inkludert at PlantTracker.jason MÅ flyttes fra release3-mappa til user.home før de bruker appen