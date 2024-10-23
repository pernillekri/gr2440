package restapi;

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

import java.util.Optional;

/**
 * REST controller.
 * 
 * <p>This controller provides endpoints for profile and plant operations.
 */
@RestController
@RequestMapping("/planttracker/api")
public class RestApiController {

    @Autowired
    private JsonPlantTrackerPersistence plantTrackerPersistence;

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
    public ResponseEntity<String> createProfile(@RequestBody Profile profile) {
        try {
            boolean success = plantTrackerPersistence.saveProfile(profile);
            if (success) {
                return new ResponseEntity<>(profile.getToken(), HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>("Username already exists", HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error saving profile", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/profile/loadAll")
    public ResponseEntity<ArrayList<Profile>> getAllProfiles() {
      try {
            List<Profile> profiles = plantTrackerPersistence.loadAllProfiles();
            if (profiles.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            } else {
                return new ResponseEntity<>(profiles, HttpStatus.OK);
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
    public ResponseEntity<String> login(@RequestParam String username, @RequestParam String password) {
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
    public ResponseEntity<Profile> getProfileByToken(@PathVariable String token) {
        Optional<Profile> profile = plantTrackerPersistence.loadProfile(token);
        return profile.map(p -> new ResponseEntity<>(p, HttpStatus.OK))
                      .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/profile/change/name")
    public ResponseEntity<Profile> changeProfileName(Profile profile, String newName) {
      try {
            boolean success = plantTrackerPersistence.changeProfile(profile, newName);
            if (success) {
                return new ResponseEntity<>(profile.getToken(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Could not change profile name", HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error changing profile name", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/profile/change/age")
    public ResponseEntity<Profile> changeProfileAge(Profile profile, String newAge) {
      try {
            boolean success = plantTrackerPersistence.changeProfile(profile, newAge);
            if (success) {
                return new ResponseEntity<>(profile.getToken(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Could not change profile age", HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error changing profile age", HttpStatus.INTERNAL_SERVER_ERROR);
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
    public ResponseEntity<String> addPlant(@RequestBody Plant plant, @RequestParam String token) {
      boolean success = plantTrackerPersistence.savePlantToProfile(plant, plantTrackerPersistence.loadProfile(token));

      if (success) {
        return new ResponseEntity<>("Plant added successfully", HttpStatus.OK); //add plant ID
      } else {
        return new ResponseEntity<>("Unable to add plant", HttpStatus.INTERNAL_SERVER_ERROR);
      }
    }

    @PostMapping("/plant/change/name")
    public ResponseEntity<Plant> changePlantName(Profile profile, Plant plant, String newName) {
      try {
            boolean success = plantTrackerPersistence.changePlantName(profile ,plant, newName);
            if (success) {
                return new ResponseEntity<>(profile.getToken(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Could not change plant name", HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error changing plant name", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PostMapping("/plant/change/age")
    public ResponseEntity<Plant> changePlantAge(Profile profile, Plant plant, int newAge) {
      try {
            boolean success = plantTrackerPersistence.changePlantAge(profile, plant, newAge);
            if (success) {
                return new ResponseEntity<>(profile.getToken(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Could not change plant age", HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error changing plant age", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PostMapping("/plant/delete")
    public ResponseEntity<Plant> deletePlantFromProfile(Profile profile, Plant plant) {
      try {
            boolean success = plantTrackerPersistence.deletePlantFromProfile(profile, plant);
            if (success) {
                return new ResponseEntity<>(profile.getToken(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Could not delete plant from profile", HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error" + HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/plant/remove/day")
    public ResponseEntity<Plant> removeDayFromPlant(Profile profile, Plant plant, String day) {
      try {
            boolean success = plantTrackerPersistence.removeDayFromPlant(profile, plant, day);
            if (success) {
                return new ResponseEntity<>(profile.getToken(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Could not remove day from plant", HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error removing day from plant", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PostMapping("/plant/add/day")
    public ResponseEntity<Plant> addDayToPlant(Profile profile, Plant plant, String day) {
      try {
            boolean success = plantTrackerPersistence.addDayToPlant(profile, plant, day);
            if (success) {
                return new ResponseEntity<>(profile.getToken(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Could not add day to plant", HttpStatus.CONFLICT);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error adding day to plant", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



}
