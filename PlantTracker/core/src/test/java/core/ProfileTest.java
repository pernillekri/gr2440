// package core;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertFalse;
// import static org.junit.jupiter.api.Assertions.assertNotEquals;
// import static org.junit.jupiter.api.Assertions.assertThrows;
// import static org.junit.jupiter.api.Assertions.assertTrue;

// import java.time.LocalDate;
// import java.util.List;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;

// /**
//  * Test class for the {@see core.Profile} class.
//  * This class has junit tests for methods in the Profile class.
//  * Its purpose is to verify their correct functionality.
//  * {@see core.Profile}
//  */
// public class ProfileTest {

//   private Profile testP1;
//   private Profile testP2;
//   private Profile testP3;
//   private Profile testP4;

//   private String token1;
//   private String token2;
//   private String token3;
//   private String token4;

//   private Plant p1;
//   private Plant p2;
//   private Plant p3;

//   /**
//    * Initializes test profiles and plants before each test.
//    *
//    */
//   @BeforeEach
//   public void setUp() {
//     this.testP1 = new Profile("Pernille Kristensen", 20, "per", "p");
//     this.testP2 = new Profile("Emma Ruhcheva", 21, "emm", "e");
//     this.testP3 = new Profile("Siri Skjørestad", 21, "sir", "s");
//     this.testP4 = new Profile("Bob Dylan", 24, "bobbyD", "b");

//     // Tokens for each profile:
//     this.token1 = testP1.getToken();
//     this.token2 = testP2.getToken();
//     this.token3 = testP3.getToken();
//     this.token4 = testP4.getToken();

//     this.p1 = new Plant("Sussy", "orkide", 1);
//     this.p2 = new Plant("Ingebord", "kantarell", 2);
//     this.p3 = new Plant("Askeladden", "kantarell", 3);
//   }

//   /**
//    * Tests the {@link Profile#setNewToken()} method to ensure it generates a new
//    * token.
//    * It verifies that the new token is different from the old token after the
//    * method is called.
//    */
//   @Test
//   void testSetNewToken() {
//     String oldToken = testP1.getToken();
//     testP1.setNewToken();
//     assertNotEquals(oldToken, testP1.getToken());
//   }

//   /**
//    * Tests the {@link Profile#setToken(String)} method for setting a new token.
//    * It verifies that the token is updated correctly when a new valid token is
//    * set.
//    */
//   @Test
//   void testSetToken() {
//     String oldToken = token1;
//     testP1.setToken(token2);
//     assertNotEquals(oldToken, testP1.getToken());

//     Exception e = assertThrows(IllegalArgumentException.class, () -> {
//       testP1.setToken(null);
//     });
//     assertEquals("token can not be null", e.getMessage());
//   }

//   /**
//    * Tests the {@link Profile#getToken()} method to ensure it retrieves the
//    * correct token.
//    * It verifies that the token returned matches the expected token assigned to
//    * the profile.
//    */
//   @Test
//   void testGetToken() {
//     assertEquals(token1, testP1.getToken());
//   }

//   /**
//    * Tests the {@link core.Profile#validateName()} method for the
//    * {@link core.Profile}
//    * class.
//    *
//    * {@link core.Profile}
//    */
//   @Test
//   public void testValidateName() {
//     assertTrue(testP1.validateName("Emma Stone"));
//     assertTrue(testP1.validateName("Bella Pearl"));

//     assertFalse(testP1.validateName("E123 White"));
//     assertFalse(testP1.validateName("Baker"));
//     assertFalse(testP1.validateName("Bella Baker Olsen"));
//   }

//   /**
//    * Tests the {@link core.Profile#setFirstName()} method for the
//    * {@see core.Profile}
//    * class.
//    *
//    * {@see core.Profile}
//    */
//   @Test
//   public void testSetFirstName() {
//     testP1.setFirstName("Per Kristensen");
//     assertEquals("Per", testP1.getFirstName());

//     testP1.setFirstName("Pernille Kristensen");
//     assertEquals("Pernille", testP1.getFirstName());

//     // Edge cases:
//     // Test firstName contains number:
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       testP1.setFirstName("Per123 Kristensen");
//     });

