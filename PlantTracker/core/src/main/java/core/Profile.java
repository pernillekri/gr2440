package core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Profile {

    private String firstName;
    private String lastName;
    private String fullName;
    private int age;
    private List<Plant> plants;

    public Profile(String name, int age){
        setAge(age);
        setFirstName(name);
        setLastName(name);
        setFullName(name);
        this.plants = new ArrayList<>();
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

    public void setFullName(String fullName){
        if(!validateName(fullName)){
            throw new IllegalArgumentException("Invalid name");
        }
        this.fullName = fullName;

        String[] nameParts = fullName.split(" ");
        setFirstName(nameParts[0]);
        setLastName(nameParts[1]);
    }

    public String getFullName(){
        return this.fullName;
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

    public void addPlant(Plant plant){
        this.plants.add(plant);
    }

    public List<Plant> getPlants(){
        return new ArrayList<>(plants);
    }

    public int getNumberOfPlants(){
        return this.getPlants().size();
    }

    public boolean hasPlant(Plant plant){
        return this.getPlants().contains(plant);
    }

    public void removePlant(Plant plant){
        if(!hasPlant(plant)){
            throw new IllegalArgumentException("The plant is not contained in this Profile.");
        }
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
        return "Profile [" + firstName + " " + lastName + ", age=" + age
                + ", plants=" + plants + "]";
    }
    
}
