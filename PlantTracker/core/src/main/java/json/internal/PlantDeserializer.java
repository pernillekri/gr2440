package json.internal;

import java.io.IOException;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import core.Plant;
import core.Profile;

public class PlantDeserializer extends JsonDeserializer<Plant> {

  @Override
  public Plant deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
    TreeNode treeNode = parser.getCodec().readTree(parser);
    return deserialize((JsonNode) treeNode);

    // String name = node.get("name").asText();
    // String type = node.get("type").asText();
    // int age = node.get("age").asInt();

    // Plant plant = new Plant(name, type, age);

    // if(node.has("watering_days")){
    // for (JsonNode day : node.get("watering_days")) {
    // String wateringDay = day.asText();
    // plant.addWateringDay(wateringDay);
    // }

    // }
    // return plant;
  }

  Plant deserialize(JsonNode treeNode) {
    if (treeNode instanceof ObjectNode objectNode) {

      String name = treeNode.get("name").asText();
      String type = treeNode.get("type").asText();
      int age = treeNode.get("age").asInt();

      Plant plant = new Plant(name, type, age);

      JsonNode daysNode = objectNode.get("watering_days");

      if (!daysNode.isEmpty()) {
        for (JsonNode day : (ArrayNode) daysNode) {    
          if (day != null) {
            plant.addWateringDay(day.asText());
          }
        }
      }
      return plant;
    }
    return null;
  }
}
