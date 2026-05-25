/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prog5121;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class Message {

    private String messageID;
    private String recipient;
    private String message;
    private String messageHash;

    private static int totalMessages = 0;

    private static ArrayList<Message> sentMessages =
            new ArrayList<>();

    public Message(String recipient, String message) {

        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.message = message;
        this.messageHash = createMessageHash();
    }

    private String generateMessageID() {

        Random rand = new Random();

        long num =
                (long) (rand.nextDouble() * 10000000000L);

        return String.valueOf(num);
    }

    public boolean checkMessageID() {

        return messageID.length() <= 10;
    }

    public String checkRecipientCell() {

        if (recipient.matches("^\\+\\d{1,3}\\d{9,10}$")) {

            return "Cell phone number successfully captured.";

        } else {

            return "Cell phone number incorrectly formatted.";
        }
    }

    public String createMessageHash() {

        String[] words = message.split(" ");

        if (words.length == 0) {
            return "00:0:EMPTY";
        }

        String firstWord = words[0].toUpperCase();

        String lastWord =
                words[words.length - 1].toUpperCase();

        return "00:0:" + firstWord + lastWord;
    }

    public String validateMessageLength() {

        if (message.length() <= 250) {

            return "Message ready to send.";

        } else {

            int excess = message.length() - 250;

            return "Message exceeds 250 characters by "
                    + excess;
        }
    }

    public String sentMessage(int choice) {

        switch (choice) {

            case 1:

                sentMessages.add(this);
                totalMessages++;

                return "Message successfully sent.";

            case 2:

                return "Message discarded.";

            case 3:

                storeMessage();

                return "Message successfully stored.";

            default:

                return "Invalid option.";
        }
    }

    public void storeMessage() {

        JSONArray jsonArray = new JSONArray();

        JSONObject obj = new JSONObject();

        obj.put("MessageID", messageID);
        obj.put("Hash", messageHash);
        obj.put("Recipient", recipient);
        obj.put("Message", message);

        jsonArray.add(obj);

        try (FileWriter file =
                     new FileWriter("messages.json", true)) {

            file.write(jsonArray.toJSONString());
            file.write(System.lineSeparator());

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public static String printMessages() {

        StringBuilder sb = new StringBuilder();

        for (Message m : sentMessages) {

            sb.append("Message ID: ")
                    .append(m.messageID)
                    .append("\n");

            sb.append("Hash: ")
                    .append(m.messageHash)
                    .append("\n");

            sb.append("Recipient: ")
                    .append(m.recipient)
                    .append("\n");

            sb.append("Message: ")
                    .append(m.message)
                    .append("\n\n");
        }

        return sb.toString();
    }

    public static int returnTotalMessages() {

        return totalMessages;
    }
}
