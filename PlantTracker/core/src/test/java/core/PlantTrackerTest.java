package core;

import java.time.LocalDate;

import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    testP1 = new Profile("John Doe", 25,"JD","jj");
    testP2 =  new Profile("Brittany Burner", 26,"BB","bb");
    }

    public void localAddTestProfiles(){
        tracker.localSaveProfile(testP1);
    }


    // @Test
    // public void testSaveProfile() {
    //     int numberOfSavedProfiles = tracker.getProfiles().size();
    //     tracker.saveProfile("John Doe", 25);
    //     Assertions.assertEquals(numberOfSavedProfiles+1,tracker.getProfiles().size());
    // }

    @Test
    public void testLocalSaveProfile() {
        int numberOfSavedProfiles = tracker.getProfiles().size();
        Profile testP = new Profile("John Doe", 25);
        tracker.localSaveProfile(testP);
        Assertions.assertEquals(numberOfSavedProfiles+1,tracker.getProfiles().size());
    }

    @Test
    public void testHandleLogin() {
        Profile profileA = tracker.getProfiles().get(0);
        tracker.handleLogin(profileA.getFirstName() + " " + profileA.getLastName());
        System.out.println("profileA: " + profileA.getFirstName() + " " + profileA.getLastName());
        System.out.println("currentProfile: " + tracker.getCurrentProfile().getFirstName() + " " + tracker.getCurrentProfile().getLastName());
        assertEquals(profileA, tracker.getCurrentProfile());
    }


    @Test
    public void testCalculateAge(){
        assertEquals(21, tracker.calculateAge(LocalDate.of(2003, 8, 6)));
        assertEquals(16, tracker.calculateAge(LocalDate.of(2008, 9, 29)));
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            tracker.calculateAge(null);
        });
        assertEquals("please choose a date", e.getLocalizedMessage());
    }

    @Test
    public void changeProfileAge(){
        tracker.changeProfileAge(30);
        assertEquals(30, tracker.getCurrentProfile().getAge());

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            tracker.changeProfileAge(null);
        });
        assertEquals("Invalid age", e.getLocalizedMessage());
    }

}
