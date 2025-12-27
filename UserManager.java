package tracknsave_copy;

import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserManager {
    private HashMap<String, User> users;

    public UserManager() {
        users = new HashMap<>();
    }

    public User loginUser(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public User registerUser(String username, String password, String phoneNumber, String email) {
        StringBuilder errorMessage = new StringBuilder();

        if (users.containsKey(username)) {
            errorMessage.append("Username already exists. Please choose a different username.\n");
        }
        
        if (!isValidEmail(email)) {
            errorMessage.append("Invalid email format.\n");
        }
        if (!isValidPhoneNumber(phoneNumber)) {
            errorMessage.append("Invalid phone number format.\n");
        }
        if (!isValidPassword(password)) {
            errorMessage.append("Invalid password format. Password must be at least 8 characters long and contain at least one digit, one uppercase letter, and one special character.\n");
        }

        // Check if there were any errors
        if (errorMessage.length() > 0) {
            System.out.println(errorMessage.toString());
            return null;
        }

        // If all validations pass, register the user
        User newUser = new User(username, password);
        users.put(username, newUser);
        return newUser;
    }


    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        String phoneRegex = "^[6-9][0-9]{9}$";
        Pattern pattern = Pattern.compile(phoneRegex);
        Matcher matcher = pattern.matcher(phoneNumber);
        return matcher.matches();
    }


    private boolean isValidPassword(String password) {
        return password.length() >= 8 && 
               password.matches(".*\\d.*") && 
               password.matches(".*[A-Z].*") && 
               password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");
    }
}
