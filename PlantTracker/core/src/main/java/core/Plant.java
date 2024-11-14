package core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The Plant class represents a plant {@see core.Plant} with specific
 * characteristics,
 * including its name, type, age, and the days it needs watering.
 * It implements the {@link Comparable} interface to allow comparison between
 * different plants based on their names.
 * The class provides methods to manage watering days, validate names, and
 * access and change the plant's attributes.
 *
 */
public class Plant implements Comparable<Plant> {

    private List<String> wateringDays = new ArrayList<>();
    private String name;
    private String type;
    private Integer age;
    private String token;

    /**
     * Constructs a new {@see core.Plant} with
     * the specified name, type, and age.
     *
     * @param name the name of the plant.
     * @param type the type of the plant.
     * @param age  the age of the plant in years.
     */
    public Plant(String name, String type, int age) {
        setName(name);
        setType(type);
        setAge(age);
        setNewToken();
    }

    /**
     * Sets a new token to the plant object.
     */
    public void setNewToken() {
        this.token = UUID.randomUUID().toString();
    }

    /**
     * Sets the plants token as a String.
     *
     * @param token as a String
     */
    public void setToken(String token) {
        if (token == null) {
            throw new IllegalArgumentException("token can not be null");
        }
        this.token = token;
    }

    /**
     * Returns the plants token as a String.
     *
     * @return token as a String
     */
    public String getToken() {
        return this.token;
    }

    /**
     * Checks if the given day is a valid watering day.
     *
     * @param day the day to check.
     * @return true if the day is valid; false otherwise.
     */
    public boolean validWateringDay(String day) {
        List<String> validDays = Arrays.asList("Monday", "Tuesday",
            "Wednesday", "Thursday", "Friday", "Saturday", "Sunday");
        return validDays.contains(day);
    }

    /**
     * Adds a watering day to the plant's list of watering days {@see core.Plant}.
     *
     * @param day the day to add as a watering day.
     * @throws IllegalArgumentException if the specified day is invalid or
     *                                  if the day is already in the list.
     */
    public void addWateringDay(String day) {
        if (!validWateringDay(day)) {
            throw new IllegalArgumentException("Watering day is invalid");
        }
        if (!wateringDays.contains(day)) {
            wateringDays.add(day);
        }
    }

    /**
     * Removes a watering day from the plant's list of watering days
     * {@see core.Plant}.
     *
     * @param day the day to remove from the list.
     * @throws IllegalArgumentException if the specified day is invalid.
     */
    public void removeWateringDay(String day) {
        if (!validWateringDay(day)) {
            throw new IllegalArgumentException("Watering day is invalid");
        }
        if (wateringDays.contains(day)) {
            wateringDays.remove(day);
        }
    }

    /**
     * Checks if the plant {@see core.Plant} has any watering days.
     *
     * @return true if the plant {@see core.Plant} has any watering days and false
     *         otherwise.
     */
    public boolean hasWateringDays() {
        return !this.getWateringDays().isEmpty();
    }

    /**
     * Validates the specified name according to the defined naming conventions.
     *
     * @param name the name to validate.
     * @return true if the name is valid and false otherwise.
     */
    public static boolean nameIsValid(String name) {
        String regex = "^[A-ZÆØÅa-zæøåÉéÈèÜü]+([- ][A-ZÆØÅa-zæøåÉéÈèÜü]+)*$";

        return name.matches(regex);
    }

    /**
     * Sets the name of the plant {@see core.Plant} .
     *
     * @param name the new name of the plant {@see core.Plant} .
     * @throws IllegalArgumentException if the name is invalid.
     */
    public void setName(String name) {
        if (!nameIsValid(name)) {
            throw new IllegalArgumentException("Invalid name.");
        }
        this.name = name;
    }

    /**
     * Sets the type of the plant {@see core.Plant}.
     *
     * @param type the new type of the plant.
     *
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Sets the age of the plant {@see core.Plant}.
     *
     * @param age the new age of the plant.
     * @throws IllegalArgumentException if the age is below zero.
     */
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;
    }

    /**
     * Gets the list of watering days for the plant.
     *
     * @return a list of days the plant needs to be watered.
     */
    public List<String> getWateringDays() {
        return this.wateringDays;
    }

    /**
     * Gets the name of the plant.
     *
     * @return the name of the plant.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the type of the plant.
     *
     * @return the type of the plant.
     */
    public String getType() {
        return type;
    }

    /**
     * Gets the age of the plant.
     *
     * @return the age of the plant.
     */
    public Integer getAge() {
        return age;
    }

    /**
     * Compares this plant {@see core.Plant} with another plant object based on
     * their name.
     *
     * @param otherPlant {@see core.Plant} the other plant to compare with.
     * @return a negative integer, zero, or a positive integer as this profile is
     *         less than, equal to, or greater than the specified profile.
     */
    @Override
    public int compareTo(Plant otherPlant) {
        return this.getToken().compareTo(otherPlant.getToken());
    }

    /**
     * Compares this {@see core.Plant} instance to the specified object for
     * equality.
     * Two {@see core.Plant} instances are considered equal if they have the same
     * name, type, age, watering days and token.
     *
     * @param object the object to compare with this {@see core.Plant} instance.
     * @return true if the specified object is equal to this {@code Plant};
     *         false otherwise.
     */
    @Override
    public boolean equals(Object object) {
        if (object ==  null) {
            throw new IllegalArgumentException("Invalid input");
        }
        if (this == object) {
            return true;
        }
        if (getClass() != object.getClass()) {
            return false;
        }

        Plant p = (Plant) object;
        return (Objects.equals(age, p.age) && Objects.equals(type, p.type) && Objects.equals(name, p.name)
                && Objects.equals(wateringDays, p.wateringDays) && Objects.equals(token, p.token));
    }

    /**
     * Returns a hash code value for the plant, using its name, type, age, and
     * watering days.
     *
     * @return a hash code value for this plant.
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, type, age, wateringDays);
    }

    /**
     * Returns a string representation of the plant, including its name, type,
     * age, and watering days.
     *
     * @return a string representation of the plant.
     */
    @Override
    public String toString() {
        return "Plant [wateringDays=" + wateringDays
                    + ", name=" + name + ", type=" + type + ", age=" + age + "]";
    }
}
