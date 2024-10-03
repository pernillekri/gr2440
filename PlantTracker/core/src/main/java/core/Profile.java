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
                this.lastName = splitName.get(1);
            }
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

        if (this.firstName == otherProfile.getFirstName() && this.lastName == otherProfile.getLastName()) {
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

    public boolean nameIsEqual(String name){
        String firstName = name.split(" ")[0];
        String lastName = name.split(" ")[1];
        return (firstName.equals(getFirstName()) && lastName.equals(getLastName()));
    }

    public boolean nameIsEqual(Profile p){
        String firstName = p.getFirstName();
        String lastName = p.getLastName();
        return (firstName.equals(getFirstName()) && lastName.equals(getLastName()));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Profile{");
        sb.append("firstName=").append(firstName);
        sb.append(", lastName=").append(lastName);
        sb.append(", age=").append(age);
        sb.append(", plants=").append(plants);
        sb.append('}');
        return sb.toString();
    }


}
