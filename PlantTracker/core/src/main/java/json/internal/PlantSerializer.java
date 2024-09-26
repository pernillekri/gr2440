package json.internal;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import core.Plant;

public class PlantSerializer extends JsonSerializer<Plant> {

  @Override
  public void serialize(Plant plant, JsonGenerator gen, SerializerProvider serializers) throws IOException {
      gen.writeStartObject();

      gen.writeStringField("name", plant.getName());
      gen.writeStringField("type", plant.getType());
      gen.writeNumberField("age", plant.getAge());

      if(plant.hasWateringDays()){
        gen.writeFieldName("watering_days");
        gen.writeStartArray();
        for(String day : plant.getWateringDays()){
          gen.writeString(day);
       } 
        gen.writeEndArray();
      }
      
      gen.writeEndObject();
  }
  
}
