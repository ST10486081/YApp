package com.mycompany.yapp; 

import java.util.ArrayList; 
import java.util.List; 
import java.util.Scanner; 

/** * Coordinates user interactions, application menus, and processing loops. 
 */ 
public class YApp { 
    private static final Scanner scanner = new Scanner(System.in); 
    private static final Login loginSystem = new Login(); 

    // Parallel Arrays declaration 
    private static String[] sendMessagesArray = new String[10]; 
    private static String[] deletedMessagesArray = new String[10]; 
    private static String[] storedMessagesArray = new String[10]; 
    private static String[] messageHashArray = new String[10]; 
    private static String[] messageIdArray = new String[10]; 
    private static int arrayCount = 0; 
     
    public static void main(String[] args) { 
        boolean running = true; 
     
        System.out.println("================================="); 
        System.out.println("    WELCOME TO YAPP APPLICATION   "); 
        System.out.println("================================="); 
     
        while (running) { 
            displayMenu(); 
            String choice = scanner.nextLine().trim(); 
     
            switch (choice) { 
                case "1": 
                    handleRegistration(); 
                    break; 
                case "2": 
                    handleLogin(); 
                    break; 
                case "3": 
                    System.out.println("\nExiting application. Goodbye!"); 
                    running = false; 
                    break; 
                case "4": 
                    handleStoredMessagesMenu(); 
                    break; 
                default: 
                    System.out.println("\n[ERROR] Invalid option. Enter a choice between 1 and 4."); 
            } 
        } 
    } 
     
    private static void displayMenu() { 
        System.out.println("\n--- MAIN MENU ---"); 
        System.out.println("1. Register"); 
        System.out.println("2. Login"); 
        System.out.println("3. Quit"); 
        System.out.println("4. Stored Messages Management"); 
        System.out.print("Choose an option (1-4): "); 
    } 
     
    private static void handleRegistration() { 
        System.out.println("\n--- REGISTRATION ---"); 
        System.out.print("Enter Username (max 5 chars, must have '_'): "); 
        String username = scanner.nextLine(); 
        System.out.print("Enter Password: "); 
        String password = scanner.nextLine(); 
        System.out.print("Enter Cellphone Number: "); 
        String cellphone = scanner.nextLine(); 
     
        System.out.println(loginSystem.registerUser(username, password, cellphone)); 
    } 
     
    private static void handleLogin() { 
        System.out.println("\n--- LOGIN ---"); 
        System.out.print("Enter Username: "); 
        String username = scanner.nextLine(); 
        System.out.print("Enter Password: "); 
        String password = scanner.nextLine(); 
     
        if (loginSystem.loginUser(username, password)) { 
            System.out.println("\n[SUCCESS] Login successful! Welcome " + username + "."); 
            handleMessageCapture(); 
        } else { 
            System.out.println("\n[ERROR] Invalid credentials entry mapping."); 
        } 
    } 
     
    private static void handleMessageCapture() { 
        System.out.print("\nHow many messages would you like to enter? "); 
        int count; 
        try { 
            count = Integer.parseInt(scanner.nextLine().trim()); 
        } catch (NumberFormatException e) { 
            System.out.println("[ERROR] Invalid numeric structure parsing format."); 
            return; 
        } 
     
        List<Message> batchList = new ArrayList<>(); 
     
        for (int i = 1; i <= count; i++) { 
            System.out.println("\n--- Entering Details for Message #" + i + " ---"); 
            System.out.print("Enter Recipient Cellphone: "); 
            String recipient = scanner.nextLine(); 
            System.out.print("Enter Message Content: "); 
            String content = scanner.nextLine(); 
            System.out.print("Enter Status Flag (Sent / Stored / Delete): "); 
            String flag = scanner.nextLine(); 
     
            // Message ID generation: stripping non-numeric text, keeping numeric blocks via substring 
            String cleanDigits = recipient.replaceAll("[^0-9]", ""); 
            String messageId = cleanDigits.length() > 9 ? "0" + cleanDigits.substring(2) : cleanDigits; 
     
            // Message Hash generation using string manipulation and loop counters 
            String messageHash = content.length() > 3  
                ? content.substring(0, 3).toUpperCase() + "_" + i  
                : content.toUpperCase() + "_" + i; 
     
            System.out.println("\n>>> MESSAGE DETAILS REGISTERED <<<"); 
            System.out.println("ID/Number : " + i); 
            System.out.println("MessageID : " + messageId); 
            System.out.println("Recipient : " + recipient); 
            System.out.println("Content   : " + content); 
            System.out.println("Hash      : " + messageHash); 
     
            Message msg = new Message(i, messageId, recipient, content, messageHash, flag); 
            batchList.add(msg); 
            populateParallelArrays(msg); 
        } 
        loginSystem.saveMessagesToJson(batchList); 
    } 
     
    private static void populateParallelArrays(Message msg) { 
        if (arrayCount >= sendMessagesArray.length) { 
            expandArrays(); 
        } 
         
        messageHashArray[arrayCount] = msg.getMessageHash(); 
        messageIdArray[arrayCount] = msg.getMessageId(); 
     
        if ("Sent".equalsIgnoreCase(msg.getFlag())) { 
            sendMessagesArray[arrayCount] = msg.getContent(); 
        } else if ("Delete".equalsIgnoreCase(msg.getFlag())) { 
            deletedMessagesArray[arrayCount] = msg.getContent(); 
        } else if ("Stored".equalsIgnoreCase(msg.getFlag())) { 
            storedMessagesArray[arrayCount] = msg.getContent(); 
        } 
        arrayCount++; 
    } 
     
