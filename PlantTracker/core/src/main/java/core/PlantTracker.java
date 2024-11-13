package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * The {@see core.PlantTracker} class manages a collection of profiles
 * {@see core.Profile}
 * for a plant tracking application. It allows adding, checking for,
 * and retrieving profiles, as well as clearing all stored profiles.
 */
public final class PlantTracker {

    private List<Profile> profiles;
    private Profile currentProfile;

    /**
     * Constructs a {@see core.PlantTracker} instance with an empty list of
     * profiles.
     */
    public PlantTracker() {
        profiles = new ArrayList<>();
    }

    /**
     * Clears all of the profiles from the tracker.
     */
    public void clearAllProfiles() {
        profiles.clear();
    }

    /**
     * Saves a profile {@see core.Profile} locally
     * in the PlantTracker {@see core.PlantTracker} instance.
     *
     * @param profile the profile {@see core.Profile} to be saved
     * @throws IllegalArgumentException if the profile already exists in the
     *                                  PlantTracker instance
     *                                  or if the provided profile is null
     */
    public void localSaveProfile(Profile profile) throws IllegalArgumentException {
        if (profileExists(profile)) {
            throw new IllegalArgumentException("Username not available");
        }
        if (profile == null) {
            throw new IllegalArgumentException("failure in profileDeserializer");
        }
        this.profiles.add(profile);
    }


    // /**
    //  * Sets the current profile {@see core.Profile} to
    //  * the given profile if it exists in the tracker {@see core.PlantTracker}.
    //  *
    //  * @param profile the profile to set as the current profile
    //  * @throws IllegalArgumentException if the profile does not exist in the tracker
    //  */
    // public void setCurrentProfile(Profile profile) {
    //     Profile cp = profiles.stream().filter(p -> p.nameIsEqual(profile)).findFirst().orElse(null);
    //     if (cp == null) {
    //         System.out.println("failed to set current profile.");
    //         throw new IllegalArgumentException("failed to set current profile.");
    //     }
    //     currentProfile = cp;
    // }


    // /**
    //  * Sets a profile {@see core.Profile} with the given token to
    //  * the current profile if it exists in the tracker {@see core.PlantTracker}.
    //  *
    //  * @param token of the profile we wish to set as the current profile
    //  * @throws IllegalArgumentException if the profile does not exist in the tracker
    //  */
    // public void setCurrentProfile(String token) {
    //     Profile cp = profiles.stream().filter(p -> p.getToken().equals(token)).findFirst().orElse(null);
    //     if (cp == null) {
    //         System.out.println("failed to set current profile.");
    //         throw new IllegalArgumentException("failed to set current profile.");
    //     }
    //     currentProfile = cp;
    // }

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
        Optional<Profile> matchingProfile = this.profiles.stream().filter(s -> s.compareTo(profile) == 0).findFirst();

        return matchingProfile.isPresent();
        // return this.profiles.stream().anyMatch(s -> s.compareTo(profile) == 0);
    }


    // /**
    //  * Checks if a given profile {@see core.Profile} with the same token exists in the PlantTracker
    //  * {@see core.PlantTracker}.
    //  *
    //  * @param token the token to check
    //  * @return true if the a profile with the token exists and false otherwise
    //  */
    // public boolean profileExists(String token) {
    //     return this.profiles.stream().anyMatch(s -> s.getToken().equals(token));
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

