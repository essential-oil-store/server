package service.auth.login;

public class LoginCommand {
    private String email;
    private String password;

    public LoginCommand(String email, String password) {
        this.email = email != null ? email.trim() : null;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}