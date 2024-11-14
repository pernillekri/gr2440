module plant_tracker.ui {
    requires plant_tracker.core;
    requires plant_tracker.persistence;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires com.fasterxml.jackson.databind;
    requires java.net.http;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;

    exports ui;

    opens ui to javafx.graphics, javafx.fxml;
}
