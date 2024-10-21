package restapi;

import core.Profile;
import restapi.services.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    private ProfileService profileService;
    @Autowired
    private PlantService plantService;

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
        boolean success = profileService.addProfile(profile);
        if (success) {
            return new ResponseEntity<>(profile.getToken(), HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Username already exists", HttpStatus.CONFLICT);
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
        Optional<String> token = profileService.login(username, password);
        return token.map(t -> new ResponseEntity<>(t, HttpStatus.OK))
                    .orElse(new ResponseEntity<>("Invalid username or password", HttpStatus.UNAUTHORIZED));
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
        Optional<Profile> profile = profileService.getProfileByToken(token);
        return profile.map(p -> new ResponseEntity<>(p, HttpStatus.OK))
                      .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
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
      boolean success = plantService.addPlantToProfile(plant, token);

      if (success) {
        return new ResponseEntity<>("Plant added successfully", HttpStatus.OK); //add plant ID
      } else {
        return new ResponseEntity<>("Unable to add plant", HttpStatus.INTERNAL_SERVER_ERROR);
      }
    }

    /**
     * Endpoint to retrieve plants associated with a user's profile based on their token.
     * 
     * <p>This method accepts a user token as a request parameter and returns a list of plants
     * associated with the profile identified by the token.
     * If no plants are found or the token is invalid, it returns a NOT FOUND status.
     * 
     * @param token The token that identifies the user profile.
     * @return A ResponseEntity containing a list of plants if successful, or a NOT FOUND status if no plants are found.
     */
    @GetMapping("/plant/get")
    public ResponseEntity<List<Plant>> getPlants(@RequestParam String token) {
      Optional<List<Plant>> plants = plantService.getPlantsByProfileToken(token);
      return plants.map(p -> new ResponseEntity<>(p, HttpStatus.OK))
                    .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


}
