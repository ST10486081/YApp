package com.mycompany.yapp;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.regex.Pattern;

/**
 * Handles text boundary logic metrics, mathematical random calculations, tracking hashes tracking formula templates,
 * and physical database persistence structures through flat JSON files.
 */
public class MessageService {
    private final Random random = new Random();
    private int generatedMessagesCounter = 0;
    private final String storageTargetFile = "messages.json";

    public boolean checkMessageID(String messageID) {
        if (messageID == null) return false;
        return messageID.length() <= 10 && messageID.matches("\\d+");
    }

    /**
     * Validates recipient cell using matching rules derived from Part 1 authentication logic.
     */
    public String checkRecipientCell(String cellNumber) {
        if (cellNumber == null) return "Format rejection: Empty reference state.";
        String cleaned = cellNumber.replace(" ", "");
        if (Pattern.matches("^\\+27\\d{9}$", cleaned)) {
            return "cellphone number successfully captured.";
        }
        return "Cellphone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    public String validateMessageLength(String text) {
        if (text == null) return "Failure: Message content is null.";
        if (text.length() <= 250) {
            return "Success, Message ready to send.";
        }
        return "Failure: Message exceeds 250 characters by " + (text.length() - 250) + "; please reduce the size.";
    }

    /**
     * String manipulation algorithm creating an uppercase string hash.
     * Formula layout tracking: First two letters of ID + ":" + Incrementing Loop Index + ":" + String tokens
     */
    public String createMessageHash(String msgId, int msgNumber, String text) {
        if (msgId == null || text == null || msgId.length() < 2 || text.trim().isEmpty()) {
            return "00:0:UNKNOWN";
        }
        
        String prefix = msgId.substring(0, 2);
        String cleaned = text.trim().replaceAll("\\s+", " ");
        
        String firstWord;
        String lastWord;
        int spacePosition = cleaned.indexOf(" ");
        
        if (spacePosition == -1) {
            firstWord = cleaned;
            lastWord = cleaned;
        } else {
            firstWord = cleaned.substring(0, spacePosition);
            lastWord = cleaned.substring(cleaned.lastIndexOf(" ") + 1);
        }
        
        firstWord = firstWord.replaceAll("[^a-zA-Z0-9]", "");
        lastWord = lastWord.replaceAll("[^a-zA-Z0-9]", "");
        
        return (prefix + ":" + msgNumber + ":" + firstWord + lastWord).toUpperCase();
    }

    public String sendMessage(int selection) {
        switch (selection) {
            case 1:
                generatedMessagesCounter++;
                return "message successfully sent.";
            case 2:
                generatedMessagesCounter++;
                return "Message successfully stored.";
            case 0:
                return "Press 0 to delete the message.";
            default:
                return "Invalid transmission option selected.";
        }
    }

    public String printMessages(String id, String hash, String recipient, String text) {
        return String.format("Message ID: %s | Message Hash: %s | Recipient: %s | Message: %s", id, hash, recipient, text);
    }

    public int returnTotalMessages() {
        return this.generatedMessagesCounter;
    }

    public String generateRandomID() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            builder.append(random.nextInt(10));
        }
        return builder.toString();
    }

    /**
     * Reference Attribution: Standard structured JSON serialization written via Java IO streaming channels.
     * Appends formatted blocks to target storage destination file.
     */
    public void storeMessage(String id, String hash, String recipient, String text, String status) {
        String cleanPayload = (text != null) ? text.replace("\"", "\\\"") : "";
        
        String jsonStructure = "{\n" +
                "  \"messageId\": \"" + id + "\",\n" +
                "  \"messageHash\": \"" + hash + "\",\n" +
                "  \"recipient\": \"" + recipient + "\",\n" +
                "  \"messageContent\": \"" + cleanPayload + "\",\n" +
                "  \"status\": \"" + status + "\"\n" +
                "}\n";

        try (FileWriter fileWriter = new FileWriter(storageTargetFile, true);
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {
            
            bufferedWriter.write(jsonStructure);
            bufferedWriter.write("---");
            bufferedWriter.newLine();
            
            System.out.println("\n-> [SYSTEM LOG]: Object committed to " + storageTargetFile);
        } catch (IOException ioException) {
            System.out.println("\n-> [CRITICAL RUNTIME FILE ERROR]: " + ioException.getMessage());
        }
    }
}