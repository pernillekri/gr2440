# Description of the App

**PlantTracker** is a user-friendly app designed to make plant care simple and organized. The app allows users to keep track of all their plants and their individual watering needs, ensuring that plants receive the right care at the right time.

## Functionality

PlantTracker offers registration and login for multiple users. Upon logging in, each user can create their own plant collection and set watering days for each plant. The login process is straightforward, requiring only the user's name and age for registration.

On the app's homepage, the user receives a daily overview of which plants need watering, day by day. The week is clearly labeled with a week number, and the overview updates automatically when a new week begins. Users also have the option to add new plants to their collection by clicking a "+" icon in the navigation bar on the page.

The app also includes a dedicated page for managing the logged-in user's plants. Here, a complete list of all registered plants is displayed. Users can click on each plant to modify information, including watering days, age, name, or to add notes about the plant.

## UI: how the app looks like

### Log in/register

![alt text](\ui\src\main\resources\image.png)
Figure 1: When an user opens the app, they are met with the screen above. The user can choose wither they want to register into the app, or log into an existing profile.

\ui\src\main\resources\images\Skjermbilde 2024-10-09 144628.png
Figure 2: If the user chooses to register for the first time, they are met with the screen above. Here, the user must fill out their name and age.

\ui\src\main\resources\images\Skjermbilde 2024-10-09 144545.png
Figure 3: After choosing their name and age, they will enter the page above after clicking next. Here they will have to choose a username and a password.

\ui\src\main\resources\images\Skjermbilde 2024-10-09 144728.png
Figure 3: If the uses chooses to log in instead of registering, they only need to fill out their username and password to enter the app.

### Home screen

![alt text](\ui\src\main\resources\HomeScreen.png)
Figure 4: The current appearance of the home screen is shown here. Each day, the user sees the tasks for that day, including which plants need watering.

### Profile

![alt text](\ui\src\main\resources\image-3.png)
Figure 5: by opening your own profile, the user is able to change their name and/or their age. The log out function is alo located here.

## User Stories

**User Story 1:**
As a user, I want to be able to log onto the app and view my homescreen. When I register a profile, my information (name and age) should be saved. This is because i want to be able to log into the plantTracker at later times, and not have to register every time i enter the app.

**User Story 2:**
As a user, I want to add plants to my plant inventory, including details such as their name, age, and watering schedule. This is because i want to have an overview over all my plants, which will make it easier to take care of the plants. I also want to be able to change my user information in the app, in case i want to make a change to my personal information.

**User Story 3:**
As a user, I want to have an overview of all my plants and see the specific days they need to be watered. This will make it easier for me to manage the care of my plants and be reminded when i need to water them in case i forget.

**User Story 4:**
As a user, I want to be able to change my profile's details, such as the profile name and my age.

**User Story 5:**
As a user, I want to be able to modify a plant's attributes, such as its watering days, name, age, and type. I also want the option to delete a plant from my inventory.

**Class Diagrams**
# Class Diagram

```plantuml
@startuml
class CurrentProfileInfo {
  +Profile profile
  +setProfile(Profile profile)
  +getProfile(): Profile
}

class Plant {
  -List<String> wateringDays
  -String name
  -String type
  -Integer age
  +Plant(String name, String type, int age)
  +validWateringDay(String day): boolean
  +addWateringDay(String day)
  +removeWateringDay(String day)
  +hasWateringDays(): boolean
  +setName(String name)
  +setType(String type)
  +setAge(int age)
  +getWateringDays(): List<String>
  +getName(): String
  +getType(): String
  +getAge(): Integer
  +compareTo(Plant otherPlant): int
  +toString(): String
  +static nameIsValid(String name): boolean
}

class PlantTracker {
  -List<Profile> profiles
  -Profile currentProfile
  +PlantTracker()
  +clearAllProfiles()
  +localSaveProfile(Profile profile)
  +changeUsername(String username)
  +profileExists(Profile profile): boolean
  +setCurrentProfile(Profile profile)
  +getCurrentProfile(): Profile
  +getProfiles(): ArrayList<Profile>
  +toString(): String
}

class Profile {
  -String username
  -String password
  -String firstName
  -String lastName
  -int age
  -List<Plant> plants
  +Profile(String name, int age, String username, String password)
  +Profile(String name, LocalDate dateOfBirth)
  +setFirstName(String fullName)
  +setLastName(String fullName)
  +setFullName(String fullName)
  +validateName(String name): boolean
  +setAge(int age)
  +setAge(LocalDate dateOfBirth)
  +calculateAge(LocalDate dateOfBirth): int
  +setUsername(String username)
  +setPassword(String password)
  +getUsername(): String
  +getPassword(): String
  +getFirstName(): String
  +getLastName(): String
  +getFullName(): String
  +getAge(): int
  +addPlant(Plant plant)
  +getPlants(): List<Plant>
  +getNumberOfPlants(): int
  +hasPlant(Plant plant): boolean
  +hasPlant(String plantName): boolean
  +removePlant(Plant plant)
  +nameIsEqual(String name): boolean
  +nameIsEqual(Profile p): boolean
  +equalsProfile(Profile otherProfile): boolean
  +compareTo(Profile otherProfile): int
  +toString(): String
}

CurrentProfileInfo --> Profile
PlantTracker --> Profile
Profile --> Plant
@enduml


**Notes:**
*Link to Eclipse Che, Java version and build: Maven version is referred in the outermost READ.ME file*

*Additional user stories or pages (such as an overview of all owned plants) will be added as the app's development progresses*

*The "+" icon to add more plants to the users inventory is not yet implemented, hence no picture is attached*
