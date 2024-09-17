package core;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import core.PlantTrackerStorage.CSVPlantTrackerStorage;

public class PlantTracker {
    
    private CSVPlantTrackerStorage storageWorker;
    private List<Profile> profiles = new ArrayList<>();
    private Profile currentProfile;

    
    public PlantTracker(){
        storageWorker = new CSVPlantTrackerStorage();
        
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

    public void changeProfileAge(Integer age){
        //TODO
        //change age in Profile object
        try {
            //change name in Profile.java
            storageWorker.changeProfile(currentProfile, age);
        } catch (Exception e) {
            e.getStackTrace();
            System.out.println("failed to change profile age");
        }
        
    }

    public void profileNameExists(){
        
    }

    public List<Profile> getProfiles(){
        return profiles;
    }

    public static void main(String[] args){
        PlantTracker tracker = new PlantTracker();
        
        tracker.saveProfile("Jessica Liu",21);
        System.out.println(tracker.getProfiles().size());
    }

}