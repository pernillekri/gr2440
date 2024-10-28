package json.internal;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import core.Plant;

/**
  * Custom serializer for the {@link Plant} class.
  * Converts a Plant object into its JSON representation.
  */
public class PlantSerializer extends JsonSerializer<Plant> {

    /**
   * Serializes a {@link Plant} object into JSON format.
   *
   * @param plant       the Plant object to serialize
   * @param gen         the JSON generator used to write the JSON
   * @param serializers the serializer provider
   * @throws IOException if an I/O error occurs during serialization
   */
    @Override
    public void serialize(Plant plant, JsonGenerator gen, SerializerProvider serializers) 
                    throws IOException {
        gen.writeStartObject();

        gen.writeStringField("name", plant.getName());
        gen.writeStringField("token", plant.getToken());
        gen.writeStringField("type", plant.getType());
        gen.writeNumberField("age", plant.getAge());

        gen.writeFieldName("watering_days");
        gen.writeStartArray();

        if (plant.hasWateringDays()) {
            for (String day : plant.getWateringDays()) {
                gen.writeString(day);
            } 
        }  
        gen.writeEndArray();
        gen.writeEndObject();
    }
}
