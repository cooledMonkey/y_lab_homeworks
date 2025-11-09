package dto;

public class RegistrationRequest {
    private String username;
    private String password;

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public RegistrationRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
