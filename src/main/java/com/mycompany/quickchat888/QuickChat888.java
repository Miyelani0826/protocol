/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat888;

import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class QuickChat888 {

    // ------------------------------
    // REQUIRED ARRAYS
    // ------------------------------
    public static final List<String> sentMessages = new ArrayList<>();
    public static final List<String> storedMessages = new ArrayList<>();
    public static final List<String> disregardedMessages = new ArrayList<>();

    public static final List<Long> messageIDs = new ArrayList<>();
    public static final List<String> messageHashes = new ArrayList<>();

    private static int totalMessages = 0;
    private static final Random random = new Random();

    // ------------------------------
    // VALIDATION
    // ------------------------------
    public boolean checkMessageID(long messageID) {
        return String.valueOf(messageID).length() <= 10;
    }

    public boolean checkRecipientCell(String recipient) {
        return recipient != null && recipient.startsWith("+") && recipient.length() <= 12;
    }

    // ------------------------------
    // HASH GENERATION
    // ------------------------------
    public String createMessageHash(String message) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(message.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : digest) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString().substring(0, 10);
        } catch (NoSuchAlgorithmException e) {
            return "HASH_ERR";
        }
    }

    // ------------------------------
    // SEND / STORE / DISREGARD
    // ------------------------------
    public void SentMessage() {
        String recipient = JOptionPane.showInputDialog("Enter recipient (+2783…):");
        if (!checkRecipientCell(recipient)) {
            JOptionPane.showMessageDialog(null, "Invalid number!");
            return;
        }

        String message = JOptionPane.showInputDialog("Enter message (max 250 chars):");
        if (message == null || message.length() > 250) {
            JOptionPane.showMessageDialog(null, "Invalid message length.");
            return;
        }

        String[] options = {"Send", "Disregard", "Store"};
        int action = JOptionPane.showOptionDialog(null,
                "Choose an action",
                "Message Options",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);

        long messageID = 1000000000L + random.nextInt(899999999);
        if (!checkMessageID(messageID)) return;

        String hash = createMessageHash(message);

        messageIDs.add(messageID);
        messageHashes.add(hash);

        switch (action) {
            case 0 -> { // SEND
                totalMessages++;
                String fullMessage = """
                        Recipient: %s
                        Message: %s
                        Hash: %s
                        ID: %d
                        """.formatted(recipient, message, hash, messageID);

                sentMessages.add(fullMessage);
                JOptionPane.showMessageDialog(null, "Message sent!");
            }

            case 1 -> { // DISREGARD
                disregardedMessages.add(message);
                JOptionPane.showMessageDialog(null, "Message disregarded.");
            }

            case 2 -> { // STORE
                String json = """
                        {"Recipient":"%s","Message":"%s","Hash":"%s","ID":%d}
                        """.formatted(recipient, message, hash, messageID);
                storedMessages.add(json);
                JOptionPane.showMessageDialog(null, "Message stored.");
            }
        }
    }

    // PRINT SENT MESSAGES
    public void printMessages() {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No sent messages.");
            return;
        }
        StringBuilder sb = new StringBuilder("Sent Messages:\n\n");
        for (String msg : sentMessages) sb.append(msg).append("\n-----------\n");
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // ------------------------------
    // LONGEST MESSAGE
    // ------------------------------
    public void displayLongestMessage() {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages.");
            return;
        }

        String longest = sentMessages.get(0);

        for (String msg : sentMessages) {
            String text = msg.split("Message:")[1].split("Hash:")[0].trim();
            String longestText = longest.split("Message:")[1].split("Hash:")[0].trim();

            if (text.length() > longestText.length()) longest = msg;
        }

        JOptionPane.showMessageDialog(null, "Longest Message:\n" + longest);
    }

    // ------------------------------
    // SEARCH BY MESSAGE ID
    // ------------------------------
    public void searchByMessageID(long id) {
        for (String msg : sentMessages) {
            if (msg.contains("ID: " + id)) {
                JOptionPane.showMessageDialog(null, msg);
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Message ID not found.");
    }

    // ------------------------------
    // SEARCH BY RECIPIENT
    // ------------------------------
    public void searchByRecipient(String recipient) {
        StringBuilder sb = new StringBuilder();

        for (String msg : sentMessages)
            if (msg.contains("Recipient: " + recipient))
                sb.append(msg).append("\n---\n");

        for (String msg : storedMessages)
            if (msg.contains(recipient))
                sb.append(msg).append("\n---\n");

        JOptionPane.showMessageDialog(null,
                sb.length() == 0 ? "No messages found." : sb.toString());
    }

    // ------------------------------
    // DELETE BY HASH
    // ------------------------------
    public void deleteByHash(String hash) {
        for (String msg : sentMessages) {
            if (msg.contains("Hash: " + hash)) {
                sentMessages.remove(msg);
                JOptionPane.showMessageDialog(null, "Message deleted.");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Hash not found.");
    }

    // ------------------------------
    // REPORT
    // ------------------------------
    public void displayReport() {
        StringBuilder sb = new StringBuilder("MESSAGE REPORT:\n\n");

        for (String msg : sentMessages) {
            sb.append(msg).append("\n-----------------\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // ------------------------------
    // SAVE STORED MESSAGES TO FILE
    // ------------------------------
    public void storeMessage() {
        if (storedMessages.isEmpty()) return;

        StringBuilder json = new StringBuilder("[\n");
        for (String s : storedMessages) json.append(s).append(",\n");
        json.setLength(json.length() - 2);
        json.append("\n]");

        try (FileWriter fw = new FileWriter("stored_messages.json")) {
            fw.write(json.toString());
            JOptionPane.showMessageDialog(null, "JSON saved.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "File error.");
        }
    }

    public int returnTotalMessages() {
        return totalMessages;
    }
}

