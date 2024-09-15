package main.java.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Profile {

    private String name;
    private Integer age;
    private String wateringDay;
    private List<PlantProfile> plants = new ArrayList<>();
    private SavePlantTracker saver;


    public Profile(String name, Integrer age, String wateringDay){

    }

    public boolean validWateringDay(String day){
        List<String> validDays = Arrays.asList("Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday");
        return validDays.contains(day);
    }

    

}
