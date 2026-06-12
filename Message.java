package com.mycompany.yapp; 

/** * Data class representing an immutable structure for messages within the application. 
 * Satisfies the clean coding standard with clear variable definitions. 
 */ 
public class Message { 
    private final int messageNumber; 
    private final String messageId; 
    private final String recipient; 
    private final String content; 
    private final String messageHash; 
    private final String flag; // Sent, Stored, Delete 

    public Message(int messageNumber, String messageId, String recipient, String content, String messageHash, String flag) { 
        this.messageNumber = messageNumber; 
        this.messageId = messageId; 
        this.recipient = recipient; 
        this.content = content; 
        this.messageHash = messageHash; 
        this.flag = flag; 
    } 
     
    public int getMessageNumber() { return messageNumber; } 
    public String getMessageId() { return messageId; } 
    public String getRecipient() { return recipient; } 
    public String getContent() { return content; } 
    public String getMessageHash() { return messageHash; } 
    public String getFlag() { return flag; }  
}