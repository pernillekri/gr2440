package restapi;

import core.Profile;
import restapi.services.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * REST controller for handling user profile-related operations.
 * 
 * <p>This controller provides endpoints for creating new profiles,
 * logging in users, and fetching profiles based on their unique token.
 */
@RestController
@RequestMapping("/planttracker/api/profile")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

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
    @PostMapping("/create")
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
    @PostMapping("/login")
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
    @GetMapping("/{token}")
    public ResponseEntity<Profile> getProfileByToken(@PathVariable String token) {
        Optional<Profile> profile = profileService.getProfileByToken(token);
        return profile.map(p -> new ResponseEntity<>(p, HttpStatus.OK))
                      .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

}
