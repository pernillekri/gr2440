package core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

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
        List<String> validDays = Arrays.asList("Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday");
        return validDays.contains(day);
    }

    public void addWateringDay(String day){
        if(!validWateringDay(day)){
            throw new IllegalArgumentException("Watering day is invalid");
        }
        if(!wateringDays.contains(day)){
            wateringDays.add(day);
        }
    }

    public void removeWateringDay(String day){
        if(!validWateringDay(day)){
            throw new IllegalArgumentException("Watering day is invalid");
        }
        if(wateringDays.contains(day)){
            wateringDays.remove(day);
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
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;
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

    public static boolean nameIsValid(String name) {
        String regex = "^[A-ZÆØÅa-zæøåÉéÈèÜü]+([- ][A-ZÆØÅa-zæøåÉéÈèÜü]+)*$";
    
        return name.matches(regex);
            
    }

   
    @Override
    public int compareTo(Plant otherPlant) {
        return this.getName().compareTo(otherPlant.getName());
    }

    @Override
    public boolean equals(Object object) {
        if (this == object){
             return true;
        }
        if (getClass() != object.getClass() || object == null){
             return false;
        }

        Plant p = (Plant) object;
        return (age == p.age && Objects.equals(type, p.type) && Objects.equals(name, p.name) && Objects.equals(wateringDays, p.wateringDays));
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type, age, wateringDays);
    }

    @Override
    public String toString() {
        return "Plant [wateringDays=" + wateringDays + ", name=" + name + ", type=" + type + ", age=" + age + "]";
    }



}

