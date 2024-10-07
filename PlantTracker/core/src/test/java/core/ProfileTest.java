package core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProfileTest {

    Profile profile;

    @BeforeEach
    public void setUp(){
        profile = new Profile("Johnny Johnson", 0, "jjohnsen", "123");
    }

    @Test
    void testName(){

    }

    // @Test
    // public void testProfileAge(){

    //     IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
    //         profile.setAge(-3);
    //     });
    //     assertEquals("Invalid age.", e.getLocalizedMessage());

    //     assertDoesNotThrow(()->
    //         {profile.setAge(-1);});
    // }


    @Test
    void testPlants(){
        assertTrue(profile.getPlants().isEmpty());

        Plant plant1 = new Plant("Billy", "Cactus", 0);
        profile.addPlant(plant1);
        assertEquals(1, profile.getNumberOfPlants());
        assertTrue(() -> profile.hasPlant(plant1));

        Plant plant2 = new Plant("Jane", "Orchid", 0);
        assertFalse(() -> profile.hasPlant(plant2));
    }


    @Test
    void testNameIsEqual(){
        Profile p1 = new Profile("Johnny Johnson", 0, "jjohnsen", "123");
        Profile p2 = new Profile("Johanna Johnson", 15, "jjohnsen", "123");

        assertTrue(profile.nameIsEqual(p1));
        assertTrue(profile.nameIsEqual("Johnny Johnson"));
        
        assertFalse(profile.nameIsEqual(p2));
        assertFalse(profile.nameIsEqual("Johanna Johnson"));
    }

}
