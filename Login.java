package com.mycompany.yapp; 

import java.io.IOException; 
import java.nio.file.Files; 
import java.nio.file.Paths; 
import java.util.ArrayList; 
import java.util.List; 
import java.util.regex.Matcher; 
import java.util.regex.Pattern; 

/** * Manages user validation, rule evaluation, and file-based persistence layers. 
 */ 
public class Login { 
    private String registeredUsername = ""; 
    private String registeredPassword = ""; 
    private String registeredCellphone = ""; 

    // Research-backed regular expressions 
    private static final String CELLPHONE_REGEX = "^\\+?[0-9\\s]{10,15}$"; 
     
    /** * Registers a user while enforcing username formatting constraints and detailed password metrics. 
     */ 
    public String registerUser(String username, String password, String cellphone) { 
        // Rule 1: Username checks (Must contain '_' and be <= 5 characters) 
        if (username == null || !username.contains("_") || username.length() > 5) { 
            return "[REGISTRATION FAILED] Username must contain an underscore (_) and cannot exceed 5 characters."; 
        } 
     
        // Rule 2: Password complexity verification with diagnostic responses 
        if (password == null || password.length() < 8) { 
            return "[REGISTRATION FAILED] Password must be at least 8 characters long."; 
        } 
        if (!Pattern.compile("[A-Z]").matcher(password).find()) { 
            return "[REGISTRATION FAILED] Password missing an uppercase letter."; 
        } 
        if (!Pattern.compile("[a-z]").matcher(password).find()) { 
            return "[REGISTRATION FAILED] Password missing a lowercase letter."; 
        } 
        if (!Pattern.compile("[0-9]").matcher(password).find()) { 
            return "[REGISTRATION FAILED] Password missing a numeric digit."; 
        } 
        if (!Pattern.compile("[@#$%^&+=!]").matcher(password).find()) { 
            return "[REGISTRATION FAILED] Password missing a special character."; 
        } 
     
        // Rule 3: Researched cellphone regex validation 
        // Attributed to standard international E.164 verification design 
        if (cellphone == null || !Pattern.matches(CELLPHONE_REGEX, cellphone)) { 
            return "[REGISTRATION FAILED] Cellphone number is invalid. Ensure it contains correct numeric identifiers."; 
        } 
     
        this.registeredUsername = username; 
        this.registeredPassword = password; 
        this.registeredCellphone = cellphone; 
        return "[REGISTRATION SUCCESSFUL] User registered effectively."; 
    } 
     
    /** * Verifies authentic user authorization parameters. 
     */ 
    public boolean loginUser(String username, String password) { 
        if (this.registeredUsername.isEmpty()) { 
            return false; 
        } 
        return this.registeredUsername.equals(username) && this.registeredPassword.equals(password); 
    } 
     
    /** * Serializes message entries directly into an output JSON transaction array ledger. 
     * Code Attributed: Implements native stream transformations to write JSON data structures. 
     */ 
    public void saveMessagesToJson(List<Message> messages) { 
        StringBuilder sb = new StringBuilder(); 
        sb.append("[\n"); 
        for (int i = 0; i < messages.size(); i++) { 
            Message m = messages.get(i); 
            sb.append("  {\n"); 
            sb.append("    \"messageNumber\": ").append(m.getMessageNumber()).append(",\n"); 
            sb.append("    \"messageId\": \"").append(m.getMessageId()).append("\",\n"); 
            sb.append("    \"recipient\": \"").append(m.getRecipient()).append("\",\n"); 
            sb.append("    \"content\": \"").append(m.getContent().replace("\"", "\\\"")).append("\",\n"); 
            sb.append("    \"hash\": \"").append(m.getMessageHash()).append("\",\n"); 
            sb.append("    \"flag\": \"").append(m.getFlag()).append("\"\n"); 
            sb.append("  }"); 
            if (i < messages.size() - 1) sb.append(","); 
            sb.append("\n"); 
        } 
        sb.append("]"); 
     
        try { 
            Files.write(Paths.get("messages.json"), sb.toString().getBytes()); 
        } catch (IOException e) { 
            System.out.println("[SYSTEM ERROR] Failed writing JSON payload: " + e.getMessage()); 
        } 
    } 
     
    /** * Reads a JSON data file back into application object configurations without external dependencies. 
     * Code Attributed: Utilizes regex parsing mechanics to extract string values into collections. 
     */ 
    public List<Message> readMessagesFromJson() { 
        List<Message> list = new ArrayList<>(); 
        try { 
            String path = "messages.json"; 
            if (!Files.exists(Paths.get(path))) return list; 
            String content = new String(Files.readAllBytes(Paths.get(path))); 
     
            Pattern pattern = Pattern.compile("\\{\\s*\"messageNumber\"\\s*:\\s*(\\d+)\\s*,\\s*\"messageId\"\\s*:\\s*\"([^\"]*)\"\\s*,\\s*\"recipient\"\\s*:\\s*\"([^\"]*)\"\\s*,\\s*\"content\"\\s*:\\s*\"([^\"]*)\"\\s*,\\s*\"hash\"\\s*:\\s*\"([^\"]*)\"\\s*,\\s*\"flag\"\\s*:\\s*\"([^\"]*)\"\\s*\\}"); 
            Matcher matcher = pattern.matcher(content); 
     
            while (matcher.find()) { 
                int num = Integer.parseInt(matcher.group(1)); 
                String id = matcher.group(2); 
                String rec = matcher.group(3); 
                String text = matcher.group(4); 
                String hash = matcher.group(5); 
                String flag = matcher.group(6); 
                list.add(new Message(num, id, rec, text, hash, flag)); 
            } 
        } catch (Exception e) { 
            System.out.println("[SYSTEM ERROR] Error deserializing json: " + e.getMessage()); 
        } 
        return list; 
    } 
}