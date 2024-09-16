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
        Path filePath = Path.of("PlantTrackerStorage/data.csv");
        storageWorker = new CSVPlantTrackerStorage(filePath);
        
        try{
        profiles = storageWorker.loadAllProfiles();
        }
        catch (IOException e){
            e.getStackTrace();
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
        storageWorker.changeProfile(currentProfile, name);
        //change name in Profile.java
    }

    public void changeProfileAge(Integer age){
        storageWorker.changeProfile(currentProfile, age);
        //TODO
        //change age in Profile object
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