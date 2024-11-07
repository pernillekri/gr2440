package json;

import java.io.IOException;
import java.util.ArrayList;

import core.Plant;
import core.PlantTracker;
import core.Profile;

/**
 * Interface for persistence operations related to profiles {@link core.Profile}
 * and plants {@link core.Plant}.
 *
 * <p>
 * This interface defines the methods for saving, loading, and modifying user
 * profiles
 * and their associated plants in a persistent storage. Implementations of this
 * interface
 * can handle different storage mechanisms, such as local file storage or remote
 * services.
 * </p>
 */
public interface PlantTrackerPersistence {

  /**
   * Saves a user profile to persistent storage.
   *
   * @param profile The {@link Profile} object to be saved.
   * @return true if the profile was saved successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the save operation.
   */
  boolean saveProfile(Profile profile) throws IOException;

  /**
   * Loads all user profiles from persistent storage.
   *
   * @return A list of {@link Profile} objects containing all saved profiles.
   * @throws IOException if an I/O error occurs during the load operation.
   */
  ArrayList<Profile> loadAllProfiles() throws IOException;

  /**
   * Loads a user profile based on the provided username and password.
   *
   * @param username The username of the profile to load.
   * @param password The password of the profile to load.
   * @return The {@link Profile} object corresponding to the username and
   *         password.
   * @throws IOException if an I/O error occurs during the load operation.
   */
  Profile loadProfile(String username, String password) throws IOException;

  /**
   * Checks if a profile exists in the file for the PlantTracker based on a username.
   *
   * @param username The username of the profile to check if exists
   * @return The {@link Profile} object corresponding to the username and
   *         password.
   * @throws IOException if an I/O error occurs during the load operation.
   */
  boolean profileExists(String username) throws IOException;

  /**
   * Loads a user profile based on the provided token.
   *
   * @param token The token of the profile to load.
   * @return The {@link Profile} object corresponding to the provided token.
   * @throws IOException if an I/O error occurs during the load operation.
   */
  Profile loadProfile(String token) throws IOException;

  /**
   * Changes the name of a user profile.
   *
   * @param profile The {@link Profile} object to modify.
   * @param newName The new name to set for the profile.
   * @return true if the profile name was changed successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the change operation.
   */
  boolean changeProfileName(Profile profile, String newName) throws IOException;

  /**
   * Changes the age of a user profile.
   *
   * @param profile The {@link Profile} object to modify.
   * @param newAge  The new age to set for the profile.
   * @return true if the profile age was changed successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the change operation.
   */
  boolean changeProfileAge(Profile profile, int newAge) throws IOException;

  /**
   * Changes the username of a user profile.
   *
   * @param profile The {@link Profile} object to modify.
   * @param newUsername  The new username to set for the profile.
   * @return true if the profile age was changed successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the change operation.
   */
  boolean changeProfileUsername(Profile profile, String newUsername) throws IOException;

   /**
   * Changes the password of a user profile.
   *
   * @param profile The {@link Profile} object to modify.
   * @param newPassword  The new password to set for the profile.
   * @return true if the profile age was changed successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the change operation.
   */
  boolean changeProfilePassword(Profile profile, String newPassword) throws IOException;


  /**
   * Saves a plant to a specified user profile.
   *
   * @param plant        The {@link Plant} object to save.
   * @param profileToken The token of the profile to which the plant will be
   *                     added.
   * @return true if the plant was saved successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the save operation.
   */
  boolean savePlantToProfile(Plant plant, String profileToken) throws IOException;

  /**
   * Changes the name of a plant associated with a user profile.
   *
   * @param profile The {@link Profile} object containing the plant.
   * @param plant   The {@link Plant} object to modify.
   * @param newName The new name to set for the plant.
   * @return true if the plant name was changed successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the change operation.
   */
  boolean changePlantName(Profile profile, Plant plant, String newName) throws IOException;

  /**
   * Changes the age of a plant associated with a user profile.
   *
   * @param profile The {@link Profile} object containing the plant.
   * @param plant   The {@link Plant} object to modify.
   * @param newAge  The new age to set for the plant.
   * @return true if the plant age was changed successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the change operation.
   */
  boolean changePlantAge(Profile profile, Plant plant, int newAge) throws IOException;

  /**
   * Deletes a plant from a specified user profile.
   *
   * @param profile The {@link Profile} object containing the plant.
   * @param plant   The {@link Plant} object to be deleted.
   * @return true if the plant was deleted successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the deletion operation.
   */
  boolean deletePlantFromProfile(Profile profile, Plant plant) throws IOException;

  /**
   * Removes a specified watering day from a plant in a user profile.
   *
   * @param profile The {@link Profile} object containing the plant.
   * @param plant   The {@link Plant} object from which the watering day will be
   *                removed.
   * @param day     The day to be removed from the plant's watering schedule.
   * @return true if the day was removed successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the removal operation.
   */
  boolean removeDayFromPlant(Profile profile, Plant plant, String day) throws IOException;

  /**
   * Adds a specified watering day to a plant in a user profile.
   *
   * @param profile The {@link Profile} object containing the plant.
   * @param plant   The {@link Plant} object to which the watering day will be
   *                added.
   * @param day     The day to be added to the plant's watering schedule.
   * @return true if the day was added successfully, false otherwise.
   * @throws IOException if an I/O error occurs during the addition operation.
   */
  boolean addDayToPlant(Profile profile, Plant plant, String day) throws IOException;

  /**
   * Loads a {@link core.Plant} based on its token, and the {@link core.Profile} token to which it belongs.
   *
   * @param plantToken The token of the plant to load.
   * @param profileToken The token of the profile to load from.
   * @return The {@link Plant} object corresponding to the provided token.
   * @throws IOException if an I/O error occurs during the load operation.
   */
  Plant loadPlant(String profileToken, String plantToken) throws IOException;

  /**
   * Loads a PlantTracker object {@see core.PlantTracker} if there are profiles
   * existing in the users computer or a new empty one PlantTracker object if there are none.
   *
   * @return a PlantTracker {@see core.PlantTracker}
   */
  PlantTracker loadTracker() throws IOException;
}
