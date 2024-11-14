package controller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Plant Tracker server.
 *
 * <p>Starts the Spring Boot application, scanning components in
 * "core", "persistence", and "controller" packages.
 */
@SpringBootApplication(scanBasePackages = {"core", "persistence", "controller"})
public class PlantTrackerApp {

    /**
     * Runs the Plant Tracker server.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(PlantTrackerApp.class, args);
    }
}
