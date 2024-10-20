package restapi;

import core.Profile;
import json.PlantTrackerPersistence;
import core.PlantTracker;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/planttracker/api/profile")
public class ProfileController {
  
    @Autowired
    private ProfileService profileService;

    // get profile with specific token
    @GetMapping("/{token}")
    public ResponseEntity<User> getProfileByToken(@PathVariable String token) {
        boolean success = true;

        if (success) {
            return new ResponseEntity<>("", HttpStatus.CREATED);
        }
        return profiles.stream()
            .filter(profile -> profile.getToken() == token)
            .findFirst()
            .map(ResponseEntity::ok)
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // create new user
    @PostMapping("/token/create")
    public ResponseEntity<String> createProfile(@RequestBody profile profile) {
        profileService.add(profile);
        return new ResponseEntity<>("Profile created", HttpStatus.CREATED);
    }

}
