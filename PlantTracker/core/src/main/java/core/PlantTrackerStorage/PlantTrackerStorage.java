package core.PlantTrackerStorage;
import java.io.IOException;

public interface PlantTrackerStorage {
  
   /**
     * Saves the current profile of the user
     * @param profile
     * @throws IOException;
     */
    void saveProfile(Profile profile) throws IOException;

    


}
