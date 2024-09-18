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

    
    /**
     * Changes the current profile of the user with the new name provided
     * @param profile
     * @param newName
     * @throws IOException;
     */
    void changeProfile(Profile profile, String newName) throws IOException;


    /**
     * Changes the current profile of the user with the new age provided
     * @param profile
     * @param newAge
     * @throws IOException;
     */
    void changeProfile(Profile profile, int newAge) throws IOException;


}
