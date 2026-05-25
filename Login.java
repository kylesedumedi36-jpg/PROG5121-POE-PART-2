
package part1;

public class Login {

    private User currentUser;

    public String register(String firstName, String lastName,
            String username, String password, String phone) {

        currentUser = new User(firstName, lastName, username, password, phone);

        return "Registration successful.";
    }

    public String login(String username, String password) {

        if (currentUser != null
                && currentUser.getUsername().equals(username)
                && currentUser.getPassword().equals(password)) {

            return "Welcome " + currentUser.getFirstName()
                    + " " + currentUser.getLastName()
                    + ", it is great to see you again.";
        }

        return "Username or password incorrect, please try again.";
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
