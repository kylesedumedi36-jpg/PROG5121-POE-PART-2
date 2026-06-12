package com.mycompany.prog5121poep3;

import java.util.Scanner;

/**
 *
 * @author @Gaopalelwe
 */
public class MainApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login login = new Login();

        System.out.println("=== User Registration ===");

        System.out.print("First Name: ");
        String first = input.nextLine();

        System.out.print("Surname: ");
        String last = input.nextLine();

        System.out.print("Username: ");
        String user = input.nextLine();

        System.out.print("Password: ");
        String pass = input.nextLine();

        System.out.print("Cell Number (+27xxxxxxxxx): ");
        String phone = input.nextLine();

        System.out.println(login.registerUser(first, last, user, pass, phone));

        System.out.println("\n=== Login ===");

        System.out.print("Username: ");
        String u = input.nextLine();

        System.out.print("Password: ");
        String p = input.nextLine();

        System.out.println(login.returnLoginStatus(u, p));
    }
}
