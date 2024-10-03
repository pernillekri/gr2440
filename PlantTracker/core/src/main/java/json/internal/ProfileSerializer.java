package json.internal;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import core.Plant;
import core.Profile;

class ProfileSerializer extends JsonSerializer<Profile> {

  @Override
  public void serialize(Profile profile, JsonGenerator gen, SerializerProvider serializerProvider) throws IOException {
    gen.writeStartObject();

    gen.writeStringField("first_name", profile.getFirstName());
    gen.writeStringField("last_name", profile.getLastName());
    gen.writeNumberField("age", profile.getAge());

    gen.writeFieldName("plants");
    gen.writeStartArray();
    
    if(profile.getNumberOfPlants() > 0){
      for(Plant plant : profile.getPlants()){
        gen.writeObject(plant); // Dette betyr at vi også trenger en serializer til Plant
      }
    }
    gen.writeEndArray();
    gen.writeEndObject();
  }
}
