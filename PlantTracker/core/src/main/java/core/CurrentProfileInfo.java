package core;

public class CurrentProfileInfo {
    public static Profile profile;

    public static void setProfile(Profile profile) {
      CurrentProfileInfo.profile = profile;
    }

    public static Profile getProfile() {
      return profile;
    }
  
}
