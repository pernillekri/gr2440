package controller;

import core.Profile;
import core.Plant;
import core.PlantTracker;
import json.JsonPlantTrackerPersistence;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.io.IOException;
import java.util.ArrayList;

/**
 * REST controller.
 *
 * <p>
 * This controller provides endpoints for profile and plant operations.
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

     /**
     * Initializes a new instance of the RestApiController class.
     * This constructor creates a new instance of {@link JsonPlantTrackerPersistence}
     * for managing profile data.
     */
    public RestApiController() {
        this.plantTrackerPersistence = new JsonPlantTrackerPersistence();
    }

    // @GetMapping("/test")
    // @RequestMapping("/test")
    // public ResponseEntity<String> testResponse() {
    //     return new ResponseEntity<>("OK from Siri", HttpStatus.OK);
    // }
    // @GetMapping("/test")
    // @RequestMapping("/test")
    // public ResponseEntity<String> testResponse() {
    //     return new ResponseEntity<>("OK from Siri", HttpStatus.OK);
    // }

    /**
     * Endpoint to create a new user profile.
     *
     * <p>
     * This method accepts a profile in the request body, adds it to the system,
     *
     * <p>
     * This method accepts a profile in the request body, adds it to the system,
     * generates a token for the profile, and returns the token to the client.
     *
     * @param name     The name of the user.
     * @param age      The age of the user.
     * @param username The username of the user.
     * @param password The password of the user.
     * @return A ResponseEntity containing the user's token if the profile is
     *         created successfully,
     *
     * @param name     The name of the user.
     * @param age      The age of the user.
     * @param username The username of the user.
     * @param password The password of the user.
     * @return A ResponseEntity containing the user's token if the profile is
     *         created successfully,
     *         or a conflict status if the username already exists.
     */
    @PostMapping("/profile/create")
    public ResponseEntity<String> createProfile(@RequestParam("name") String name, @RequestParam("age") Integer age,
            @RequestParam("username") String username,
            @RequestParam("password") String password) {
    public ResponseEntity<String> createProfile(@RequestParam("name") String name, @RequestParam("age") Integer age,
            @RequestParam("username") String username,
            @RequestParam("password") String password) {
        try {
            Profile newProfile = new Profile(name, age, username, password);
            Profile newProfile = new Profile(name, age, username, password);
            boolean success = plantTrackerPersistence.saveProfile(newProfile);
            if (success) {
                return new ResponseEntity<>(newProfile.getToken(), HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>("Username already exists", HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error saving profile", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to retrieve all profiles.
     *
     * <p>
     * This method fetches all user profiles from the JSON file.
     *
     * <p>
     * This method fetches all user profiles from the JSON file.
     * If no profiles are found, it returns a 404 (Not Found) response.
     *
     * @return A ResponseEntity containing the list of profiles or an appropriate
     *         HTTP status.
     *
     * @return A ResponseEntity containing the list of profiles or an appropriate
     *         HTTP status.
     */
    @GetMapping("/profile/loadAll")
    public ResponseEntity<ArrayList<Profile>> getAllProfiles() {
        try {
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
     *
     * <p>
     * This method accepts a username and password, verifies the credentials,
     * and returns the user's token if the login is successful.
     *
     *
     * @param username The username of the user trying to log in.
     * @param password The password of the user trying to log in.
     * @return A ResponseEntity containing the user's token if the login is
     *         successful,
     * @return A ResponseEntity containing the user's token if the login is
     *         successful,
     *         or an unauthorized status if the credentials are invalid.
     */
    @PostMapping("/profile/login")
    public ResponseEntity<String> login(@RequestParam("username") String username,
            @RequestParam("password") String password) {
    public ResponseEntity<String> login(@RequestParam("username") String username,
            @RequestParam("password") String password) {
        try {
            String token = plantTrackerPersistence.loadProfile(username, password).getToken();
            if (token == null) {
                return new ResponseEntity<>("Invalid username or password", HttpStatus.UNAUTHORIZED);
            } else {
                return new ResponseEntity<>(token, HttpStatus.OK);
            }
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
     * @return ResponseEntity containing the Plant (HTTP 200), a not found message
     *         (HTTP 404),
     *         or an internal server error (HTTP 500) if an exception occurs.
     */
    @GetMapping("/plant/load/{plantToken}/{profileToken}")
    public ResponseEntity<Plant> getPlant(@PathVariable("plantToken") String plantToken, @PathVariable("profileToken") String profileToken) {
        try {
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            if (plant == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            } else {
                return new ResponseEntity<>(plant, HttpStatus.OK);
            }
        } catch (IOException ioe) {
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
     * @return ResponseEntity containing the Plant (HTTP 200), a not found message
     *         (HTTP 404),
     *         or an internal server error (HTTP 500) if an exception occurs.
     */
    @GetMapping("/plant/load/{plantToken}/{profileToken}")
    public ResponseEntity<Plant> getPlant(@PathVariable("plantToken") String plantToken, @PathVariable("profileToken") String profileToken) {
        try {
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            if (plant == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            } else {
                return new ResponseEntity<>(plant, HttpStatus.OK);
            }
        } catch (IOException ioe) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to retrieve a profile by its token.
     *
     * <p>
     * This method accepts a token in the URL path, retrieves the associated
     * profile,
     *
     * <p>
     * This method accepts a token in the URL path, retrieves the associated
     * profile,
     * and returns the profile data if the token is valid.
     *
     *
     * @param token The token associated with the user profile.
     * @return A ResponseEntity containing the profile if found, or a not found
     *         status if the token is invalid.
     * @return A ResponseEntity containing the profile if found, or a not found
     *         status if the token is invalid.
     */
    @GetMapping("/profile/{token}")
    public ResponseEntity<Profile> getProfileByToken(@PathVariable("token") String token) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(token);
            if (profile != null) {
                return new ResponseEntity<>(profile, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to change the name of an existing user profile.
     *
     * <p>
     * This method allows the client to update the name of a profile.
     *
     * @param profileToken The token of profile {@see core.Profile} to update.
     * @param newName      The new name for the profile.
     *
     * <p>
     * This method allows the client to update the name of a profile.
     *
     * @param profileToken The token of profile {@see core.Profile} to update.
     * @param newName      The new name for the profile.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/name")
    public ResponseEntity<Profile> changeProfileName(@RequestParam String profileToken, String newName) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            boolean success = plantTrackerPersistence.changeProfileName(profile, newName);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to change the age of an existing user profile.
     *
     * <p>
     * This method allows the client to update the age of a profile.
     *
     * @param profileToken The token of the profile to change
     * @param newAge       The new age for the profile.
     *
     * <p>
     * This method allows the client to update the age of a profile.
     *
     * @param profileToken The token of the profile to change
     * @param newAge       The new age for the profile.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/age")
    public ResponseEntity<Profile> changeProfileAge(@RequestParam String profileToken, int newAge) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            boolean success = plantTrackerPersistence.changeProfileAge(profile, newAge);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to change the username of an existing user profile.
     *
     * <p>
     * This method allows the client to update the username of a profile.
     *
     * @param profileToken The token of the profile to change
     * @param newUsername  The new username for the profile.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/username")
    public ResponseEntity<Profile> changeProfileUsername(@RequestParam String profileToken, String newUsername) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            boolean success = plantTrackerPersistence.changeProfileUsername(profile, newUsername);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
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
     * @param profileToken The token of the profile to change
     * @param newPassword  The new password for the profile.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/password")
    public ResponseEntity<Profile> changeProfilePassword(@RequestParam String profileToken, String newPassword) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            boolean success = plantTrackerPersistence.changeProfilePassword(profile, newPassword);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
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
     *
     * <p>
     * This method accepts a plant object in the request body and a user token as a
     * request parameter.
     * If the token is valid and the plant is added successfully to the user's
     * profile, it returns an OK status.
     * Otherwise, it returns a BAD REQUEST status.
     *
     * @param plantToken   The token of the plant {@see core.Plant} object to be
     *                     added to the profile.
     * @param profileToken The token that identifies the user profile
     *                     {@see core.Profile}.
     * @return A ResponseEntity with a success message and status code, or an error
     *         message if the plant could not be added.
     *
     * @param plantToken   The token of the plant {@see core.Plant} object to be
     *                     added to the profile.
     * @param profileToken The token that identifies the user profile
     *                     {@see core.Profile}.
     * @return A ResponseEntity with a success message and status code, or an error
     *         message if the plant could not be added.
     */
    @PostMapping("/plant/add")
    public ResponseEntity<String> addPlant(@RequestParam String plantToken, @RequestParam String profileToken) {
        try {
            boolean success = plantTrackerPersistence.savePlantToProfile(plantTrackerPersistence.loadPlant(profileToken, plantToken),
                    profileToken);

            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to change the name of a plant in a user's profile.
     *
     * <p>
     * This method allows the client to update the name of a plant associated with a
     * user's profile.
     *
     * @param profileToken The token of the profile {@see Profile} containing the
     *                     plant.
     * @param plantToken   The token of the plant {@see Plant} to update.
     * @param newName      The new name for the plant.
     *
     * <p>
     * This method allows the client to update the name of a plant associated with a
     * user's profile.
     *
     * @param profileToken The token of the profile {@see Profile} containing the
     *                     plant.
     * @param plantToken   The token of the plant {@see Plant} to update.
     * @param newName      The new name for the plant.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PutMapping("/plant/change/name")
    public ResponseEntity<Plant> changePlantName(String profileToken, String plantToken, String newName) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.changePlantName(profile, plant, newName);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    /**
     * Endpoint to change the age of a plant in a user's profile.
     *
     * <p>
     * This method allows the client to update the age of a plant associated with a
     * user's profile.
     *
     * @param profileToken The token of the profile {@see Profile} containing the
     *                     plant.
     * @param plantToken   The token of the plant {@see Plant} to update.
     * @param newAge       The new age for the plant.
     *
     * <p>
     * This method allows the client to update the age of a plant associated with a
     * user's profile.
     *
     * @param profileToken The token of the profile {@see Profile} containing the
     *                     plant.
     * @param plantToken   The token of the plant {@see Plant} to update.
     * @param newAge       The new age for the plant.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PutMapping("/plant/change/age")
    public ResponseEntity<Plant> changePlantAge(String profileToken, String plantToken, int newAge) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.changePlantAge(profile, plant, newAge);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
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
     * @param profileToken The token of the profile {@see Profile} containing the
     *                     plant.
     * @param plantToken   The token of the plant {@see Plant} to be deleted.
     *
     * <p>
     * This method allows the client to remove a plant from the user's profile.
     *
     * @param profileToken The token of the profile {@see Profile} containing the
     *                     plant.
     * @param plantToken   The token of the plant {@see Plant} to be deleted.
     * @return A ResponseEntity indicating the result of the delete operation.
     */
    @DeleteMapping("/plant/delete")
    public ResponseEntity<Plant> deletePlantFromProfile(String profileToken, String plantToken) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.deletePlantFromProfile(profile, plant);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Endpoint to remove a watering day from a plant in a user's profile.
     *
     * <p>
     * This method allows the client to remove a specific watering day from a plant
     * associated with a user's profile.
     *
     * @param profileToken The token of the profile {@see Profile} containing the
     *                     plant.
     * @param plantToken   The token of the plant {@see Plant} to update.
     * @param day          The day to remove.
     *
     * <p>
     * This method allows the client to remove a specific watering day from a plant
     * associated with a user's profile.
     *
     * @param profileToken The token of the profile {@see Profile} containing the
     *                     plant.
     * @param plantToken   The token of the plant {@see Plant} to update.
     * @param day          The day to remove.
     * @return A ResponseEntity indicating the result of the operation.
     */
    @DeleteMapping("/plant/remove/day")
    public ResponseEntity<Plant> removeDayFromPlant(String profileToken, String plantToken, String day) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.removeDayFromPlant(profile, plant, day);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    /**
     * Endpoint to add a watering day to a plant in a user's profile.
     *
     * <p>
     * This method allows the client to add a specific watering day to a plant
     * associated with a user's profile.
     *
     * @param profileToken The token of the profile {@see Profile} containing the
     *                     plant.
     * @param plantToken   The token of the plant {@see Plant} to update.
     * @param day          The day to add.
     * @return A ResponseEntity indicating the result of the operation.
     */
    @PutMapping("/plant/add/day")
    public ResponseEntity<Plant> addDayToPlant(String profileToken, String plantToken, String day) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(profileToken);
            Plant plant = plantTrackerPersistence.loadPlant(profileToken, plantToken);
            boolean success = plantTrackerPersistence.addDayToPlant(profile, plant, day);
            if (success) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/loadTracker")
    public ResponseEntity<PlantTracker> getTracker() {

        try {
            return new ResponseEntity<>(plantTrackerPersistence.loadTracker(), HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }
}