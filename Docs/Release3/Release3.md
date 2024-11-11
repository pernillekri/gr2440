# Release3.md

## Persistence

Our main concern during developing PlantTracker arose in the implementation of the persistence module. The persistence module, designed to store and manage user profiles, operates by loading all profiles from a JSON file into a list, iterating through this list to locate the appropriate profile, modifying it, and then saving the entire list back to the JSON file. This design choice, though functional for small-scale use, becomes unsustainable at scale. As the number of profiles grows, this process will require significant time and resources due to the need to repeatedly load, modify, and rewrite all profiles for any update.

JSON, as a data structure, is not optimized for high-frequency access and update operations on large datasets, primarily because it lacks the key-value access offered by databases. Using a database would be a more sustainable solution, as it would allow more efficient lookups and modifications without reading and writing the entire data set. However, due to time constraints and JSON being required by the course, we concluded that this is the best way. This allowed us to meet the project requirements and deadlines, but it presents potential long-term inefficiencies in data handling.

### Restapi
 
 // TODO: write aboput restapi.