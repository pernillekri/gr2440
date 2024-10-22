module plant_tracker.ui {
    requires plant_tracker.core;
    requires plant_tracker.persistence;
    
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;

    exports ui;

    opens ui to javafx.graphics, javafx.fxml;
}
