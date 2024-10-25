package core;

public final class UserToken {

    public static String token;

    public void setToken(String token) {
        UserToken.token = token;
    }
    
    public String getToken() {
        return UserToken.token;
    }
}