//     // Name contains more than two words:
//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       testP1.setFirstName("Pernille Kristensen Kris");
//     });

//     assertEquals("Invalid name", e1.getMessage());
//     assertEquals("Invalid name", e2.getMessage());

//     testP2.setFirstName("Janette Johnson");
//     assertEquals("Janette", testP2.getFirstName());
//   }

//   /**
//    * Tests the {@link core.Profile#setLastName()} method for the
//    * {@see core.Profile}
//    * class.
//    *
//    * {@see core.Profile}
//    */
//   @Test
//   public void testSetLastName() {
//     testP1.setLastName("Jhonny Jhonson");
//     assertEquals("Jhonson", testP1.getLastName());

//     // Test Edge cases:
//     // Test name contains a number
//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       testP1.setLastName("Pernille Krist123");
//     });

//     // Test name contains more than two words
//     IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, () -> {
//       testP1.setLastName("Pernille Kristensen Pernillesen");
//     });

//     // Test name with only one word;
//     IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, () -> {
//       testP1.setLastName("Olsen");
//     });

//     assertEquals("Invalid name", e1.getMessage());
//     assertEquals("Invalid name", e2.getMessage());
//     assertEquals("Invalid name", e3.getMessage());

//     // Test valid name with two parts
//     testP2.setLastName("Jessica Olsen");
//     assertEquals("Olsen", testP2.getLastName());
//   }

//   /**
//    * Tests the {@link core.Profile#setFullName()} method for the
//    * {@see core.Profile}
//    * class.
//    *
//    * {@see core.Profile}
//    */
//   @Test
//   public void testSetFullName() {
//     String validfullName = "Veronica Stone";
//     testP3.setFullName(validfullName);
//     assertEquals("Veronica", testP3.getFirstName());
//     assertEquals("Stone", testP3.getLastName());

//     String s1 = "Veronica";
//     String s2 = "Veronica 123";
//     String s3 = "Veronica Olsen White";

//     assertThrows(IllegalArgumentException.class, () -> testP3.setFullName(s1));
//     assertThrows(IllegalArgumentException.class, () -> testP3.setFullName(s2));
//     assertThrows(IllegalArgumentException.class, () -> testP3.setFullName(s3));

//     String s4 = "";
//     assertThrows(IllegalArgumentException.class, () -> testP2.setFullName(s4));
//   }

//   /**
//    * Tests the {@link core.Profile#setAge()} method for the {@see core.Profile}
//    * class.
//    *
//    * {@see core.Profile}
//    */
//   @Test
//   public void testSetAge() {
//     testP1.setAge(10);
//     assertEquals(10, testP1.getAge());
//     testP3.setAge(15);
//     assertEquals(15, testP3.getAge());

//     IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, () -> {
//       testP1.setAge(-1);
//       ;
//     });
//     assertEquals("The profile's age can not be below zero.", e1.getMessage());
//   }

//   /**
//   * Another test for the {@link core.Profile#setAge()} method for the
//   * {@see core.Profile} class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testSetAgeLocalDate() {
//   LocalDate bithDate = LocalDate.of(2003, 10, 3);
//   testP2.setAge(bithDate);
//   assertEquals(21, testP2.getAge());
//   assertThrows(IllegalArgumentException.class, () -> testP2.setAge(null));
//   }

//   /**
//   * Tests the {@link core.Profile#calculateAge()} method for the
//   * {@see core.Profile}
//   * class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testCalculateAge() {
//   Profile testPerson = testP4;

//   LocalDate testDate1 = LocalDate.of(2000, 6, 8);
//   LocalDate testDate2 = LocalDate.of(2000, 11, 2);

//   assertEquals(24, testPerson.calculateAge(testDate1));
//   assertEquals(23, testPerson.calculateAge(testDate2));
//   assertEquals(0, testPerson.calculateAge(LocalDate.now()));

//   // Edge cases:
//   // Birth in current year, before today:
//   assertEquals(0,
//   testPerson.calculateAge(LocalDate.of(LocalDate.now().getYear(), 1, 1)));

//   // Future bithdate:
//   IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testPerson.calculateAge(LocalDate.now().plusDays(1));
//   });

