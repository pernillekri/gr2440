package core;

import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import core.PlantTrackerStorage.CSVPlantTrackerStorage;

public class PlantTrackerTest {

    private PlantTracker tracker;
    private CSVPlantTrackerStorage storageWorker;


    @BeforeEach
    public void setUp() {
    tracker = new PlantTracker();
    // storageWorker = tracker.getStorageWorker();
    // try {
    //     storageWorker.clearFile();
    //     }
    //     catch (Exception e) {
    //         e.printStackTrace();
    //         System.out.println("Error");
    //     }
  }

    @Test
    public void testSaveProfile() {
        int numberOfSavedProfiles = tracker.getProfiles().size();
        tracker.saveProfile("John Doe", 25);
        Assertions.assertEquals(numberOfSavedProfiles+1,tracker.getProfiles().size());
    }

    @Test
    public void testHandleRegister() {
        int numberOfSavedProfiles = tracker.getProfiles().size();
        
        // Assertions.assertDoesNotThrow(() -> {tracker.handleRegister("John Dee", 25);});

        IllegalArgumentException e = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            tracker.handleRegister("John Doe", 25);
        });

        assertEquals("name already exists", e.getLocalizedMessage());
    }




  

}
