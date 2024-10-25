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

/**
 * Deserializer for {@see core.PlantTracker} objects from JSON, including their
 * list
 * of {@see core.Profile} objects.
 * Uses {@see ProfileDeserializer} to deserialize profiles.
 */
public class PlantTrackerDeserializer extends JsonDeserializer<PlantTracker> {

    private ProfileDeserializer profileDeserializer = new ProfileDeserializer();

    /**
     * Deserializes a {@link PlantTracker} from JSON.
     *
     * @param parser the parser used to parse the JSON
     * @param ctxt   the deserialization context
     * @return the deserialized {@link PlantTracker}
     * @throws IOException if deserialization fails
     */
    @Override
    public PlantTracker deserialize(JsonParser parser, DeserializationContext ctxt)
            throws IOException, JacksonException {
        TreeNode treeNode = parser.getCodec().readTree(parser);
        return deserialize((JsonNode) treeNode);
    }

    /**
     * Helper method to deserialize the {@link PlantTracker} from a
     * {@link JsonNode}.
     *
     * @param treeNode the JSON node representing the tracker
     * @return the deserialized {@link PlantTracker}
     */
    PlantTracker deserialize(JsonNode treeNode) {
        if (treeNode instanceof ObjectNode objectNode) {

            PlantTracker plantTracker = new PlantTracker();
            JsonNode profilesNode = objectNode.get("profiles");

            if (profilesNode instanceof ObjectNode profilesObjectNode) {
                profilesObjectNode.fields().forEachRemaining(entry -> {
                    String token = entry.getKey();
                    JsonNode profileNode = entry.getValue();

                    Profile profile = profileDeserializer.deserialize(profileNode);
                    if (profile != null) {
                        profile.setToken(token);
                        plantTracker.localSaveProfile(profile);
                    }
                });
            }
            return plantTracker;
        }
        System.out.println("noe gikk galt");
        return null;
    }
}