//   // Birth in the current year, after today
//   LocalDate birthDateAfterToday = LocalDate.of(LocalDate.now().getYear(), 12,
//   31);
//   IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testPerson.calculateAge(birthDateAfterToday);
//   });

//   //Birth date after today
//   LocalDate birthDateAfter = LocalDate.of(2100, 12,
//   31);
//   IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testPerson.calculateAge(birthDateAfter);
//   });

//   IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testPerson.calculateAge(null);
//   });

//   assertEquals("Invalid date", e1.getMessage());
//   assertEquals("Invalid date", e2.getMessage());
//   assertEquals("Invalid date", e4.getMessage());
//   assertEquals("The date of birth can not be null.", e3.getMessage());
//   }

//   /**
//   * Tests the {@link core.Profile#setUsername()} method for the
//   * {@see core.Profile}
//   * class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testSetUsername() {
//   testP4.setUsername("valid_username123");
//   assertEquals("valid_username123", testP4.getUsername());

//   testP4.setUsername("user-name");
//   assertEquals("user-name", testP4.getUsername());

//   testP4.setUsername("user123");
//   assertEquals("user123", testP4.getUsername());

//   testP4.setUsername("username_");
//   assertEquals("username_", testP4.getUsername());

//   // Edge cases:
//   IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testP4.setUsername("wrong username");
//   });
//   assertEquals("Username can only contain letters, numbers, '-' and '_'",
//   e1.getMessage());

//   IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testP4.setUsername("invalid#username");
//   });
//   assertEquals("Username can only contain letters, numbers, '-' and '_'",
//   e3.getMessage());

//   IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testP4.setUsername("invalid@username");
//   });
//   assertEquals("Username can only contain letters, numbers, '-' and '_'",
//   e2.getMessage());

//   IllegalArgumentException e4 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testP4.setUsername("");
//   });
//   assertEquals("Username can only contain letters, numbers, '-' and '_'",
//   e4.getMessage());

//   IllegalArgumentException e5 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testP4.setUsername(null);
//   });
//   assertEquals("Username can not be null.", e5.getMessage());
//   }

//   /**
//   * Tests the {@link core.Profile#setPassword()} method for the
//   * {@see core.Profile}
//   * class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testSetPassword() {
//   Profile testPerson = testP4;

//   testPerson.setPassword("valid123");
//   assertEquals("valid123", testPerson.getPassword());

//   IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testPerson.setPassword("");
//   ;
//   });
//   assertEquals("Please enter password", e1.getMessage());

//   IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testPerson.setPassword("unvalid password");
//   ;
//   });
//   assertEquals("Password cannot contain spaces", e2.getMessage());

//   IllegalArgumentException e3 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testPerson.setPassword(null);
//   });
//   assertEquals("Password can not be null.", e3.getMessage());

//   }

//   /**
//   * Tests the {@link core.Profile#getFullName()} method for the
//   * {@see core.Profile}
//   * class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testGetFullName() {
//   assertEquals("Pernille Kristensen", testP1.getFullName());
//   assertEquals("Emma Ruhcheva", testP2.getFullName());
//   }

//   /**
//   * Tests the {@link core.Profile#getFirstName()} method for the
//   * {@see core.Profile}
//   * class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testGetFirstName() {
//   assertEquals("Pernille", testP1.getFirstName());
//   assertEquals("Emma", testP2.getFirstName());
//   }

//   /**
//   * Tests the {@link core.Profile#getLastName()} method for the
//   * {@see core.Profile}
//   * class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testGetLastName() {
//   assertEquals("Kristensen", testP1.getLastName());
//   assertEquals("Ruhcheva", testP2.getLastName());
//   }

//   /**
//   * Tests the {@link core.Profile#getAge()} method for the {@see core.Profile}
//   * class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testGetAge() {
//   assertEquals(20, testP1.getAge());
//   assertEquals(21, testP2.getAge());
//   }

//   /**
//   * Tests the {@link core.Profile#addPlant(Plant plant)} method for the
//   * {@see core.Profile} class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testAddPlant() {
//   assertTrue(testP1.getPlants().isEmpty());
//   assertTrue(testP2.getPlants().isEmpty());

//   testP1.addPlant(p1);
//   testP2.addPlant(p2);

