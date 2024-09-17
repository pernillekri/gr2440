package core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Profile {

    private String firstName;
    private String lastName;
    private int age;
    private List<Plant> plants = new ArrayList<>();

    public Profile(String name, int age){

        setAge(age);
        setFirstName(name);
        setLastName(name);
    }

    //Set first name
    public void setFirstName(String name) {
        if (validateName(name)) {
            this.firstName = name.split(" ")[0];
        }
    }

    //Set last name
    public void setLastName(String name) {
        List<String> splitName = Arrays.asList(name.split(" "));

        if (validateName(name)) {
            if (splitName.size() == 2) {
                this.lastName = name.split(" ")[0]; 
            }
    
            this.lastName = name.split(" ")[1];
        }
    }

    //Validate name
    //Name can only consist of two names: first name and last name
    //Can only consist of letters, not numbers
    public boolean validateName(String name) {

        boolean isValid = true;
        List<String> splitName = Arrays.asList(name.split(" "));

        if (splitName.size() > 2) {
            isValid = false;
        }

        for (char c: name.toCharArray()) {
            if (Character.isDigit(c)) {
                isValid = false;
                break;
            }
        }

        return isValid;
    }

    //Check if other profile is the same as this
    public boolean equalsProfile(Profile otherProfile) {
        boolean isTheSame = false;

        if (this.firstName == otherProfile.getFirstName() || this.lastName == otherProfile.getLastName()) {
            isTheSame = true;
        }

        if (this.age == otherProfile.getAge()) {
            isTheSame = true;
        }

        return isTheSame;
    }

    //set age
    public void setAge(int age) {
        this.age = age;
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

    public List<Plant> getPlants(){
        return new ArrayList<>(plants);
    }

}
