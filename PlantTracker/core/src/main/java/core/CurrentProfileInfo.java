package core;

/**
 * The {@see CurrentProfileInfo} class holds the current profile {@see core.Profile} information.
 * It provides static methods to set and retrieve the current user's profile.
 */
public final class CurrentProfileInfo {
    private static Profile profile;

    private CurrentProfileInfo() {
        throw new UnsupportedOperationException("CurrentProfileInfo is a utility class");
    }

    /**
     *Sets the profile that is currently logged in.
     *
     * @param profile the profile intended that is currently attempting to log in
     */
    public static void setProfile(Profile profile) {
        CurrentProfileInfo.profile = profile;
    }

    /**
     *Returns the profile that is currently logged in.
     *
     *@return profile that is currently logged in.
     */
    public static Profile getProfile() {
        return profile;
    }
}
