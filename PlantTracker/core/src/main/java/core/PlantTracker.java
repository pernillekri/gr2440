package core;


import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import json.PlantTrackerPersistence;

public class PlantTracker {
    
    private List<Profile> profiles;
    public Profile currentProfile;

    
    public PlantTracker(){
        profiles  = new ArrayList<>();
        currentProfile = new Profile("default name", 0, "defaultUsername", "defaultPassword");

    }

    public PlantTracker(boolean defaultProfile){
        profiles  = new ArrayList<>();
        if(defaultProfile){
            currentProfile = new Profile("default name", 0, "defaultUsername", "defaultPassword");
        }

    
    }


    // public void loadAllProfiles(){
    //     try {
    //         this.profiles=storageWorker.loadAllProfiles();
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //         System.out.println("Error loading all profiles");
    //     }
    // }


    public void clearAllProfiles(){
        profiles.clear();
    }

    // public void saveProfile(Profile profile) {
    //     try{
    //         storageWorker.saveProfile(profile);
    //         localSaveProfile(profile);
    //         }
    //         catch (IOException e){
    //             e.getStackTrace();
    //             System.out.println("failed to save profile");
    //         }
    // }

    // public void saveProfile(String name, Integer age, String username, String password){
    //     Profile newP = new Profile(name, age, username, password);

    //     try{
    //         storageWorker.saveProfile(newP);
    //         localSaveProfile(newP);
    //         }
    //         catch (IOException e){
    //             e.getStackTrace();
    //             System.out.println("failed to save profile");
    //         }
    // }

    public void localSaveProfile(Profile profile){
        this.profiles.add(profile);
    }

    public void setCurrentProfile(Profile profile){
        if(profileExists(profile)){
            // currentProfile = profile;
            CurrentProfileInfo.setProfile(profile);
        }
        
        else{
            Profile newP = new Profile(profile.getFirstName() + " " + profile.getLastName(), profile.getAge();
            // , profile.getUsername(), profile.getPassword());
            // currentProfile = newP;
        }
    }

    public setCurrentProfileName(String name) {
        currentProfile.setFullName(name);
    }
    

    public void changeProfileName(String name){
        if(name == null){
            throw new IllegalArgumentException("Invalid name.");
        }
        try {
            currentProfile.setFullName(name);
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

    // public void changeProfileAge(Integer age){
    //     // TODO: move logic to profile
    //     if(age==null || age<0){
    //         throw new IllegalArgumentException("Invalid age.");
    //     }
    //     try {
    //         //change name in Profile.java
    //         storageWorker.changeProfile(currentProfile, age);
    //         currentProfile.setAge(age);
    //     } catch (Exception e) {
    //         e.getStackTrace();
    //         System.out.println("failed to change profile age");
    //     }
    // }

    public boolean profileExists(Profile profile){
        return this.profiles.stream().anyMatch(s -> s.compareTo(profile) == 0);
    }

    public boolean profileExists(String username){
        return this.profiles.stream().anyMatch(s -> s.getUsername().equals(username));
    }
   


    public ArrayList<Profile> getProfiles(){
        return new ArrayList<>(profiles);
    }


    // public void setStorageWorker(PlantTrackerPersistence worker){
    //     this.storageWorker=worker;
    // }


    // public void handleLogin(String username, String password){
    //     if(!nameIsValid(username)){
    //         throw new IllegalArgumentException("invalid name");
    //     }

    //     System.out.println(profiles);
    //     Profile profile = profiles.stream()
    //                 .filter(p -> p.getUsername().equals(username))
    //                 .findAny()
    //                 .orElse(null);

    //     if (profile == null) {
    //         throw new IllegalArgumentException("User not found");
    //     } 
    //     else if (!password.equals(profile.getPassword())) {
    //         throw new IllegalArgumentException("Username and password does not match");
    //     }
    //     else {
    //         setCurrentProfile(profile);
    //         CurrentProfileInfo.setProfile(profile);
        // }
        

        // for(Profile p : profiles){
        //     if (p.compareTo(currentProfile)){
        //         found=true;
        //         setCurrentProfile(p);
        //         CurrentProfileInfo.setProfile(p);
        //     }
        // }

        // if(!found){
        //     setCurrentProfile(profile);
        //     CurrentProfileInfo.setProfile(profile);
        // }
        // System.out.println("hello" + currentProfile.getFirstName());
    // }
        

    public void handleNext(String name, int age){
        currentProfile.setAge(age);
        currentProfile.setFullName(name);        
    }
    

        // for(Profile p : profiles){
        //     if (p.compareTo(currentProfile)){
        //         found=true;
        //         setCurrentProfile(p);
        //         CurrentProfileInfo.setProfile(p);
        //     }
        // }

        // if(!found){
        //     setCurrentProfile(profile);
        //     CurrentProfileInfo.setProfile(profile);
        // }
        // System.out.println("hello" + currentProfile.getFirstName());
    

    }
    public void handleRegister(String name, int age){
        if(!nameIsValid(name)){
            throw new IllegalArgumentException("invalid name");
        }

        currentProfile.setAge(age);
        currentProfile.setFullName(name);

        
    }

    public void handleRegister(String username, String password) throws IllegalArgumentException {
        if (profileExists(username)) {
            throw new IllegalArgumentException("Profile with this username already exists");
        }

        currentProfile.setUsername(username);
        currentProfile.setPassword(password);

        saveProfile(currentProfile);
        CurrentProfileInfo.setProfile(currentProfile);

        
    }



    public static boolean nameIsValid(String name) {
        String regex = "^[A-ZÆØÅa-zæøåÉéÈèÜü]+([- ][A-ZÆØÅa-zæøåÉéÈèÜü]+)*$";

        return name.matches(regex);
        
    }


    public Profile getCurrentProfile(){
        return currentProfile;
    }


    public void cleanStorage(){
        try {
            storageWorker.clearFile();
        }
        catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error");
        }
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


    public static void main(String[] args){
        PlantTracker tracker = new PlantTracker();
        
        // tracker.saveProfile("Jessica Liu",21);
        // tracker.saveProfile("Emma Ruhcheva",20);
        // tracker.saveProfile("Pernille Kristensen",20);
        System.out.println(tracker.getProfiles().size());

        // Profile emma = new Profile("Blob Ruhcheva", 20);
        // tracker.setCurrentProfile(emma);

        tracker.changeProfileName("Per Kristensen");
        tracker.changeProfileAge(21);

        // Profile emma = new Profile("Blob Ruhcheva", 20);
        // tracker.setCurrentProfile(emma);

        tracker.changeProfileName("Per Kristensen");
        tracker.changeProfileAge(21);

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

}
