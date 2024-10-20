public class profileService {
  
  private PlantTrackerPersistence persistence;

  public ProfileService(PlantTrackerPersistence persistence){
    this.persistence = persistence;
  }

  public Profile getProfileByToken(String token) throws IOException{
      List<Profile> allProfiles = persistence.loadAllProfiles();
      return allProfiles.stream()
                .filter(profile -> profile.getToken().equals(token))
                .findFirst()
                .orElse(null);
  }

  // public boolean createProfile(Profile profile) throws IOException {
  //     List<Profile> allProfiles = persistence.loadAllProfiles();
  //     allProfiles.add(profile);
  //     persistence.saveAllProfiles(allProfiles);
  //     return true;
  //   }

  //Methods to add:

  //public boolean addProfile(Profile profile)
  //Register a new profile

  //public Optional<String> login(String username, String password)
  //Log in using username and password
}
