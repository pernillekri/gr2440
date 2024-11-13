package core;

import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The {@see PlantTrackerTest} class contains unit tests for the {@see core.PlantTracker} class.
 * It tests methods for adding, retrieving, and managing {@see core.Profile} instances within the
 * {@see core.PlantTracker}.
 */
public class PlantTrackerTest {

    private PlantTracker tracker;
    private Profile testP1;
    private Profile testP2;

    /**
     * Initializes the test environment by creating a new {@see core.PlantTracker} instance and
     * setting up two test profiles {@see core.Profile}: testP1 and testP2. It also clears any existing
     * profiles in the tracker before each test.
     */
    @BeforeEach
    public void setUp() {
        tracker = new PlantTracker();
        tracker.clearAllProfiles();

        testP1 = new Profile("John Doe", 25, "JD", "jj");
        testP2 = new Profile("Brittany Burner", 26, "BB", "bb");
    }

    /**
     * Adds the testP1 {@see core.Profile} profile to the {@see core.PlantTracker}.
     * This method is used within the tests to simplify setup.
     */
    public void localAddTestProfiles() {
        tracker.localSaveProfile(testP1);
    }

    /**
     * Tests saving profiles {@see core.Profile} and checks for duplicate and null profile handling.
     * Tests the method {@link core.PlantTracker#localSaveProfile(Profile)}
     */
    @Test
    public void testLocalSaveProfile() {
        localAddTestProfiles();
        Assertions.assertEquals(1, tracker.getProfiles().size());

        assertTrue(tracker.profileExists(testP1));

        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
            tracker.localSaveProfile(testP1);
        });
        assertEquals("Username not available", e1.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
            tracker.localSaveProfile(null);
        });
        assertEquals("Profile can not be null.", e2.getMessage());

        tracker.localSaveProfile(testP2);
        Assertions.assertEquals(2, tracker.getProfiles().size());
        assertEquals(testP2, tracker.getProfiles().get(1));
    }

    /**
     * Tests profile {@see core.Profile} existence in the tracker {@see core.PlantTracker}.
     * Tests the method {@link core.PlantTracker#profileExists(Profile)}
     */
    @Test
    public void testProfileExists() {
        localAddTestProfiles();

        Assertions.assertTrue(tracker.profileExists(testP1));
        Assertions.assertFalse(tracker.profileExists(testP2));
        tracker.localSaveProfile(testP2);
        Assertions.assertTrue(tracker.profileExists(testP2));

        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
            tracker.profileExists((Profile) null);
        });
        assertEquals("Profile can not be null.", e1.getMessage());
    }

    // /**
    //  * Tests setting the current profile {@see core.Profile} in the tracker {@see core.PlantTracker}.
    //  * Tests the method {@link core.PlantTracker#setCurrentProfile(Profile)}
    //  */
    // @Test
    // public void testSetCurrentProfile() {
    //     tracker.clearAllProfiles();
    //     localAddTestProfiles();
    //     tracker.setCurrentProfile(testP1);
    //     assertEquals(testP1, tracker.getCurrentProfile());

    //     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
    //         tracker.setCurrentProfile(testP2);
    //     });
    //     assertEquals("failed to set current profile.", e1.getMessage());
    // }

    // /**
    //  * Tests setting the current profile using a token in the tracker {@see core.PlantTracker}.
    //  * Tests the method {@link core.PlantTracker#setCurrentProfile(String)}
    //  */
    // @Test
    // public void testSetCurrentProfileByToken() {
    //     localAddTestProfiles();
    //     tracker.localSaveProfile(testP2);

    //     tracker.setCurrentProfile(testP1.getToken());
    //     assertEquals(testP1, tracker.getCurrentProfile());

    //     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
    //         tracker.setCurrentProfile("invalidToken");
    //     });
    //     assertEquals("failed to set current profile.", e1.getMessage());
    // }

    /**
     * Tests clearing all profiles in the tracker {@see core.PlantTracker}.
     * Tests the method {@link core.PlantTracker#clearAllProfiles()}
     */
    @Test
    public void testClearAllProfiles() {
        localAddTestProfiles();
        tracker.localSaveProfile(testP2);
        assertEquals(2, tracker.getProfiles().size());

        tracker.clearAllProfiles();
        assertEquals(0, tracker.getProfiles().size());
    }

    /**
     * Tests getting all profiles from the tracker {@see core.PlantTracker}.
     * Tests the method {@link core.PlantTracker#getProfiles()}
     */
    @Test
    public void testGetProfiles() {
        localAddTestProfiles();
        tracker.localSaveProfile(testP2);

        assertEquals(2, tracker.getProfiles().size());
        assertTrue(tracker.getProfiles().contains(testP1));
        assertTrue(tracker.getProfiles().contains(testP2));
    }
}