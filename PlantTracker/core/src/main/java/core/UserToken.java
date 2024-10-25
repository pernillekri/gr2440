package core;

public record UserToken(String token) {
  
    public String getToken() {
        return token;
    }
}