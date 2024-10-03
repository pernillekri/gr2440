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

import core.PlantTracker;
import core.Profile;

public class PlantTrackerDeserializer extends JsonDeserializer<PlantTracker> {

  private ProfileDeserializer profileDeserializer = new ProfileDeserializer();

  @Override
  public PlantTracker deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
    TreeNode treeNode = parser.getCodec().readTree(parser);
    return deserialize((JsonNode) treeNode);
  }
  
    PlantTracker deserialize(JsonNode treeNode){
      if(treeNode instanceof ObjectNode objectNode){
        PlantTracker plantTracker = new PlantTracker();
        JsonNode profilesNode = objectNode.get("profiles");
        if(profilesNode instanceof ArrayNode arrayNode){
          for (JsonNode profileNode : arrayNode){
            Profile profile = profileDeserializer.deserialize(profileNode);
            if(profile != null){
              plantTracker.localSaveProfile(profile);
            }
          }
        }
        return plantTracker;
      }
      return null;
    }
}
