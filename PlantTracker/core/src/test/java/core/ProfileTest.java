package core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProfileTest {

    private Profile testP1;
    private Profile testP2;
    private Profile testP3;

    private Plant p1;
    private Plant p2;
    private Plant p3;

    @BeforeEach
    public void setUp() {
        this.testP1 = new Profile("Pernille Kristensen", 20, "per", "p");
        this.testP2 = new Profile("Emma Ruhcheva", 21, "emm", "e");
        this.testP3 = new Profile("Siri Skjørestad", 21, "sir", "s");

        this.p1 = new Plant("Sussy", "orkide", 1);
        this.p2 = new Plant("Ingebord", "kantarell", 2);
        this.p3 = new Plant("Askeladden", "kantarell", 3);
    }

    @Test
    public void testSetFirstName() {
        testP1.setFirstName("Per Kristensen");
        assertEquals("Per", testP1.getFirstName());

        testP1.setFirstName("Pernille Kristensen");
        assertEquals("Pernille", testP1.getFirstName());

        testP1.setFirstName("Per");
        assertEquals("Per", testP1.getFirstName());

        //Edge cases:
        //Test firstName contains number:
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
            testP1.setFirstName("Pernille123 Kristensen");
        });
        assertEquals("Invalid name", e1.getMessage());

        //Name contains more than two words:
        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
            testP1.setFirstName("Pernille Kristensen Andersen");
        });
        assertEquals("Invalid name", e2.getMessage());

        testP2.setFirstName("Janette Johnson");
        assertEquals("Janette", testP2.getFirstName());
    }

    @Test
    public void testSetLastName(){
        testP1.setLastName("Jhonny Jhonson");
        assertEquals("Jhonson", testP1.getLastName());

        testP1.setLastName("Kristensen");
        assertEquals("Kristensen", testP1.getLastName());

    //Test Edge cases:
    // Test name contains a number
    IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
        testP1.setLastName("Pernille Kristensen123");
    });
    assertEquals("Invalid name", e1.getMessage());

    // Test name contains more than two words
    IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
        testP1.setLastName("Pernille Kristensen Andersen");
    });
    assertEquals("Invalid name", e2.getMessage());

    // Test valid name with two parts
    testP2.setLastName("Emma Ruhcheva");
    assertEquals("Ruhcheva", testP2.getLastName());
    }

    @Test
    public void testSetFullName(){
        String validfullName = "Veronica Stone";
        testP3.setFullName(validfullName);
        assertEquals("Veronica", testP3.getFirstName());
        assertEquals("Stone", testP3.getLastName());

        String singlePartName = "Veronica";
        assertThrows(IllegalArgumentException.class, () -> testP3.setFullName(singlePartName));
        
        String nameWithNumbers = "Emma 123";
        assertThrows(IllegalArgumentException.class, () -> testP3.setFullName(nameWithNumbers));

        String tooManyPartsName = "Emma Jane Smith";
        assertThrows(IllegalArgumentException.class, () -> testP3.setFullName(tooManyPartsName));

        String emptyName = "";
        assertThrows(IllegalArgumentException.class, () -> testP2.setFullName(emptyName));
    }

    @Test
    public void testPlants() {
        assertTrue(testP1.getPlants().isEmpty());
        testP1.addPlant(p1);
        assertEquals(1, testP1.getNumberOfPlants());
        assertTrue(() -> testP1.hasPlant(p1));
        assertFalse(() -> testP1.hasPlant(p2));
    }

    @Test
    public void testNameIsEqual() {
        Profile pro1 = new Profile("Pernille Kristensen", 2, "pe", "gg");
        Profile pro2 = new Profile("Emma Ruhcheva", 2, "em", "blabla");

        assertTrue(testP1.nameIsEqual(pro1));
        assertTrue(testP2.nameIsEqual("Emma Ruhcheva"));

        assertFalse(testP1.nameIsEqual(pro2));
        assertFalse(testP1.nameIsEqual("Bla Bla"));
    }



}
