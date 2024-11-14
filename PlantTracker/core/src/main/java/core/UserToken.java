package core;


/**
 * The {@code UserToken} class provides a centralized way to manage the token of the user/profile currently logged in.
 * This token is stored as a static string, making it accessible globally within
 * the application. The class contains static methods to set and retrieve the token.
 *
 */
public final class UserToken {

    private static String token;

    /**
     * Sets the token of the profile currently logged in.
     *
     * @param token the user's token
     */
    public static void setToken(String token) {
        UserToken.token = token;
    }

    /**
     * Retrieves the token of the profile currently logged in.
     *
     * @return the user's token
     */
    public static String getToken() {
        return UserToken.token;
    }
}
