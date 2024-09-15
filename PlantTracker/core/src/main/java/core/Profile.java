package main.java.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Profile {

    private String firstName;
    private String lastName;
    private Integer age;
    private List<PlantProfile> plants = new ArrayList<>();

    public Profile(String name, Integrer age){
        if(!validWateringDay){
            throw new IllegalargumentException("Invalid watering day");
        }
        if(!validateName){
            throw new IllegalargumentException("Invalid name");
        }
        if(){
            throw new IllegalargumentException("Invalid name");
        }
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getAge(){
        return age;
    }

    public List<PlantProfile> getPlants(){
        return new Arraylist<>(plants);
    }



}
