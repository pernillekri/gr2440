package core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Plant {
    
    private List<String> wateringDays = new ArrayList<>();
    private String name;
    private String type;
    private Integer age;

    public Plant(String name, String type, int age){
        this.name = name;
        this.type = type;
        this.age = age;
    }
    
    public boolean validWateringDay(String day){
        List<String> validDays = Arrays.asList("Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday");
        return validDays.contains(day);
    }

    //TODO:
    public void setWateringDay(String day){
        if(validWateringDay(day) && !wateringDays.contains(day)){
            wateringDays.add(day);
        }
    }

    public boolean hasWateringDays(){
        return !this.getWateringDays().isEmpty();
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<String> getWateringDays(){
        return this.wateringDays;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public Integer getAge() {
        return age;
    }

}
