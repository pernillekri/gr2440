package core;

import java.util.ArrayList;
import java.util.List;

import core.PlantTrackerStorage.JSONPlantTrackerStorage;

/**
 * The {@see core.PlantTracker} class manages a collection of profiles
 * {@see core.Profile}
 * for a plant tracking application. It allows adding, checking for,
 * and retrieving profiles, as well as clearing all stored profiles.
 */
public final class PlantTracker {

    private JSONPlantTrackerStorage storageWorker;
    private List<Profile> profiles = new ArrayList<>();
    private Profile currentProfile;

    
    public PlantTracker(){
        storageWorker = new JSONPlantTrackerStorage();
        
        try{
        profiles = storageWorker.loadAllProfiles();
        }
        catch (IOException e){
            e.getStackTrace();
            System.out.println("Profiles not loaded");
        }
    }

    public void saveProfile(String name, Integer age){
        Profile newP = new Profile(name, age);
        profiles.add(newP);
        currentProfile=newP;
        CurrentProfileInfo.setProfile(newP);

        try{
            storageWorker.saveProfile(newP);
            }
            catch (IOException e){
                e.getStackTrace();
                System.out.println("failed to save profile");
            }
    }
    

    public void changeProfileName(String name){
        try {
            //change name in Profile.java
            storageWorker.changeProfile(currentProfile, name);
        } catch (IOException e) {
            e.getStackTrace();
            System.out.println("failed to change profileName.");
        }
        
        
    }
    
     public int calculateAge(LocalDate dateOfBirth) {
        if(dateOfBirth==null){
            throw new IllegalArgumentException("please choose a date");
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
        } else if (currentYear - birthYear == 0 && currentMonth - birthMonth < 0) {
            throw new IllegalArgumentException("Invalid date");
        } else if (currentYear - birthYear == 0 && currentMonth - birthMonth == 0 && currentDay - birthDay < 0) {
            throw new IllegalArgumentException("Invalid date");
        }
        this.profiles.add(profile);
        //System.out.println("PlantTracker.java: profile saved locally");
    }


    /**
     * Sets the current profile {@see core.Profile} to
     * the given profile if it exists in the tracker {@see core.PlantTracker}.
     *
     * @param profile the profile to set as the current profile
     * @throws IllegalArgumentException if the profile does not exist in the tracker
     */
    public void setCurrentProfile(Profile profile) {
        Profile cp = profiles.stream().filter(p -> p.nameIsEqual(profile)).findFirst().orElse(null);
        if (cp == null) {
            System.out.println("failed to set current profile.");
            throw new IllegalArgumentException("failed to set current profile.");
        }
        currentProfile = cp;
    }

    /**
     *Returns the profile that is currently logged in.
     *
     *@return currentProfile field in PlantTracker object
     */
    public Profile getCurrentProfile() {
        return currentProfile;
    }



    /**
     * Checks if a given profile {@see core.Profile} exists in the PlantTracker
     * {@see core.PlantTracker}.
     *
     * @param profile the profile {@see core.Profile} to check
     * @return true if the profile exists and false otherwise
     */
    public boolean profileExists(Profile profile) {
        if (profile == null) {
            throw new IllegalArgumentException("Profile can not be null.");
        }
        return this.profiles.stream().anyMatch(s -> s.compareTo(profile) == 0);
    }

    // public boolean profileExists(String username){
    // return this.profiles.stream().anyMatch(s ->
    // s.getUsername().equals(username));
    // }

    /**
     * Returns list containing all profiles in the app system.
     *
     * @return the list containing all profiles in the system
     */
    public ArrayList<Profile> getProfiles() {
        return new ArrayList<>(profiles);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PlantTracker{");
        sb.append(", profiles=").append(profiles);
        sb.append('}');
        return sb.toString();
    }

}

