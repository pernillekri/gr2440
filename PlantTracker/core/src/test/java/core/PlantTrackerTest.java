// package core;


// import java.time.LocalDate;

// import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertThrows;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;


// public class PlantTrackerTest {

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


//     @Test
//     public void testLocalSaveProfile() {
//         // localAddTestProfiles();
//         // Assertions.assertEquals(1, tracker.getProfiles().size());

//         // Profile testP = new Profile("Brittany Burner", 26);
//         // tracker.localSaveProfile(testP);
//         // Assertions.assertEquals(2, tracker.getProfiles().size());

//         // assertEquals(true, testP.equals(tracker.getProfiles().get(1)));
//     }


//     @Test
//     public void testCalculateAge(){
//         assertEquals(21, tracker.calculateAge(LocalDate.of(2003, 8, 6)));
//         assertEquals(16, tracker.calculateAge(LocalDate.of(2008, 9, 29)));
//         IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
//             tracker.calculateAge(null);
//         });
//         assertEquals("please choose a date", e.getLocalizedMessage());
//     }


//     @Test
//     public void testCurrentProfile(){
//         assertEquals(null, tracker.getCurrentProfile());

//         localAddTestProfiles();

//         Profile testP1 = new Profile("Brittany Burner", 26);

//         tracker.localSaveProfile(testP1);
//         tracker.setCurrentProfile(testP1);

//         assertEquals(testP1, tracker.getCurrentProfile());
//     }


//     @Test
//     public void testProfileAge(){
//         localAddTestProfiles();

//         Profile profile = tracker.getProfiles().get(0);
//         this.tracker.setCurrentProfile(profile);

//         IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
//             tracker.changeProfileAge(null);
//         });
//         assertEquals("Invalid age.", e.getLocalizedMessage());

//         assertDoesNotThrow(()->
//             {tracker.changeProfileAge(30);});
        
//     }

//     @Test
//     public void testProfileName(){
//         localAddTestProfiles();

//         Profile profile = tracker.getProfiles().get(0);
//         this.tracker.setCurrentProfile(profile);

//         IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
//             tracker.changeProfileName(null);
//         });
//         assertEquals("Invalid name.", e.getLocalizedMessage());

//         assertDoesNotThrow(()->
//             {tracker.changeProfileName("Hanna Banjo");});
        
//     }

//     public void testProfileExists(){

//     }




// }



