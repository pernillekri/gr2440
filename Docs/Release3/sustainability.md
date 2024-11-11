# Sustainability.md

---

## Reflection on Sustainability in the PlantTracker Project

---

### Sustainability concern: Inefficiency in Persistence

Our main sustainability concern during developing PlantTracker arose in the persistence module. The persistence module, designed to store and manage user profiles, operates by loading all profiles from a JSON file into a list, iterating through this list to locate the appropriate profile, modifying it, and then saving the entire list back to the JSON file. This design choice, though functional for small-scale use, becomes unsustainable at scale. As the number of profiles grows, this process will require significant time and resources due to the need to repeatedly load, modify, and rewrite all profiles for any update. This recource consumption will be reflected in runtime and energy consumption, and in turn; slower performance as the application scales.

JSON, as a data structure, is not optimized for high-frequency access and update operations on large datasets, primarily because it lacks the key-value access offered by databases. Using a database would be a more sustainable solution, as it would allow more efficient lookups and modifications without reading and writing the entire data set. However, due to time constraints and JSON being required by the course, we concluded that this is the best way. This allowed us to meet the project requirements and deadlines, but it presents potential long-term inefficiencies in data handling.

### Encouraging Environmental Awareness Through Plant Care

PlantTracker helps users make sustainable choices by getting them to care for and grow plants. Growing your own plants, especially vegetables, can cut down on the need to buy imported produce, which reduces greenhouse gases linked to transporting food. Plus, by encouraging both indoor and outdoor gardening, PlantTracker helps people become more aware of the benefits of growing their own food locally.

Beyond just growing food, taking care of plants can make indoor spaces healthier by improving air quality. Gardening also boosts biodiversity, especially when users choose to grow plants that attract pollinators like bees and butterflies. Altogether, the app encourages small, positive actions that help the environment and support a sustainable lifestyle.

### Future Improvements for Enhanced Sustainability

In conclusion, while PlantTracker has room for sustainability improvements in its persistence design, it promotes environmental awareness by encouraging plant care. In the future, optimizing data handling with a more efficient storage solution would align better with sustainability goals. This reflection has highlighted both the sustainable practices that PlantTracker encourages and the importance of efficient data management in developing software.
