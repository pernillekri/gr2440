package json.internal;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import core.Plant;
import core.Profile;
import java.io.IOException;

/**
  * Custom serializer for the {@link Profile} class.
  * Converts a Profile object into its JSON representation.
  */
class ProfileSerializer extends JsonSerializer<Profile> {

    /**
     * Serializes a {@link Profile} object into JSON format.
     *
     * @param profile     the Profile object to serialize
     * @param gen         the JSON generator used to write the JSON
     * @param serializerProvider the serializer provider
     * @throws IOException if an I/O error occurs during serialization
     */
    @Override
  public void serialize(Profile profile, JsonGenerator gen, SerializerProvider serializerProvider)
                        throws IOException {
        gen.writeStartObject();

        gen.writeStringField("first_name", profile.getFirstName());
        gen.writeStringField("last_name", profile.getLastName());
        gen.writeStringField("username", profile.getUsername());
        gen.writeStringField("password", profile.getPassword());
        gen.writeNumberField("age", profile.getAge());

        gen.writeFieldName("plants");
        gen.writeStartArray();

        if (profile.getNumberOfPlants() > 0) {
            for (Plant plant : profile.getPlants()) {
                gen.writeObject(plant);
            }
        }
        gen.writeEndArray();
        gen.writeEndObject();
    }
}
