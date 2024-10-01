package json.internal;

import com.fasterxml.jackson.databind.module.SimpleModule;

import core.Plant;
import core.Profile;

public class PlantTrackerModule extends SimpleModule {

  public PlantTrackerModule() {
    super("PlantTrackerModule");

    this.addSerializer(Profile.class, new ProfileSerializer());
    this.addSerializer(Plant.class, new PlantSerializer());

    this.addDeserializer(Profile.class, new ProfileDeserializer());
    this.addDeserializer(Plant.class, new PlantDeserializer());
  }   
}
