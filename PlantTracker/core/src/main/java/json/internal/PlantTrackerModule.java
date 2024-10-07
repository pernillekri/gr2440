package json.internal;

import com.fasterxml.jackson.databind.module.SimpleModule;

import core.Plant;
import core.PlantTracker;
import core.Profile;

public class PlantTrackerModule extends SimpleModule {

  public PlantTrackerModule() {
    super("PlantTrackerModule");

    this.addSerializer(PlantTracker.class, new PlantTrackerSerializer());
    this.addSerializer(Profile.class, new ProfileSerializer());
    this.addSerializer(Plant.class, new PlantSerializer());

    this.addDeserializer(PlantTracker.class, new PlantTrackerDeserializer());
    this.addDeserializer(Profile.class, new ProfileDeserializer());
    this.addDeserializer(Plant.class, new PlantDeserializer());
  }   
}
