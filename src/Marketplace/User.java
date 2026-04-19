package Marketplace;

public class User {
    private String username;
    private String password;
    private UserRole role;

    public User(String setUsername, String setPassword, UserRole setRole) {
        username = setUsername;
        password = setPassword;
        role = setRole;
    }
    public String getUsername() {
        return username;
    }
    public UserRole getRole() {
        return role;
    }
    public boolean checkPassword(String inputPassword) {
        return password.equals(inputPassword);
    }
    public String toFileFormat() {
        return username + "|" + password + "|" + role.name();
    }
}