package core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Profile {

    private String firstName;
    private String lastName;
    private int age;
    private List<PlantProfile> plants = new ArrayList<>();

    //dummy values.
    private boolean validWateringDay = false;
    private boolean validName = false;

    public Profile(String name, int age){
        this.age = age;

        if(!validWateringDay){
            throw new IllegalArgumentException("Invalid watering day");
        }
        if(!validName){
            throw new IllegalArgumentException("Invalid name");
        }
        // if(){
        //     throw new IllegalargumentException("Invalid name");
        // }
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public int getAge(){
        return this.age;
    }

    public List<PlantProfile> getPlants(){
        return new ArrayList<>(plants);
    }

}
