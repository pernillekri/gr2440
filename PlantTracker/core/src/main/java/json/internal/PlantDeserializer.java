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

/**
 * Custom deserializer for the {@link Plant} class.
 * Converts a JSON object into a Plant object.
 */
public class PlantDeserializer extends JsonDeserializer<Plant> {

  /**
    * Deserializes JSON into a {@link Plant} object.
    *
    * @param parser the parser used to parse the JSON
    * @param ctxt   the deserialization context
    * @return the deserialized Plant object
    * @throws IOException if an I/O error occurs during deserialization
    */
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

  /**
    * Helper method to deserialize a {@link JsonNode} into a {@link Plant}.
    *
    * @param treeNode    the JSON node representing the Plant
    * @return thedeserialized Plant object, or null if the node is invalid.
    */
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
