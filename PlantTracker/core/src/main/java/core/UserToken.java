package core;

public final class UserToken {

    private static String token;

    public static void setToken(String token) {
        UserToken.token = token;
    }

    public static String getToken() {
        return UserToken.token;
    }
}