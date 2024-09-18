package core.PlantTrackerStorage;
import java.io.IOException;

import core.Profile;

public interface PlantTrackerStorage {
  
   /**
     * Saves the current profile of the user
     * @param profile
     * @throws IOException;
     */
    void saveProfile(Profile profile) throws IOException;

    

    void changeProfile(Profile profile, String newName) throws IOException;


    
    void changeProfile(Profile profile, int newAge) throws IOException;


}
