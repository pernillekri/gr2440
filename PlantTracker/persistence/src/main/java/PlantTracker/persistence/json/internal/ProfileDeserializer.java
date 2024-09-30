package json.internal;

import java.io.IOException;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import core.Plant;
import core.Profile;

public class ProfileDeserializer extends JsonDeserializer<Profile> {

  //Returnerer en profil

  @Override
  public Profile deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException, JacksonException {
      JsonNode node = parser.getCodec().readTree(parser);
      
      String firstName = node.get("first_name").asText();
      String lastName = node.get("last_name").asText();
      int age = node.get("age").asInt();

      Profile profile = new Profile(firstName + " " + lastName, age);

      if(node.has("plants")){
        ObjectMapper mapper = (ObjectMapper) parser.getCodec();
        for (JsonNode plantNode : node.get("plants")) {
            //Deserialize each plant:
            Plant plant = mapper.treeToValue(plantNode, Plant.class);
            profile.addPlant(plant);
        }
      }
      return profile;
  }

  
  

}
