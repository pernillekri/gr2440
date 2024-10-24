package json.internal;

import com.fasterxml.jackson.databind.module.SimpleModule;
import core.Plant;
import core.PlantTracker;
import core.Profile;

/**
 * A custom Jackson module for serializing and deserializing {@see core.PlantTracker}, 
 * {@see core.Profile}, and {@see core.Plant} objects to and from JSON format.
 */
public class PlantTrackerModule extends SimpleModule {

    /**
     * Registers serializers and deserializers for {@link PlantTracker},
     * {@link Profile}, and {@link Plant}.
     */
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
