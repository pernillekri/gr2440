package core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Plant implements Comparable<Plant>{
    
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
        List<String> validDays = Arrays.asList("monday","tuesday","wednesday","thursday","friday","saturday","sunday");
        return validDays.contains(day);
    }

    public void addWateringDay(String day){
        String dayLowerCase = day.toLowerCase();
        if(!validWateringDay(dayLowerCase)){
            throw new IllegalArgumentException("Watering day is invalid");
        }
        if(!wateringDays.contains(dayLowerCase)){
            wateringDays.add(dayLowerCase);
        }
    }

    public void removeWateringDay(String day){
        String dayLowerCase = day.toLowerCase();
        if(!validWateringDay(dayLowerCase)){
            throw new IllegalArgumentException("Watering day is invalid");
        }
        if(wateringDays.contains(dayLowerCase)){
            wateringDays.remove(dayLowerCase);
        }
    }

    public boolean hasWateringDays(){
        return !this.getWateringDays().isEmpty();
    }

    public void setName(String name) {
        if(!nameIsValid(name)){
            throw new IllegalArgumentException("Invalid name.");
        }
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAge(int age){
        if(age < 0){
            throw new IllegalArgumentException("Invalid age.");
        }
        this.age = age;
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

<<<<<<< HEAD
    public boolean nameIsValid(String name) {
        String regex = "^[A-ZÆØÅa-zæøåÉéÈèÜü]+$";
        
        if (!name.matches(regex)) {
            return false;
        }
        return true;
    }

=======
    @Override
    public int compareTo(Plant otherPlant) {
        return this.getName().compareTo(otherPlant.getName());
    }

    @Override
    public String toString() {
        return "Plant [wateringDays=" + wateringDays + ", name=" + name + ", type=" + type + ", age=" + age + "]";
    }


>>>>>>> 16-json-persistance-2
}
