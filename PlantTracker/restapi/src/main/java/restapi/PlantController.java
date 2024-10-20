package restapi;

import core.Profile;
import restapi.services.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * REST controller for managing plant-related operations.
 * 
 * <p>This controller provides endpoints for adding plants to a user's profile
 * and retrieving plants associated with a specific user token.
 */
@RestController
@RequestMapping("/planttracker/api/plant")
public class PlantController {

    @Autowired
    private PlantService plantService;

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
    @PostMapping("/add")
    public ResponseEntity<String> addPlant(@RequestBody Plant plant, @RequestParam String token) {
      boolean success = plantService.addPlantToProfile(plant, token);

      if (success) {
        return new ResponseEntity<>("Plant added successfully", HttpStatus.OK);
      } else {
        return new ResponseEntity<>("Unable to add plant", HttpStatus.BAD_REQUEST);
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
    @GetMapping("/get")
    public ResponseEntity<List<Plant>> getPlants(@RequestParam String token) {
      Optional<List<Plant>> plants = plantService.getPlantsByProfileToken(token);
      return plants.map(p -> new ResponseEntity<>(p, HttpStatus.OK))
                    .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


}
