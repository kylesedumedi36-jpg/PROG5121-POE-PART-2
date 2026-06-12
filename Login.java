package com.mycompany.prog5121poep3;

/**
 *
 * @author @Gaopalelwe
 */
public class Login {

    private User registeredUser;

    public boolean checkUserName(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;

        boolean hasCapital = false, hasNumber = false, hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            else if (Character.isDigit(c)) hasNumber = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        return hasCapital && hasNumber && hasSpecial;
    }

    public boolean checkCellPhoneNumber(String number) {
        return number != null && number.matches("\\+27\\d{9}");
    }

    public String registerUser(String first, String last, String user, String pass, String cell) {
        if (checkUserName(user) && checkPasswordComplexity(pass) && checkCellPhoneNumber(cell)) {
            registeredUser = new User(first, last, user, pass, cell);
            return "Registration successful.";
        }
        return "Registration failed. Please check your details and try again.";
    }

    public boolean loginUser(String username, String password) {
        return registeredUser != null &&
               registeredUser.getUsername().equals(username) &&
               registeredUser.getPassword().equals(password);
    }

    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + registeredUser.getFirstName() + " " +
                   registeredUser.getLastName() + ". It is great to see you again.";
        }
        return "Username or password is incorrect.";
    }
}