    private static void expandArrays() { 
        int newSize = sendMessagesArray.length * 2; 
        String[] tempSend = new String[newSize]; 
        String[] tempDel = new String[newSize]; 
        String[] tempStore = new String[newSize]; 
        String[] tempHash = new String[newSize]; 
        String[] tempId = new String[newSize]; 
     
        System.arraycopy(sendMessagesArray, 0, tempSend, 0, sendMessagesArray.length); 
        System.arraycopy(deletedMessagesArray, 0, tempDel, 0, deletedMessagesArray.length); 
        System.arraycopy(storedMessagesArray, 0, tempStore, 0, storedMessagesArray.length); 
        System.arraycopy(messageHashArray, 0, tempHash, 0, messageHashArray.length); 
        System.arraycopy(messageIdArray, 0, tempId, 0, messageIdArray.length); 
     
        sendMessagesArray = tempSend; 
        deletedMessagesArray = tempDel; 
        storedMessagesArray = tempStore; 
        messageHashArray = tempHash; 
        messageIdArray = tempId; 
    } 
     
    private static void handleStoredMessagesMenu() { 
        // Hydrate configuration structure from saved JSON output values 
        List<Message> loaded = loginSystem.readMessagesFromJson(); 
        arrayCount = 0; 
        for (Message m : loaded) { 
            populateParallelArrays(m); 
        } 
     
        System.out.println("\n=== STORED MESSAGES MANAGEMENT MENU ==="); 
        System.out.println("a.) Display sender and recipient of all stored messages"); 
        System.out.println("b.) Display the longest stored message"); 
        System.out.println("c.) Search for a message ID"); 
        System.out.println("d.) Search for all messages for a particular recipient"); 
        System.out.println("e.) Delete a message using the message hash"); 
        System.out.println("f.) Display a report listing full details"); 
        System.out.print("Select operational sub-metric (a-f): "); 
        String subChoice = scanner.nextLine().trim().toLowerCase(); 
     
        switch (subChoice) { 
            case "a": 
                System.out.println("\n--- Stored Message Directories ---"); 
                for (Message m : loaded) { 
                    System.out.println("System User -> Recipient: " + m.getRecipient()); 
                } 
                break; 
            case "b": 
                String longest = ""; 
                for (Message m : loaded) { 
                    if (m.getContent().length() > longest.length()) { 
                        longest = m.getContent(); 
                    } 
                } 
                System.out.println("\nLongest Stored Message: \"" + longest + "\""); 
                break; 
            case "c": 
                System.out.print("Enter Target Message ID: "); 
                String searchId = scanner.nextLine().trim(); 
                boolean foundId = false; 
                for (Message m : loaded) { 
                    if (m.getMessageId().equals(searchId)) { 
                        System.out.println("Recipient: " + m.getRecipient() + " | Message: " + m.getContent()); 
                        foundId = true; 
                    } 
                } 
                if (!foundId) System.out.println("No records found containing that Message ID."); 
                break; 
            case "d": 
                System.out.print("Enter Recipient Cellphone Reference: "); 
                String targetRecipient = scanner.nextLine().trim(); 
                for (Message m : loaded) { 
                    if (m.getRecipient().equalsIgnoreCase(targetRecipient)) { 
                        System.out.println("- " + m.getContent()); 
                    } 
                } 
                break; 
            case "e": 
                System.out.print("Enter Message Hash to Purge: "); 
                String targetHash = scanner.nextLine().trim(); 
                boolean removed = false; 
                for (int i = 0; i < arrayCount; i++) { 
                    if (messageHashArray[i] != null && messageHashArray[i].equalsIgnoreCase(targetHash)) { 
                        System.out.println("\"" + (storedMessagesArray[i] != null ? storedMessagesArray[i] : sendMessagesArray[i]) + "\" successfully deleted."); 
                        messageHashArray[i] = null; 
                        messageIdArray[i] = null; 
                        storedMessagesArray[i] = null; 
                        sendMessagesArray[i] = null; 
                        removed = true; 
                        break; 
                    } 
                } 
                if (!removed) System.out.println("Message hash pattern target reference not found."); 
                break; 
            case "f": 
                System.out.println("\n======================================================="); 
                System.out.println("                SYSTEM TRANSACTION REPORT               "); 
                System.out.println("======================================================="); 
                for (Message m : loaded) { 
                    System.out.println("HASH: " + m.getMessageHash() + " | TO: " + m.getRecipient() + " | MSG: " + m.getContent() + " | FLAG: " + m.getFlag()); 
                } 
                break; 
            default: 
                System.out.println("Invalid selection criteria."); 
        } 
    } 
     
    // Diagnostic hooks matching target assertions 
    public static String[] getSendMessagesArray() { return sendMessagesArray; } 
    public static String[] getMessageIdArray() { return messageIdArray; } 
    public static String[] getMessageHashArray() { return messageHashArray; } 
}