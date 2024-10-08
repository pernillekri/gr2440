package core;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Profile implements Comparable<Profile> {

    private String username;
    private String password;

    private String firstName;
    private String lastName;
    private int age;
    private List<Plant> plants;

    public Profile(String name, int age, String username, String password) {
        setAge(age);
        setFullName(name);
        setUsername(username);
        setPassword(password);
        this.plants = new ArrayList<>();
    }

    public Profile(String name, LocalDate dateOfBirth) {
        setAge(dateOfBirth);
        setFullName(name);
        this.plants = new ArrayList<>();
    }

    // Set first name
    public void setFirstName(String fullName) throws IllegalArgumentException {
        if (!validateName(fullName)) {
            throw new IllegalArgumentException("Invalid name");
        }
        String[] splitName = fullName.split(" ");
        this.firstName = splitName[0];
    }

    // Set last name
    public void setLastName(String fullName) {
        if (!validateName(fullName)) {
            throw new IllegalArgumentException("Invalid name");
        }
        String[] splitName = fullName.split(" ");
        this.lastName = splitName[1];
    }

    public void setFullName(String fullName) {
        if (!validateName(fullName)) {
            throw new IllegalArgumentException("Invalid name");
        }

        String[] splitName = fullName.split(" ");

        this.firstName = splitName[0];
        this.lastName = splitName[1];
    }

    // Validate name
    // Name can only consist of two names: first name and last name
    // Can only consist of letters, not numbers
    public boolean validateName(String name) {
        List<String> nameArray = Arrays.asList(name.trim().split(" "));
        if (nameArray.size() != 2) {
            return false;
        }
        for (String p : nameArray) {
            if (!p.matches("[a-zA-ZæøåÆØÅ]+")) {
                return false;
            }
        }
        return true;
    }

    // set age
    public void setAge(int age) {
        this.age = age;
    }

    public void setAge(LocalDate dateOfBirth) throws IllegalArgumentException {
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("please choose a date");
        }

        this.age = calculateAge(dateOfBirth);

    }

    public int calculateAge(LocalDate dateOfBirth) {
        LocalDate today = LocalDate.now();

        int birthYear = dateOfBirth.getYear();
        int birthMonth = dateOfBirth.getMonthValue();
        int birthDay = dateOfBirth.getDayOfMonth();

        int currentYear = today.getYear();
        int currentMonth = today.getMonthValue();
        int currentDay = today.getDayOfMonth();

        if (currentYear - birthYear < 0) {
            throw new IllegalArgumentException("Invalid date");
        } else if (currentYear - birthYear == 0 && currentMonth - birthMonth < 0) {
            throw new IllegalArgumentException("Invalid date");
        } else if (currentYear - birthYear == 0 && currentMonth - birthMonth == 0 && currentDay - birthDay < 0) {
            throw new IllegalArgumentException("Invalid date");
        }

        int age = currentYear - birthYear;

        if (currentMonth < birthMonth) {
            age--;
        } else if (currentMonth == birthMonth) {
            if (currentDay < birthDay) {
                age--;
            }
        }

        return age;
    }

    public void setUsername(String username) throws IllegalArgumentException {
        if(username == null){
            throw new IllegalArgumentException("Username can not be null.");
        }

        if (!username.matches("^[a-zA-Z0-9_-]+$")) {
            throw new IllegalArgumentException("Username can only contain letters, numbers, '-' and '_'");
        }

        this.username = username;
    }

    public void setPassword(String password) throws IllegalArgumentException {
        if(password == null){
            throw new IllegalArgumentException("Password can not be null.");
        }
        if (password.length() == 0) {
            throw new IllegalArgumentException("Please enter password");
        }
        if (password.contains(" ")) {
            throw new IllegalArgumentException("Password cannot contain spaces");
        }
        this.password = password;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int getAge() {
        return this.age;
    }

    public void addPlant(Plant plant) {
        if(plant == null){
            throw new IllegalArgumentException("Plant can not be null.");
        }
        this.plants.add(plant);
    }

    public List<Plant> getPlants() {
        return new ArrayList<>(plants);
    }

    public int getNumberOfPlants() {
        return this.getPlants().size();
    }

    public boolean hasPlant(Plant plant) {
        return this.getPlants().stream().anyMatch(p -> p.compareTo(plant) == 0);
    }

    public boolean hasPlant(String plantName) {
        return this.getPlants().stream().anyMatch(p -> p.getName().equals(plantName));
    }

    public void removePlant(Plant plant) {
        if (!hasPlant(plant)) {
            throw new IllegalArgumentException("The plant is not contained in this Profile.");
        }
        this.plants.remove(plant);
    }

    public boolean nameIsEqual(String name) {
        String firstName = name.split(" ")[0];
        String lastName = name.split(" ")[1];
        return (firstName.equals(getFirstName()) && lastName.equals(getLastName()));
    }

    public boolean nameIsEqual(Profile p) {
        String firstName = p.getFirstName();
        String lastName = p.getLastName();
        return (firstName.equals(getFirstName()) && lastName.equals(getLastName()));
    }

    // Check if other profile is the same as this
    public boolean equalsProfile(Profile otherProfile) {
        return this.compareTo(otherProfile) == 0;
    }

    @Override
    public int compareTo(Profile otherProfile) {
        return this.username.compareTo(otherProfile.getUsername());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        Profile profile = (Profile) o;
        return age == profile.age &&
                Objects.equals(username, profile.username) &&
                Objects.equals(password, profile.password) &&
                Objects.equals(firstName, profile.firstName) &&
                Objects.equals(lastName, profile.lastName) &&
                Objects.equals(plants, profile.plants);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, password, firstName, lastName, age, plants);
    }

    @Override
    public String toString() {
        return "Profile [username:" + username + ", password:" + password + ", " + firstName + " "
                + lastName + ", age:" + age + ", plants=" + plants + "]";
    }

}
