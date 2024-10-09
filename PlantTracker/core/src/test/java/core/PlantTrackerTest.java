package core;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlantTrackerTest {

    private PlantTracker tracker;
    private Profile testP1;
    private Profile testP2;
   
    @BeforeEach
    public void setUp() {
        tracker = new PlantTracker();
        tracker.clearAllProfiles();

        testP1 = new Profile("John Doe", 25, "JD", "jj");
        testP2 =  new Profile("Brittany Burner", 26, "BB", "bb");
    }

    @Test
    public void localAddTestProfiles() {
        tracker.localSaveProfile(testP1);
    }

    @Test
    public void testLocalSaveProfile() {
        localAddTestProfiles();
        Assertions.assertEquals(1, tracker.getProfiles().size());

        tracker.localSaveProfile(testP2);
        Assertions.assertEquals(2, tracker.getProfiles().size());
        assertEquals(true, testP2.equals(tracker.getProfiles().get(1)));
    }

    @Test
    public void testProfileExists() {
        localAddTestProfiles();

        Assertions.assertTrue(tracker.profileExists(testP1));
        Assertions.assertFalse(tracker.profileExists(testP2));
        tracker.localSaveProfile(testP2);
        Assertions.assertTrue(tracker.profileExists(testP2));
    }

}



