package core;

/**
 * The {@see CurrentProfileInfo} class holds the current profile {@see core.Profile} information.
 * It provides static methods to set and retrieve the current user's profile.
 */
public class CurrentProfileInfo {
    public static Profile profile;

    public static void setProfile(Profile profile) {
        CurrentProfileInfo.profile = profile;
    }

    public static Profile getProfile() {
        return profile;
    }
  
}
