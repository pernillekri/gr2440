package core;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import json.PlantTrackerPersistence;

public class PlantTracker {
    
    private PlantTrackerPersistence storageWorker;
    private List<Profile> profiles = new ArrayList<>();
    private Profile currentProfile;

    
    public PlantTracker(){
        storageWorker = new PlantTrackerPersistence();
        
        try{
        profiles = storageWorker.loadAllProfiles();
        }
        catch (IOException e){
            e.getStackTrace();
            System.out.println("Profiles not loaded");
        }
        System.out.println(profiles);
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

    public void changeProfileAge(Integer age){
        //TODO
        //change age in Profile object
        if(age==null || age<0){
            throw new IllegalArgumentException("Invalid age.");
        }
        currentProfile.setAge(age);
        
        try {
            //change name in Profile.java
            storageWorker.changeProfile(currentProfile, age);
        } catch (Exception e) {
            e.getStackTrace();
            System.out.println("failed to change profile age");
        }
    }

    public boolean profileExists(String name, Integer age){
        Profile potentialProfile = new Profile(name, age);
        return this.profiles.stream().anyMatch(s -> potentialProfile.nameIsEqual(s));
    }


    public List<Profile> getProfiles(){
        return new ArrayList<>(profiles);
    }

    public void handleLogin(String string){
        if(!nameIsValid(string)){
            throw new IllegalArgumentException("invalid name");
        }
        boolean found = false;
        for(Profile p : profiles){
            if (p.nameIsEqual(string)){
                found=true;
                currentProfile=p;
                CurrentProfileInfo.setProfile(p);
            }
        }
        if(!found){
            throw new IllegalArgumentException("User not found");
        }
        System.out.println("hello" + currentProfile.getFirstName());
    }

    
    public void handleRegister(String name, int age){
        if(!nameIsValid(name)){
            throw new IllegalArgumentException("invalid name");
        }
        if(profileExists(name, age)){
            throw new IllegalArgumentException("name already exists");
        }
        saveProfile(name, age);
        System.out.println(currentProfile.getFirstName());
    }

    public boolean nameIsValid(String name) {
        String regex = "^[A-ZÆØÅa-zæøåÉéÈèÜü]+([- ][A-ZÆØÅa-zæøåÉéÈèÜü]+)*$";

        if(!name.matches(regex)){
            return false;
        }
        return true;
    }

    public Profile getCurrentProfile(){
        return currentProfile;
    }

    public static void main(String[] args){
        PlantTracker tracker = new PlantTracker();
        
        // tracker.saveProfile("Jessica Liu",21);
        tracker.saveProfile("Emma Ruhcheva",20);
        // // tracker.saveProfile("Pernille Kristensen",20);
        // System.out.println(tracker.getProfiles().size());


        try {
            System.out.println(tracker.storageWorker.loadAllProfiles());
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error");
        }
       
        // /METHOD CREATED FOR TESTING!!
        // try {
        //     tracker.storageWorker.clearFile();
        // } catch (Exception e) {
        //     e.printStackTrace();
        //     System.out.println("Error");
        // }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PlantTracker{");
        sb.append("storageWorker=").append(storageWorker);
        sb.append(", profiles=").append(profiles);
        sb.append(", currentProfile=").append(currentProfile);
        sb.append('}');
        return sb.toString();
    }

    public void cleanStorage(){
        try {
            storageWorker.clearFile();
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error");
            }
    }

    // public static void main(String[] args){
    //     PlantTracker tracker = new PlantTracker();
    //     tracker.cleanStorage();
    //     System.out.println(tracker.getProfiles());
    // }
    
    
    // public static void main(String[] args){
    //     PlantTracker tracker = new PlantTracker();
        
    //     // tracker.saveProfile("Jessica Liu",21);
    //     // tracker.saveProfile("Emma Ruhcheva",20);
    //     // tracker.saveProfile("Pernille Kristensen",20);
    //     System.out.println(tracker.getProfiles().size());


    //     try {
    //         System.out.println(tracker.storageWorker.loadAllProfiles());
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //         System.out.println("Error");
    //     }
       
    //     //METHOD CREATED FOR TESTING!!
    //     // try {
    //     //     tracker.storageWorker.clearFile();
    //     // } catch (Exception e) {
    //     //     e.printStackTrace();
    //     //     System.out.println("Error");
    //     // }
    // }


	
}