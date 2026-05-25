package com.mycompany.yapp;

import java.util.Scanner;

/** * Provides user management UI, session validation checks, 
 * menu execution loops, and string entry forms. 
 */ 
public class YApp { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        Login authSystem = new Login(); 
        Message messageEngine = new Message(); 
  
        System.out.println("========================================="); 
        System.out.println("     WELCOME TO THE YAPP CHAT APPLICATION   "); 
        System.out.println("========================================="); 
  
        // --- REGISTRATION --- 
        System.out.println("\n--- USER REGISTRATION ---"); 
        System.out.print("Enter Username (max 5 chars, must contain '_'): "); 
        String username = scanner.nextLine(); 
         
        System.out.print("Enter Password (min 8 chars, must contain Upper, Digit, Special): "); 
        String password = scanner.nextLine(); 
         
        System.out.print("Enter SA Cellphone Number (must start with '+27 '): "); 
        String cellphone = scanner.nextLine(); 
  
        if (authSystem.checkUsername(username)) { 
            System.out.println("-> username has been successfully captured."); 
        } else { 
            System.out.println("-> username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length."); 
        } 
  
        if (authSystem.checkPasswordComplexity(password)) { 
            System.out.println("-> password successfully captured"); 
        } else { 
            System.out.println("-> password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character."); 
        } 
  
        if (authSystem.checkCellphoneNumber(cellphone)) { 
            System.out.println("-> cellphone number successfully added"); 
        } else { 
            System.out.println("-> cellphone number incorrectly formatted or does not contain international code"); 
        } 
  
        String regResult = authSystem.registerUser(username, password, cellphone); 
        System.out.println("\nSystem Registration Status: " + regResult); 
  
        if (!regResult.contains("successfully captured")) { 
            System.out.println("\nRegistration failed. Terminating app framework execution."); 
            scanner.close(); 
            return; 
        } 
  
        // --- LOGIN --- 
        System.out.println("\n--- USER LOGIN ---"); 
        System.out.print("Enter your username to login to YAPP: "); 
        String loginUser = scanner.nextLine(); 
         
        System.out.print("Enter your password to login to YAPP: "); 
        String loginPass = scanner.nextLine(); 
  
        boolean isLoginValid = authSystem.loginUser(loginUser, loginPass); 
        String loginStatusMessage = authSystem.returnLoginStatus(isLoginValid); 
        System.out.println("\nSystem Login Status: " + loginStatusMessage); 
         
        if (!isLoginValid) { 
            System.out.println("Error: System authorization failed. Exiting loop."); 
            scanner.close(); 
            return; 
        } 
 
        // --- MAIN APP FUNCTIONALITY SHELL MENU ---
        System.out.println("\nWelcome to YApp."); 
        boolean processRunning = true; 
 
        while (processRunning) { 
            System.out.println("\n=================================="); 
            System.out.println("           MAIN MENU              "); 
            System.out.println("=================================="); 
            System.out.println("1) Send Messages"); 
            System.out.println("2) Show recently sent messages"); 
            System.out.println("3) Quit"); 
            System.out.print("Select operational choice: "); 
             
            String selection = scanner.nextLine(); 
 
            switch (selection) { 
                case "1": 
                    System.out.print("\nDefine the number of messages you intend to send: "); 
                    int totalBatchSize; 
                    try { 
                        totalBatchSize = Integer.parseInt(scanner.nextLine()); 
                    } catch (NumberFormatException e) { 
                        System.out.println("Invalid number configuration detected. Dropping back into primary command shell."); 
                        break; 
                    } 
 
                    for (int currentSequenceIndex = 0; currentSequenceIndex < totalBatchSize; currentSequenceIndex++) { 
                        System.out.println(String.format("\n--- Composing Message Entry [%d / %d] ---", (currentSequenceIndex + 1), totalBatchSize)); 
                         
                        String messageId = messageEngine.generateRandomID(); 
                        System.out.println("Message ID generated: " + messageId); 
 
                        String recipientCell = ""; 
                        while (true) { 
                            System.out.print("Enter Recipient Cell Number (e.g., +27 88 675 2226): "); 
                            recipientCell = scanner.nextLine(); 
                            String validationMessage = messageEngine.checkRecipientCell(recipientCell); 
                            System.out.println(validationMessage); 
                            if (validationMessage.contains("successfully captured")) { 
                                break; 
                            } 
                        } 
 
                        String messagePayload = ""; 
                        while (true) { 
                            System.out.print("Enter Message Content (Max 250 characters): "); 
                            messagePayload = scanner.nextLine(); 
                            String lengthStatus = messageEngine.validateMessageLength(messagePayload); 
                             
                            if (lengthStatus.startsWith("Success")) { 
                                System.out.println("message validated successfully."); 
                                break; 
                            } else { 
                                System.out.println("Please enter a message of less than 250 characters"); 
                                System.out.println("(" + lengthStatus + ")"); 
                            } 
                        } 
 
                        String messageHash = messageEngine.createMessageHash(messageId, currentSequenceIndex, messagePayload); 
                        System.out.println("Generated Message Hash: " + messageHash);
 
                        System.out.println("\nSelect Routing Step Option:"); 
                        System.out.println("1 - Send message instantly"); 
                        System.out.println("0 - Delete message"); 
                        System.out.println("2 - Store message to send later"); 
                        System.out.print("Choice: "); 
                         
                        int routingChoice = 0; 
                        try { 
                            routingChoice = Integer.parseInt(scanner.nextLine()); 
                        } catch (NumberFormatException e) { 
                            System.out.println("Invalid entry. Falling back to default: Disregard Message."); 
                        } 
 
                        String transmissionStatus = messageEngine.sendMessage(routingChoice); 
                        System.out.println("Action Response: " + transmissionStatus); 
 
                        if (routingChoice == 1 || routingChoice == 2) { 
                            messageEngine.storeMessage(messageId, messageHash, recipientCell, messagePayload, transmissionStatus); 
                            System.out.println("\n--- Summary Record View ---"); 
                            System.out.println(messageEngine.printMessages(messageId, messageHash, recipientCell, messagePayload)); 
                        } else { 
                            System.out.println("Message execution skipped. No telemetry logged."); 
                        } 
                    } 
                     
                    System.out.println("\n>>> Processing Batch Complete. Total Messages Dispatched: " + messageEngine.returnTotalMessages() + " <<<"); 
                    break; 
 
                case "2":
                    System.out.println("\n[Feature Under Development] Dynamic runtime message logging active. Total session tracking count: " + messageEngine.returnTotalMessages());
                    break;
                    
                case "3": 
                    System.out.println("Thank you for using YApp. Goodbye!"); 
                    processRunning = false; 
                    break; 
                    
                default: 
                    System.out.println("Invalid selection. Try again."); 
            } 
        } 
        scanner.close(); 
    } 
}