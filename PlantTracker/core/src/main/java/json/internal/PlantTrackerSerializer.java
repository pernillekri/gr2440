package json.internal;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import core.PlantTracker;
import core.Profile;

public class PlantTrackerSerializer extends JsonSerializer<PlantTracker>{

  @Override
  public void serialize(PlantTracker tracker, JsonGenerator gen, SerializerProvider serializers) throws IOException {
      gen.writeStartObject();

      gen.writeArrayFieldStart("profiles");
      for (Profile p : tracker.getProfiles()) {
        gen.writeObject(p);
      }
      gen.writeEndArray();

      gen.writeEndObject();
  }
  
}
