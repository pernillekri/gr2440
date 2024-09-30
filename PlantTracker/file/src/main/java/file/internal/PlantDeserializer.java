package file.internal;

import java.io.IOException;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import core.Plant;

public class PlantDeserializer extends JsonDeserializer<Plant>{

  @Override
  public Plant deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
    JsonNode node = parser.getCodec().readTree(parser);

    String name = node.get("name").asText();
    String type = node.get("type").asText();
    int age = node.get("age").asInt();

    Plant plant = new Plant(name, type, age);

    if(node.has("watering_days")){
      for (JsonNode day : node.get("watering_days")) {
        String wateringDay = day.asText();
        plant.setWateringDay(wateringDay);
      }

    }
    return plant;
  }
  

}
