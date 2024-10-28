package core;

public final class UserToken {

    public static String token;

    public static void setToken(String token) {
        UserToken.token = token;
    }
    
    public static String getToken() {
        return UserToken.token;
    }
}