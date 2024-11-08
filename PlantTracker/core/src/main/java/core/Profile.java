package core;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@see Profile} class represents a user profile within the PlantTracker
 * application {@see core.PlantTracker}
 * The Profile class contains a users personal details, such as first name, last
 * name, username, and password.
 * It includes methods to handle basic profile functionality, such that the
 * names in the profile follow a specific format, and that the age of a profile
 * is valid.
 * The class also includes managment of a user profiles inventory of plants, and
 * according methods for handling those plants.
 *
 */
public class Profile implements Comparable<Profile> {

    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private int age;
    private List<Plant> plants;
    private String token;

    public Profile() {
        // Parameterless constructor required for Jackson deserialization
    }

    /**
     * Creates a new Profile {@see Profile} with the
     * a specified name, age, username, and password.
     *
     * @param name     the full name of the user
     * @param age      the age of the user
     * @param username the username for the profile
     * @param password the password for the profile
     * @throws IllegalArgumentException if any of the arguments are invalid
     */
    public Profile(String name, int age,
            String username, String password) {
        this.plants = new ArrayList<>();
        setAge(age);
        setFullName(name);
        setUsername(username);
        setPassword(password);
        setNewToken();
    }

    /**
     * Creates a new Profile with the specified name and date of birth.
     * The age is automatically calculated from the date of birth, using the
     * {@link core.Profile#calculateAge(LocalDate)} method.
     *
     * @param fullName    the full name of the user
     * @param dateOfBirth the date of birth of the user which is a {@see LocalDate}
     *                    object
     * @throws IllegalArgumentException if the date of birth is invalid
     */
    public Profile(String fullName, LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("please choose a date");
        }
        this.plants = new ArrayList<>();
        setAge(dateOfBirth);
        setFullName(fullName);
        setNewToken();
    }

    /**
     * Generates a new unique token using UUID and sets it to the token field of
     * this class.
     */
    public void setNewToken() {
        this.token = UUID.randomUUID().toString();
    }

    /**
     * Retrieves the current token.
     *
     * @return the current token as a {@link String}.
     */
    public String getToken() {
        return this.token;
    }

    /**
     * Sets the token to the specified value.
     *
     * @param token the new token to be set.
     * @throws IllegalArgumentException if the provided token is null.
     */
    public void setToken(String token) {
        if (token == null) {
            throw new IllegalArgumentException("token can not be null");
        }
        this.token = token;
    }

    /**
     * Sets the first name of the user based on the provided full name.
     *
     * @param fullName **the full name of the user**
     * @throws IllegalArgumentException if the name is invalid
     */
    public void setFirstName(String fullName)
            throws IllegalArgumentException {
        if (false) {
            System.out.println("Profile: her er feilmeldingen til firstname");
            throw new IllegalArgumentException("Invalid name");
        }
        System.out.println("lhuolh");
        String[] splitName = fullName.split(" ");
        this.firstName = splitName[0];
    }

    // /**
    //  * Sets the last name of the user based on the provided full name.
    //  *
    //  * @param fullName the full name of the user
    //  * @throws IllegalArgumentException if the name is invalid
    //  */
    // public void setLastName(String fullName) {
    //     if (false) {
    //         throw new IllegalArgumentException("Invalid name");
    //     }
    //     System.out.println("her tester vi");
    //     System.out.println(fullName);

    //     String[] splitName = fullName.split(" ");
    //     System.out.println(splitName);

    //     // hard coded - not correct - fix - why run this
    //     this.lastName = fullName;
    // }

    /**
     * Sets the full name (first and last name
     * separated with a space) of the user.
     *
     * @param fullName the full name of the user
     * @throws IllegalArgumentException if the name is not in the correct format
     */
    public final void setFullName(String fullName) {
        if (false) {
            System.out.println("invalid name");
            throw new IllegalArgumentException("Invalid name");
        }

        String[] splitName = fullName.split(" ");
        System.out.println("Dette er fullName i setFullName" + fullName);
        this.firstName = splitName[0];
        this.lastName = splitName[1];
    }

    /**
     * Validates the provided name to
     * ensure it consists of two words, consists of only letters,
     * and is in the format "firstname lastname"
     * (a space separating the first and last name).
     *
     * @param name the name to validate
     * @return true if the name is valid, false otherwise
     */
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

    /**
     * Sets the age of the user.
     *
     * @param age an int representing the age of the user
     * @throws IllegalArgumentException if the age is below zero.
     */
    public final void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("The profile's age"
                    + " can not be below zero.");
        }
        this.age = age;
    }

    /**
     * Sets the age of the user based on their birthdate, using the
     * {@link core.Profile#calculateAge(LocalDate)} method.
     *
     * @param dateOfBirth an {@see LocalDate}
     *                    object representing the date of birth of a user
     * @throws IllegalArgumentException
     *                                  if the {@see LocalDate} object is null, or
     *                                  if
     *                                  the calculated age is unvalid.
     */
    public final void setAge(LocalDate dateOfBirth)
            throws IllegalArgumentException {
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("please choose a date");
        }

        this.age = calculateAge(dateOfBirth);

    }

    /**
     * Calculates the user's age based on their date of birth.
     *
     * @param dateOfBirth the date of birth of the user as a {@see LocalDate} object
     * @return the calculated age
     *
     * @throws IllegalArgumentException if the {@see LocalDate} object is null, or
     *                                  if
     *                                  the calculated age is unvalid.
     */
    public static int calculateAge(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("The date of birth"
                    + " can not be null.");
        }

        LocalDate today = LocalDate.now();
        int birthYear = dateOfBirth.getYear();
        int birthMonth = dateOfBirth.getMonthValue();
        int birthDay = dateOfBirth.getDayOfMonth();

        int currentYear = today.getYear();
        int currentMonth = today.getMonthValue();
        int currentDay = today.getDayOfMonth();

        if (currentYear - birthYear < 0) {
            throw new IllegalArgumentException("Invalid date");
        } else if (currentYear - birthYear == 0
                && currentMonth - birthMonth < 0) {
            throw new IllegalArgumentException("Invalid date");
        } else if (currentYear - birthYear == 0 && currentMonth
                - birthMonth == 0 && currentDay - birthDay < 0) {
            throw new IllegalArgumentException("Invalid date");
        }

        int age1 = currentYear - birthYear;

        if (currentMonth < birthMonth) {
            age1--;
        } else if (currentMonth == birthMonth) {
            if (currentDay < birthDay) {
                age1--;
            }
        }
        return age1;
    }

    /**
     * Sets the username of the profile.
     *
     * @param u the username to set.
     * @throws IllegalArgumentException
     *                                  if the username is {@code null} or invalid.
     */
    public final void setUsername(String u) throws IllegalArgumentException {
        if (u == null) {
            throw new IllegalArgumentException("Username can not be null.");
        }
        if (!u.matches("^[a-zA-Z0-9_-]+$")) {
            throw new IllegalArgumentException("Username can only contain "
                    + "letters, numbers, '-' and '_'");
        }
        this.username = u;
    }

    /**
     * Sets the password of the profile.
     *
     * @param p the password to be set, a {@code String}.
     * @throws IllegalArgumentException if the password is null or invalid.
     */
    public final void setPassword(String p) throws IllegalArgumentException {
        if (p == null) {
            throw new IllegalArgumentException("Password can not be null.");
        }
        if (p.length() == 0) {
            throw new IllegalArgumentException("Please enter password");
        }
        if (p.contains(" ")) {
            throw new IllegalArgumentException("Password cannot contain spaces");
        }
        this.password = p;
    }

    /**
     * Retrieves the username of the user.
     *
     * @return the username as a {@code String}.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Retrieves the password of the user.
     *
     * @return the password as a {@code String}.
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * Retrieves the first name of the user.
     *
     * @return the first name as a {@code String}.
     */
    public String getFirstName() {
        return this.firstName;
    }

    /**
     * Retrieves the last name of the user.
     *
     * @return the last name as a {@code String}.
     */
    public String getLastName() {
        return this.lastName;
    }

    /**
     * Retrieves the full name of the user
     * by combining the first and last name.
     *
     * @return the full name as a {@code String},
     *         which consists of the first name followed by the last name.
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Returns the age of the profile {@see core.Profile}.
     *
     * @return the age of the profile, represented as an integer.
     */
    public int getAge() {
        return this.age;
    }

    /**
     * Adds a plant {@see core.Plant} to the user's inventory.
     *
     * @param plant the plant to add.
     * @throws IllegalArgumentException if the plant is null.
     */
    public void addPlant(Plant plant) {
        if (plant == null) {
            throw new IllegalArgumentException("Plant can not be null.");
        }
        this.plants.add(plant);
    }

    /**
     * Returns a list of the user's plants {@see core.Plant} .
     *
     * @return a list of plants {@see core.Plant}.
     */
    public List<Plant> getPlants() {
        return new ArrayList<>(plants);
    }

    /**
     * Returns the number of plants {@see core.Plant} in the user's inventory.
     *
     * @return the number of plant {@see core.Plant}s.
     */
    public int getNumberOfPlants() {
        return this.getPlants().size();
    }

    /**
     * Checks if the profile {@see core.Profile} contains a specific plant
     * {@see core.Plant}.
     *
     * @param plant the plant {@see core.Plant} object to check for.
     * @return true if the user has the plant, false otherwise.
     */
    public boolean hasPlant(Plant plant) {
        return this.getPlants()
                .stream().anyMatch(p -> p.compareTo(plant) == 0);
    }

    /**
     * Checks if the profile {@see core.Profile} contains a specific plant
     * {@see core.Plant},
     * based on the name of the plant.
     *
     * @param plantToken the name of the plant
     *                   object {@see core.Plant} to check for.
     * @return true if the user has the plant, false otherwise.
     */
    public boolean hasPlant(String plantToken) {
        return this.getPlants().stream()
                .anyMatch(p -> p.getToken().equals(plantToken));
    }

    /**
     * Removes a plant {@see core.Plant} from the profiles's inventory
     * {@see core.Profile}.
     *
     * @param plant the plant {@see core.Plant} to remove.
     * @throws IllegalArgumentException if the plant is null or not found.
     */
    public void removePlant(Plant plant) {
        if (plant == null) {
            throw new IllegalArgumentException("Plant can not be null.");
        }
        if (!hasPlant(plant)) {
            throw new IllegalArgumentException("The plant is not "
                    + "contained in this Profile.");
        }
        this.plants.remove(plant);
    }

    /**
     * Checks if the provided name matches
     * the first and last names of this profile
     * {@see core.Profile}.
     *
     * @param fullName the full name to compare,
     *                 formatted as "firstName lastName".
     * @return true if the provided name matches the first and last names
     *         of this profile, false otherwise.
     */
    public boolean nameIsEqual(String fullName) {
        if (!validateName(fullName)) {
            throw new IllegalArgumentException("Invalid input");
        }
        String first = fullName.split(" ")[0];
        String last = fullName.split(" ")[1];
        return (first.equals(this.firstName) && last.equals(this.lastName));
    }

    /**
     * Checks if the provided profile @see core.Profile}
     * has the same first and last names as this
     * profile @see core.Profile}.
     *
     * @param p the profile to compare against.
     * @return true if the provided profile has the same first and last
     *         names
     *         as this profile, false otherwise.
     */
    public boolean nameIsEqual(Profile p) {
        return (this.firstName.equals(p.getFirstName())
                && this.lastName.equals(p.getLastName()));
    }

    /**
     * Compares this profile with another profile based on their usernames.
     *
     * @param otherProfile the profile {@see core.Profile} to compare with.
     * @return true if this profile is equal to the provided profile,
     *         false otherwise.
     */
    public boolean equalsProfile(Profile otherProfile) {
        return this.compareTo(otherProfile) == 0;
    }

    /**
     * Compares this profile with another profile based on the username
     * {@see core.Profile}.
     *
     * @param otherProfile {@see core.Profile}
     *                     the other profile to compare with.
     * @return a negative integer, zero, or a positive integer
     *         as this profile is
     *         less than, equal to, or greater than the specified profile.
     */
    @Override
    public int compareTo(Profile otherProfile) {
        return this.token.compareTo(otherProfile.getToken());
    }

    /**
     * Compares this profile object {@see core.Profile}
     * to another profile object to
     * chech if they are equal for all parameters.
     *
     * @param o the object to compare with.
     * @return true if the object is equal to this profile, true
     *         otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Profile profile = (Profile) o;
        return age == profile.age
                && Objects.equals(username, profile.username)
                && Objects.equals(password, profile.password)
                && Objects.equals(firstName, profile.firstName)
                && Objects.equals(lastName, profile.lastName)
                && Objects.equals(plants, profile.plants);
    }

    /**
     * Returns a hash code value for the {@see Profile} object.
     * This is based on the username, password, firstname, lastname,
     * age, and plants fields.
     *
     * @return a hash code value for this profile
     */
    @Override
    public int hashCode() {
        return Objects
                .hash(username, password, firstName, lastName, age, plants);
    }

    /**
     * Returns a string representation of the {@code Profile} object.
     * The string includes the {@code username},
     * {@code password}, {@code firstName},
     * {@code lastName}, {@code age}, and {@code plants}.
     *
     * @return a string representation of the profile
     */
    @Override
    public String toString() {
        return "Profile [username:" + username + ", password:" + password
                + ", name: " + firstName + " "
                + lastName + ", age:" + age + ", plants=" + plants + "]";
    }

}
