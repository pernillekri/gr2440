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

/**
 * Custom deserializer for the {@link Profile} class.
 * Converts a JSON object into a Profile object.
 */
public class ProfileDeserializer extends JsonDeserializer<Profile> {

  private PlantDeserializer plantDeserializer = new PlantDeserializer();

  /**
   * Deserializes JSON into a {@link Profile} object.
   *
   * @param parser the parser used to parse the JSON
   * @param ctxt   the deserialization context
   * @return the deserialized Profile object
   * @throws IOException if an I/O error occurs during deserialization
   */
  @Override
  public Profile deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
    TreeNode node = parser.getCodec().readTree(parser);
    return deserialize((JsonNode) node);
  }

  /**
   * Helper method to deserialize a {@link JsonNode} into a {@link Profile}.
   *
   * @param treeNode the JSON node representing the Profile
   * @return the deserialized Profile object, or null if the node is invalid
   */
  Profile deserialize(JsonNode treeNode) {
    if (treeNode instanceof ObjectNode objectNode) {

      String firstName = treeNode.get("first_name").asText();
      String lastName = treeNode.get("last_name").asText();
      String username = treeNode.get("username").asText();
      String password = treeNode.get("password").asText();
      int age = treeNode.get("age").asInt();

      Profile profile = new Profile(firstName + " " + lastName, age, username, password);

      JsonNode plantsNode = objectNode.get("plants");

      if (!plantsNode.isEmpty()) {
        for (JsonNode plant : (ArrayNode) plantsNode) {
          Plant p = plantDeserializer.deserialize(plant);
          if (p != null) {
            profile.addPlant(p);
          }
        }
      }
      return profile;
    }
    return null;
  }

  // String firstName = node.get("first_name").asText();
  // String lastName = node.get("last_name").asText();
  // int age = node.get("age").asInt();

  // Profile profile = new Profile(firstName + " " + lastName, age);

  // if(node.has("plants")){
  // ObjectMapper mapper = (ObjectMapper) parser.getCodec();
  // for (JsonNode plantNode : node.get("plants")) {
  // //Deserialize each plant:
  // Plant plant = mapper.treeToValue(plantNode, Plant.class);
  // profile.addPlant(plant);
  // }
  // }
  // return profile;

}
