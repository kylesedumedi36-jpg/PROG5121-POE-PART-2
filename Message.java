
package part1;

import java.util.Random;

public class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;

    public Message(int messageNumber, String recipient, String message) {

        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;

        Random random = new Random();
        long number = 1000000000L + (long)(random.nextDouble() * 9000000000L);

        messageID = String.valueOf(number);
    }

    public boolean checkRecipientCell() {
        return recipient.startsWith("+27") && recipient.length() <= 12;
    }

    public String checkMessageLength() {

        if (message.length() <= 250) {
            return "Message ready to send.";
        }

        int extra = message.length() - 250;

        return "Message exceeds 250 characters by "
                + extra + "; please reduce the size.";
    }

    public String createMessageHash() {

        String[] words = message.split(" ");

        return messageID.substring(0, 2)
                + ":" + messageNumber
                + ":" + words[0].toUpperCase()
                + words[words.length - 1].toUpperCase();
    }

    public String sentMessage(int option) {

        switch(option) {

            case 1:
                return "Message successfully sent.";

            case 2:
                return "Press 0 to delete the message.";

            case 3:
                return "Message successfully stored.";

            default:
                return "Invalid option.";
        }
    }

    public String printMessage() {

        return "Message ID: " + messageID
                + "\nMessage Hash: " + createMessageHash()
                + "\nRecipient: " + recipient
                + "\nMessage: " + message;
    }
}
