// CHECKSTYLE:OFF

module plant_tracker.core {
    exports core;
    opens core to com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.annotation;
}

// CHECKSTYLE:ON
