package controller;

import core.Profile;
import core.Plant;
import json.JsonPlantTrackerPersistence;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.io.IOException;
import java.util.ArrayList;


/**
 * REST controller.
 * 
 * <p>This controller provides endpoints for profile and plant operations.
 */
@RestController
@RequestMapping("/api")
public class RestApiController {

    private JsonPlantTrackerPersistence plantTrackerPersistence;
    
    public RestApiController() {
        this.plantTrackerPersistence = new JsonPlantTrackerPersistence();
    }

    // @GetMapping("/test") 
    @RequestMapping("/test") 
    public ResponseEntity<String> testResponse() {
        return new ResponseEntity<>("OK from Siri", HttpStatus.OK);
    }

    /**
     * Endpoint to create a new user profile.
     * 
     * <p>This method accepts a profile in the request body, adds it to the system,
     * generates a token for the profile, and returns the token to the client.
     * 
     * @param profile The profile object containing user data.
     * @return A ResponseEntity containing the user's token if the profile is created successfully,
     *         or a conflict status if the username already exists.
     */
    @PostMapping("/profile/create")
    public ResponseEntity<String> createProfile(@RequestParam("name") String name, @RequestParam("age") Integer age, @RequestParam("username") String username, @RequestParam("password") String password) {
        try {
            Profile newProfile = new Profile(name, 0, username, password);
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
     * <p>This method fetches all user profiles from the JSON file.
     * If no profiles are found, it returns a 404 (Not Found) response.
     * 
     * @return A ResponseEntity containing the list of profiles or an appropriate HTTP status.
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
     * <p>This method accepts a username and password, verifies the credentials,
     * and returns the user's token if the login is successful.
     * 
     * @param username The username of the user trying to log in.
     * @param password The password of the user trying to log in.
     * @return A ResponseEntity containing the user's token if the login is successful,
     *         or an unauthorized status if the credentials are invalid.
     */
    @PostMapping("/profile/login")
    public ResponseEntity<String> login(@RequestParam("username") String username, @RequestParam("password") String password) {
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
     * Endpoint to retrieve a profile by its token.
     * 
     * <p>This method accepts a token in the URL path, retrieves the associated profile,
     * and returns the profile data if the token is valid.
     * 
     * @param token The token associated with the user profile.
     * @return A ResponseEntity containing the profile if found, or a not found status if the token is invalid.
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
     * <p>This method allows the client to update the name of a profile.
     * 
     * @param profile The profile to update.
     * @param newName The new name for the profile.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/name")
    public ResponseEntity<Profile> changeProfileName(@RequestParam("username") String username, @RequestParam("password") String password, String newName) {
        try {
            Profile profile = plantTrackerPersistence.loadProfile(username, password);
            boolean success = plantTrackerPersistence.changeProfile(profile, newName);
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
     * <p>This method allows the client to update the age of a profile.
     * 
     * @param profile The profile to update.
     * @param newAge The new age for the profile.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/profile/change/age")
    public ResponseEntity<Profile> changeProfileAge(@RequestParam("username") String username, @RequestParam("password") String password, String newAge) {
      try {
        Profile profile = plantTrackerPersistence.loadProfile(username, password);
        boolean success = plantTrackerPersistence.changeProfile(profile, newAge);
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
     * <p>This method accepts a plant object in the request body and a user token as a request parameter.
     * If the token is valid and the plant is added successfully to the user's profile, it returns an OK status.
     * Otherwise, it returns a BAD REQUEST status.
     * 
     * @param plant The plant object to be added to the profile.
     * @param token The token that identifies the user profile.
     * @return A ResponseEntity with a success message and status code, or an error message if the plant could not be added.
     */
    @PostMapping("/plant/add")
    public ResponseEntity<String> addPlant(@RequestBody String plantToken, @RequestParam String profileToken) {
        try {
            Profile p = plantTrackerPersistence.loadProfile(profileToken)
            boolean success = plantTrackerPersistence.savePlantToProfile(plantTrackerPersistence.loadPlant(p, plantToken), p);
    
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
     * <p>This method allows the client to update the name of a plant associated with a user's profile.
     * 
     * @param profile The profile containing the plant.
     * @param plant The plant to update.
     * @param newName The new name for the plant.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/plant/change/name")
    public ResponseEntity<Plant> changePlantName(Profile profile, Plant plant, String newName) {
      try {
            boolean success = plantTrackerPersistence.changePlantName(profile ,plant, newName);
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
     * <p>This method allows the client to update the age of a plant associated with a user's profile.
     * 
     * @param profile The profile containing the plant.
     * @param plant The plant to update.
     * @param newAge The new age for the plant.
     * @return A ResponseEntity indicating the result of the update operation.
     */
    @PostMapping("/plant/change/age")
    public ResponseEntity<Plant> changePlantAge(Profile profile, Plant plant, int newAge) {
      try {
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
     * <p>This method allows the client to remove a plant from the user's profile.
     * 
     * @param profile The profile containing the plant.
     * @param plant The plant to be deleted.
     * @return A ResponseEntity indicating the result of the delete operation.
     */
    @PostMapping("/plant/delete")
    public ResponseEntity<Plant> deletePlantFromProfile(Profile profile, Plant plant) {
      try {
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
     * <p>This method allows the client to remove a specific watering day from a plant associated with a user's profile.
     * 
     * @param profile The profile containing the plant.
     * @param plant The plant to update.
     * @param day The day to remove.
     * @return A ResponseEntity indicating the result of the operation.
     */
    @PostMapping("/plant/remove/day")
    public ResponseEntity<Plant> removeDayFromPlant(Profile profile, Plant plant, String day) {
      try {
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
     * <p>This method allows the client to add a specific watering day to a plant associated with a user's profile.
     * 
     * @param profile The profile containing the plant.
     * @param plant The plant to update.
     * @param day The day to add.
     * @return A ResponseEntity indicating the result of the operation.
     */
    @PostMapping("/plant/add/day")
    public ResponseEntity<Plant> addDayToPlant(Profile profile, Plant plant, String day) {
      try {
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

    //TODO:
    @GetMapping("/plant/load/{token}")
    public ResponseEntity<Plant> getPlant(){
        return null;
    
}
