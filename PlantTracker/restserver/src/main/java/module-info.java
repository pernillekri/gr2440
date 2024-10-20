module plant_tracker.restserver{
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires com.fasterxml.jackson.databind;
    requires plant_tracker.core;
    requires plant_tracker.persistence;
    exports restserver;
}
