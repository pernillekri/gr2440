package core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlantTest {
  
  private Plant plant;

  @BeforeEach
  public void setup() {
    plant = new Plant("Siri", "Monstera", 0);
  }

  @Test
  void testSetName() {
    plant.setName("Emma");
    Assertions.assertEquals("Emma", plant.getName());
  }

  @Test
  void testSetType() {
    plant.setType("Palme");
    Assertions.assertEquals("Palme", plant.getType());
  }

}
