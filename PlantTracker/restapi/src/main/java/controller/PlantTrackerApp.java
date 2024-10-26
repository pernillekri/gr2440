package controller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"core", "persistence", "controller"})
public class PlantTrackerApp {
  
    public static void main(String[] args) {
        SpringApplication.run(PlantTrackerApp.class, args);
    }
}
