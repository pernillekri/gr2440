package core;


import java.util.ArrayList;
import java.util.List;

public class PlantTracker {
    
    private List<Profile> profiles;
    private Profile currentProfile;

    
    public PlantTracker(){
        profiles = new ArrayList<>();
    }

    public void clearAllProfiles(){
        profiles.clear();
    }

    public void localSaveProfile(Profile profile) throws IllegalArgumentException {
        if (profileExists(profile)) {
            throw new IllegalArgumentException("Username not available");
        }
        if (profile == null) {
            throw new IllegalArgumentException("feil med profileDeserializer");
        }
        
        this.profiles.add(profile);
        System.out.println("profile saved locally");
    }


    public void changeUsername(String username){
        
    }


    public boolean profileExists(Profile profile){
        return this.profiles.stream().anyMatch(s -> s.compareTo(profile) == 0);
    }

    public void setCurrentProfile(Profile profile){
        Profile cP = profiles.stream().filter(p -> p.nameIsEqual(profile)).findFirst().orElse(null);
        if(cP==null){
            System.out.println("failed to set current profile.");
        }
        currentProfile=cP;
    }

    public Profile getCurrentProfile(){
        return currentProfile;
    }



    // public boolean profileExists(String username){
    //     return this.profiles.stream().anyMatch(s -> s.getUsername().equals(username));
    // }
   


    public ArrayList<Profile> getProfiles(){
        return new ArrayList<>(profiles);
    }


    // public static boolean nameIsValid(String name) {
    //     String regex = "^[A-ZÆØÅa-zæøåÉéÈèÜü]+([- ][A-ZÆØÅa-zæøåÉéÈèÜü]+)*$";

    //     return name.matches(regex);
        
    // }

    // public void cleanStorage(){
    //     try {
    //         storageWorker.clearFile();
    //     }
    //     catch (Exception e) {
    //         e.printStackTrace();
    //         System.out.println("Error");
    //     }
    // }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PlantTracker{");
        sb.append(", profiles=").append(profiles);
        sb.append('}');
        return sb.toString();
    }


    // public static void main(String[] args){
    //     PlantTracker tracker = new PlantTracker();
        
    //     // tracker.saveProfile("Jessica Liu",21);
    //     // tracker.saveProfile("Emma Ruhcheva",20);
    //     // tracker.saveProfile("Pernille Kristensen",20);
    //     System.out.println(tracker.getProfiles().size());

    //     // Profile emma = new Profile("Blob Ruhcheva", 20);
    //     // tracker.setCurrentProfile(emma);

    //     tracker.changeProfileName("Per Kristensen");
    //     tracker.changeProfileAge(21);

    //     // Profile emma = new Profile("Blob Ruhcheva", 20);
    //     // tracker.setCurrentProfile(emma);

    //     tracker.changeProfileName("Per Kristensen");
    //     tracker.changeProfileAge(21);

    //     try {
    //         System.out.println(tracker.storageWorker.loadAllProfiles());
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //         System.out.println("Error");
    //     }
       
    //     // /METHOD CREATED FOR TESTING!!
    //     // try {
    //     //     tracker.storageWorker.clearFile();
    //     // } catch (Exception e) {
    //     //     e.printStackTrace();
    //     //     System.out.println("Error");
    //     // }
    // }

}

