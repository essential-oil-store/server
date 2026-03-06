package service.auth.register;

public class RegisterCommand {
    private String email;
    private String password;
    private String fullName;

    public RegisterCommand(String email, String password, String fullName) {
        this.email = email != null ? email.trim() : null;
        this.password = password;
        this.fullName = fullName != null ? fullName.trim() : null;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }
}
