package com.mycompany.prog5121poep3;

/**
 *
 * @author @Gaopalelwe
 */
public class Message {

    private String recipient;
    private String messageText;
    private String messageID;

    public Message(String recipient, String messageText) {
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageID = generateMessageID();
    }

    private String generateMessageID() {
        return String.valueOf((int)(Math.random() * 1000000000));
    }

    public boolean checkRecipientCell() {
        return recipient.matches("\\+27\\d{9}");
    }

    public boolean checkMessageLength() {
        return messageText.length() <= 250;
    }

    public String sendMessage() {
        return (checkRecipientCell() && checkMessageLength())
                ? "Message sent successfully."
                : "Message could not be sent.";
    }
}
