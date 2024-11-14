package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import core.Plant;
import core.Profile;
import json.JsonPlantTrackerPersistence;

/**
 * REST controller.
 *
 * <p>
 * This controller provides endpoints for profile and plant operations.
 */
@RestController
@RequestMapping("/api")
public class RestApiController {

    private JsonPlantTrackerPersistence plantTrackerPersistence;

     /**
     * Initializes a new instance of the RestApiController class.
     * This constructor creates a new instance of {@link JsonPlantTrackerPersistence}
     * for managing profile data.
     */
    public RestApiController() {
        this.plantTrackerPersistence = new JsonPlantTrackerPersistence();
    }

    /**
     * Initializes a new instance of the RestApiController class used for testing.
     * This constructor creates a new instance of {@link JsonPlantTrackerPersistence}
     * for managing profile data.
     *
     * @param filename name of file used to store data.
     */
    public RestApiController(String filename) {
        this.plantTrackerPersistence = new JsonPlantTrackerPersistence(filename);
    }

    /**
     * Endpoint to create a new user profile.
     *
     * <p>
     * This method accepts a profile in the request body, adds it to the system,
     * generates a token for the profile, and returns the token to the client.
     *
     * @param profileData a map containing the profile information required to create a user,
 *                    with keys: name (String), age (Integer), username (String), password (String), token (String).
     * @return A ResponseEntity containing the user's token if the profile is
     *         created successfully,
     *         or a conflict status if the username already exists.
     */
    @PostMapping("/profile/create")
    public ResponseEntity<String> createProfile(@RequestBody Map<String, Object> profileData) {
        try {
            String name = (String) profileData.get("name");
            Integer age = (Integer) profileData.get("age");
            String username = (String) profileData.get("username");
            String password = (String) profileData.get("password");
            String token = (String) profileData.get("token");

            Profile newProfile = new Profile(name, age, username, password);
            newProfile.setToken(token);
            plantTrackerPersistence.saveProfile(newProfile);
            return new ResponseEntity<>(newProfile.getToken(), HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>("Error saving profile", HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Username already exists", HttpStatus.CONFLICT);
        }
    }

    /**
     * Endpoint to retrieve all profiles.
     *
     * <p>
     * This method fetches all user profiles from the JSON file.
     * If no profiles are found, it returns a 404 (Not Found) response.
     *
     * @return A ResponseEntity containing the list of profiles or an appropriate
     *         HTTP status.
     */
    @GetMapping("/profile/loadAll")
    public ResponseEntity<ArrayList<Profile>> getAllProfiles() {
        try {
            List<Profile> profiles = plantTrackerPersistence.loadAllProfiles();
            if (profiles.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            } else {
                return new ResponseEntity<>(new ArrayList<>(profiles), HttpStatus.OK);
            }
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint for logging in.
     *
     * <p>
     * This method accepts a username and password, verifies the credentials,
     * and returns the user's token if the login is successful.
     *
     * @param credentials a map with the username and password of the user that is to log in.
     * @return A ResponseEntity containing the user's token if the login is
     *         successful,
     *         or an unauthorized status if the credentials are invalid.
     */
    @PostMapping("/profile/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(username, password);
            return new ResponseEntity<>(profile.getToken(), HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Invalid username or password", HttpStatus.UNAUTHORIZED);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Retrieves a user profile based on the provided username and password.
     *
     * @param credentials a map with the username and password of the user that is to load profile.
     * @return a ResponseEntity containing the Profile if found, or an error status:
     *         - 200 OK if the profile is successfully retrieved
     *         - 404 NOT_FOUND if the profile does not exist or credentials are invalid
     *         - 500 INTERNAL_SERVER_ERROR if there is an I/O issue during retrieval
     */
    @PostMapping("/profile/loadProfile")
    public ResponseEntity<Profile> loadProfile(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(username, password);
            return new ResponseEntity<>(profile, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Checks if a profile exists based on the provided username.
     *
     * @param username the username to check for an existing profile
     * @return a ResponseEntity containing a Boolean indicating if the profile exists,
     *         or an error status:
     *         - 200 OK if the check is successful
     *         - 500 INTERNAL_SERVER_ERROR if there is an I/O issue during the check
     */
    @GetMapping("/profileExist/{username}")
    public final ResponseEntity<Boolean> profileExists(@PathVariable String username) {
        try {
            Boolean exists = plantTrackerPersistence.profileExists(username);
            return new ResponseEntity<>(exists, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint for retrieving a Plant object {@see Plant}.
     *
     * <p>
     * This method accepts a string of the token of the plant,
     * and returns the plant object if it is found.
     *
     * @param plantToken the unique token (a string) for the plant
     * @param profileToken the unique token (a string) for the profile
     * @return ResponseEntity containing the Plant (HTTP 200), a not found message
     *         (HTTP 404),
     *         or an internal server error (HTTP 500) if an exception occurs.
     */
    @GetMapping("/plant/load/{plantToken}/{profileToken}")
    public ResponseEntity<Plant> getPlant(@PathVariable("plantToken") String plantToken,
                                            @PathVariable("profileToken") String profileToken) {
        try {
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            return new ResponseEntity<>(plant, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to retrieve a profile by its token.
     *
     * <p>
     * This method accepts a token in the URL path, retrieves the associated
     * profile,
     * and returns the profile data if the token is valid.
     *
     * @param token The token associated with the user profile.
     * @return A ResponseEntity containing the profile if found, or a not found
     *         status if the token is invalid.
     */
    @GetMapping("/profile/{token}")
    public ResponseEntity<Profile> getProfileByToken(@PathVariable("token") String token) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(token);
            return new ResponseEntity<>(profile, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to change the name of an existing user profile.
     *
     * <p>
     * This method allows the client to update the name of a profile.
     *
     * @param data The Map containing the information needed to change the age of the plant:
     *              - profile token, new name.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/name")
    public ResponseEntity<Boolean> changeProfileName(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("profileToken");
        String newName = (String) data.get("newName");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            boolean success = plantTrackerPersistence.changeProfileName(profile, newName);
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    /**
     * Endpoint to change the age of an existing user profile.
     *
     * <p>
     * This method allows the client to update the age of a profile.
     *
     * @param data The Map containing the information needed to change the age of the plant:
     *              - profile token, new username.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/age")
    public ResponseEntity<Boolean> changeProfileAge(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("profileToken");
        Integer newAge = (Integer) data.get("newAge");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            boolean success = plantTrackerPersistence.changeProfileAge(profile, newAge);
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    /**
     * Endpoint to change the username of an existing user profile.
     *
     * <p>
     * This method allows the client to update the username of a profile.
     *
     * @param data The Map containing the information needed to change the age of the plant:
     *              - profile token, new username.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/username")
    public ResponseEntity<Boolean> changeProfileUsername(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("profileToken");
        String newUsername = (String) data.get("newUsername");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            boolean success = plantTrackerPersistence.changeProfileUsername(profile, newUsername);
            if (!success) {
                return new ResponseEntity<>(success, HttpStatus.CONFLICT);
            }
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    /**
     * Endpoint to change the password of an existing user profile.
     *
     * <p>
     * This method allows the client to update the password of a profile.
     *
     * @param data The Map containing the information needed to change the password of the profile:
     *              - profile token, new password.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/password")
    public ResponseEntity<Boolean> changeProfilePassword(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("profileToken");
        String newPassword = (String) data.get("newPassword");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            boolean success = plantTrackerPersistence.changeProfilePassword(profile, newPassword);
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    /**
     * Endpoint to add a plant to a user's profile.
     *
     * <p>
     * This method accepts a plant object in the request body and a user token as a
     * request parameter.
     * If the token is valid and the plant is added successfully to the user's
     * profile, it returns an OK status.
     * Otherwise, it returns a BAD REQUEST status.
     * @param data The Map containing the information needed to change the age of the plant:
     *              - plantToken, profile token, plant name, plant type, plant ageken, new age.
     *
     * @return A ResponseEntity with a success message and status code, or an error
     *         message if the plant could not be added.
     */
    @PostMapping("/plant/add")
    public ResponseEntity<Boolean> addPlant(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("userToken");
        String plantToken = (String) data.get("plantToken");
        String plantName = (String) data.get("plantName");
        String plantType = (String) data.get("plantType");
        List<String> plantWateringdays = (List<String>) data.get("plantWateringDays");
        int plantAge = (int) data.get("plantAge");

        Plant plant = new Plant(plantName, plantType, plantAge);
        plant.setToken(plantToken);
        for (String day : plantWateringdays) {
            plant.addWateringDay(day);
        }
        try {
            boolean success = plantTrackerPersistence.savePlantToProfile(plant, profileToken);
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalStateException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }


    /**
     * Endpoint to change the name of a plant in a user's profile.
     *
     * This method allows the client to update the name of a plant associated with a
     * user's profile: plantToken, profileToken, new name.
     *
     * @param data The Map containing the information needed to change the name of the plant.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PutMapping("/plant/change/name")
    public ResponseEntity<Boolean> changePlantName(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("profileToken");
        String plantToken = (String) data.get("plantToken");
        String newName = (String) data.get("newName");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.changePlantName(profile, plant, newName);
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    /**
     * Endpoint to change the age of a plant in a user's profile.
     *
     * <p>
     * This method allows the client to update the age of a plant associated with a
     * user's profile.
     *
     * @param data The Map containing the information needed to change the age of the plant:
     *              - plantToken, profileToken, new age.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PutMapping("/plant/change/age")
    public ResponseEntity<Boolean> changePlantAge(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("profileToken");
        String plantToken = (String) data.get("plantToken");
        Integer newAge = (Integer) data.get("newAge");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.changePlantAge(profile, plant, newAge);
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to delete a plant from a user's profile.
     *
     * <p>
     * This method allows the client to remove a plant from the user's profile.
     *
     * @param data a map containing the following keys:
     *            - "profileToken" (String): the identifier for the user's profile
     *            - "plantToken" (String): the identifier for the plant to be deleted
     * @return A ResponseEntity indicating the result of the delete operation.
     */
    @DeleteMapping("/plant/delete")
    public ResponseEntity<Boolean> deletePlantFromProfile(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("profileToken");
        String plantToken = (String) data.get("plantToken");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.deletePlantFromProfile(profile, plant);
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    /**
     * Endpoint to remove a watering day from a plant in a user's profile.
     *
     * <p>
     * This method allows the client to remove a specific watering day from a plant
     * associated with a user's profile.
     *
     * @param data a map containing the following keys:
 *             - "profileToken" (String): identifier for the user's profile
 *             - "plantToken" (String): identifier for the plant within the profile
 *             - "day" (String): the day to remove from the plant's watering schedule
     * @return A ResponseEntity indicating the result of the operation.
     */
    @DeleteMapping("/plant/remove/day")
    public ResponseEntity<Boolean> removeDayFromPlant(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("profileToken");
        String plantToken = (String) data.get("plantToken");
        String day = (String) data.get("day");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.removeDayFromPlant(profile, plant, day);
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    /**
     * Endpoint to add a watering day to a plant in a user's profile.
     *
     * <p>
     * This method allows the client to add a specific watering day to a plant
     * associated with a user's profile.
     *
     * @param data a map containing the following keys:
 *             - "profileToken" (String): identifier for the user's profile
 *             - "plantToken" (String): identifier for the plant within the profile
 *             - "day" (String): the day to add to the plant's watering list
     * @return A ResponseEntity indicating the result of the operation.
     */
    @PostMapping("/plant/add/day")
    public ResponseEntity<Boolean> addDayToPlant(@RequestBody Map<String, Object> data) {
        String profileToken = (String) data.get("profileToken");
        String plantToken = (String) data.get("plantToken");
        String day = (String) data.get("day");

        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.addDayToPlant(profile, plant, day);
            return new ResponseEntity<>(success, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }
}