//   assertEquals(true, testP1.getPlants().contains(p1));
//   assertEquals(true, testP2.getPlants().contains(p2));
//   assertFalse(testP2.getPlants().contains(p3));

//   IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testP1.addPlant(null);
//   });
//   assertEquals("Plant can not be null.", e1.getMessage());
//   }

//   /**
//   * Tests the {@link core.Profile#getPlants()} method for the {@see
//   core.Profile}
//   * class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testGetPlants() {
//   testP2.addPlant(p1);
//   testP2.addPlant(p2);
//   testP2.addPlant(p3);

//   List<Plant> plants = testP2.getPlants();
//   assertTrue(plants.contains(p1));
//   assertTrue(plants.contains(p2));
//   assertTrue(plants.contains(p3));
//   }

//   /**
//   * Tests the {@link core.Profile#hasPlant()} method for the {@link
//   core.Profile}
//   * class.
//   * Tests the method using the object {@link core.Plant} as input parameter.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void hasPlantObject() {
//   assertFalse(testP4.hasPlant(p1));
//   testP4.addPlant(p1);
//   assertTrue(testP4.hasPlant(p1));
//   }

//   /**
//   * Tests the {@link core.Profile#hasPlant(String plantToken)} for the {@link core.Profile} class.
//   * Tests the method using a string "plantToken" as the input parameter.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void hasPlantString() {
//   assertFalse(testP4.hasPlant(p1.getToken()));
//   testP4.addPlant(p1);
//   assertTrue(testP4.hasPlant(p1.getToken()));
//   }

//   /**
//   * Tests the {@link core.Profile#removePlant()} for the {@link core.Profile}
//   * class.
//   *
//   * {@see core.Profile}
//   */
//   @Test
//   public void testRemovePlant() {
//   testP4.addPlant(p1);
//   assertTrue(testP4.hasPlant(p1));
//   testP4.removePlant(p1);
//   assertFalse(testP4.hasPlant(p1));

//   IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testP1.removePlant(p1);
//   });
//   assertEquals("The plant is not contained in this Profile.", e1.getMessage());

//   IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testP1.removePlant(null);
//   });
//   assertEquals("Plant can not be null.", e2.getMessage());
//   }

//   /**
//   * Tests the {@link core.Profile#nameIsEqual()} methods for the
//   * {@link core.Profile}
//   * class.
//   *
//   * {@link core.Profile}
//   */
//   @Test
//   public void testNameIsEqual() {
//   Profile pro1 = new Profile("Pernille Kristensen", 2, "pe", "gg");
//   Profile pro2 = new Profile("Emma Ruhcheva", 2, "em", "blabla");

//   assertTrue(testP1.nameIsEqual(pro1));
//   assertTrue(testP2.nameIsEqual("Emma Ruhcheva"));

//   assertFalse(testP1.nameIsEqual(pro2));
//   assertFalse(testP1.nameIsEqual("Bla Bla"));

//   IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class, ()
//   -> {
//   testP1.nameIsEqual("Bob");
//   });
//   assertEquals("Invalid input", e1.getMessage());
//   }

//   /**
//   * Tests the {@link core.Profile#getNumberOfPlants()} method for the
//   * {@link core.Profile}
//   * class.
//   *
//   * {@link core.Profile}
//   */
//   @Test
//   void testGetNumberofPlants() {
//     assertEquals(0, testP1.getNumberOfPlants());
//     testP1.addPlant(p1);
//     testP1.addPlant(p3);
//     assertEquals(2, testP1.getNumberOfPlants());
//   }

//     /**
//   * Tests the {@link core.Profile#equals()} method for the
//   * {@link core.Profile}
//   * class.
//   *
//   * {@link core.Profile}
//   */
//   @Test
//   void testEquals() {
//     assertFalse(testP1.equals(testP2));
//     assertTrue(testP1.equals(testP1));
//     assertFalse(testP1.equals(p1));

//     Profile test = new Profile(testP1.getFullName(), testP1.getAge(),
//                         testP1.getUsername(), testP1.getPassword());
//     test.setToken(token1);
//     assertEquals(true, testP1.equals(test));
//   }
// }
