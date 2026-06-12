package com.mycompany.prog5121poep3;

/**
 *
 * @author @Gaopalelwe
 */
public class User {
    private String firstName, lastName, username, password, phone;

    public User(String f, String l, String u, String p, String ph) {
        firstName = f;
        lastName = l;
        username = u;
        password = p;
        phone = ph;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }
}
