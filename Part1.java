
package part1;

import java.util.Scanner;

/**
 * QuickChat POE Part 2
 * Author: Gaopalelwe Sedumedi
 * ST10337762
 */

public class Part1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Login loginSystem = new Login();

        System.out.println("WELCOME TO QUICKCHAT");

        System.out.print("Enter first name: ");
        String name = input.nextLine();

        System.out.print("Enter surname: ");
        String surname = input.nextLine();

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter phone number: ");
        String phone = input.nextLine();

        System.out.println(loginSystem.register(
                name, surname, username, password, phone));

        System.out.println("\nLogin");

        System.out.print("Username: ");
        String loginUsername = input.nextLine();

        System.out.print("Password: ");
        String loginPassword = input.nextLine();

        String loginResult = loginSystem.login(loginUsername, loginPassword);

        System.out.println(loginResult);

        if (loginResult.startsWith("Welcome")) {

            System.out.println("\nWelcome to QuickChat.");

            System.out.print("How many messages would you like to send? ");

            int totalMessages = Integer.parseInt(input.nextLine());

            int sentMessages = 0;

            while(true) {

                System.out.println("\n1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Quit");

                System.out.print("Choose option: ");

                int option = Integer.parseInt(input.nextLine());

                if(option == 1) {

                    for(int i = 0; i < totalMessages; i++) {

                        System.out.print("Enter recipient number: ");
                        String recipient = input.nextLine();

                        System.out.print("Enter message: ");
                        String text = input.nextLine();

                        Message message = new Message(i + 1, recipient, text);

                        if(message.checkRecipientCell()) {
                            System.out.println("Cell phone number successfully captured.");
                        } else {
                            System.out.println("Cell phone number incorrectly formatted.");
                            continue;
                        }

                        System.out.println(message.checkMessageLength());

                        System.out.println("\n1) Send");
                        System.out.println("2) Discard");
                        System.out.println("3) Store");

                        int sendOption = Integer.parseInt(input.nextLine());

                        System.out.println(message.sentMessage(sendOption));

                        if(sendOption == 1) {
                            sentMessages++;
                        }

                        System.out.println(message.printMessage());
                    }

                } else if(option == 2) {

                    System.out.println("Coming Soon.");

                } else if(option == 3) {

                    System.out.println("Total messages sent: " + sentMessages);
                    break;

                } else {

                    System.out.println("Invalid option.");
                }
            }
        }

        input.close();
    }
}
