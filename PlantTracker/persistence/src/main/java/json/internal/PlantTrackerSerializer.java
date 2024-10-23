package json.internal;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import core.PlantTracker;
import core.Profile;
import java.io.IOException;

/**
 * Custom serializer for the {@link PlantTracker} class.
 * Converts a PlantTracker object into its JSON representation.
 */
public class PlantTrackerSerializer extends JsonSerializer<PlantTracker> {

    /**
     * Serializes a {@link PlantTracker} object into JSON format.
     * The {@link PlantTracker} contains a list of {@link Profile} objects,
     * which are also serialized as part of the process.
     *
     * @param tracker     the {@link PlantTracker} object to serialize
     * @param gen         the JSON generator used to write the JSON
     * @param serializers the serializer provider
     * @throws IOException if an I/O error occurs during serialization
     */
    @Override
    public void serialize(PlantTracker tracker, JsonGenerator gen, SerializerProvider serializers) 
                        throws IOException {
        gen.writeStartObject();
        gen.writeObjectFieldStart("profiles");
        for (Profile p : tracker.getProfiles()) {
            gen.writeObjectField(p.getToken(),p);
        }
        gen.writeEndObject();
        gen.writeEndObject();
    }
}
