/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration;

/**
 *
 * @author Phumelele
 */

public class Message {

    public String recipient;
    public String messageID;
    public String message;
    public String status;
    public int choice;
    public int messageLength;
    public String messageHash;
    public int messagesSent;
    public String firstWord;
    public String lastWord;
    public String storedMessage;
    public String jsonFileName;
    public String sentMessage;

    public String[] sentMessages = new String[100];
    public int messageCount = 0;

    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    public String checkRecipientCell() {

        if (recipient != null &&
                recipient.length() == 12 &&
                recipient.startsWith("+27")) {

            return "Cellphone number successfully captured.";

        } else {
            return "Cellphone number is incorrectly formatted.";
        }
    }

    public String createMessageHash() {

        String[] words = message.split(" ");

        firstWord = words[0].toUpperCase();
        lastWord = words[words.length - 1].toUpperCase();

        messageHash = messageID.substring(0, 2)
                + ":" + messagesSent
                + ":" + firstWord + lastWord;

        return messageHash;
    }

    public String sentMessage() {

        status = "Message successfully sent.";
        sentMessage = message;

        return status;
    }

    public void addMessage() {

        String details =
                "Message ID: " + messageID +
                "\nMessage Hash: " + messageHash +
                "\nRecipient: " + recipient +
                "\nMessage: " + message +
                "\nStatus: " + status + "\n";

        sentMessages[messageCount] = details;
        messageCount++;
    }

    public String printMessages() {

        String allMessages = "";

        for (int i = 0; i < messageCount; i++) {
            allMessages += sentMessages[i] + "\n";
        }

        return allMessages;
    }

    public int returnTotalMessage() {
        return messageCount;
    }
}