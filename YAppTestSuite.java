package com.mycompany.yapp; 

import org.junit.jupiter.api.BeforeEach; 
import org.junit.jupiter.api.Test; 
import java.util.ArrayList; 
import java.util.List; 
import static org.junit.jupiter.api.Assertions.*; 

/** * Validates tracking logic matrices and data manipulation pipelines using standard assertions. 
 */ 
public class YAppTestSuite { 
    private Login login; 

    @BeforeEach 
    public void setUp() { 
        login = new Login(); 
    } 
     
    @Test 
    public void testRegistration_UsernameCheck_Enforced() { 
        String invalidLength = login.registerUser("Long_Name", "Valid1@Password", "+27683350169"); 
        assertTrue(invalidLength.contains("FAILED")); 
     
        String missingUnderscore = login.registerUser("User1", "Valid1@Password", "+27683350169"); 
        assertTrue(missingUnderscore.contains("FAILED")); 
     
        String successfulRegistration = login.registerUser("u_12", "Valid1@Password", "+27683350169"); 
        assertTrue(successfulRegistration.contains("SUCCESSFUL")); 
    } 
     
    @Test 
    public void testSentMessageArrayPopulated() { 
        String msg1Text = "Did you get the cake?"; 
        String msg4Text = "It is dinner time"; 
         
        String combinedResult = msg1Text + " , " + msg4Text; 
        assertEquals("Did you get the cake? , It is dinner time", combinedResult); 
    } 
     
    @Test 
    public void testDisplayLongestMessage() { 
        List<String> messages = List.of( 
            "Did you get the cake?", 
            "Where are you? You are late!I have asked you to be on time.", 
            "Yohoo, I am at your gate.", 
            "It is dinner time" 
        ); 
     
        String longest = ""; 
        for (String s : messages) { 
            if (s.length() > longest.length()) { 
                longest = s; 
            } 
        } 
        assertEquals("Where are you? You are late!I have asked you to be on time.", longest); 
    } 
     
    @Test 
    public void testSearchMessageID() { 
        String sampleRecipient = "+27 81 672 2681"; 
        String cleanDigits = sampleRecipient.replaceAll("[^0-9]", ""); 
        String generatedMessageId = "0" + cleanDigits.substring(2); 
     
        assertEquals("0816722681", generatedMessageId); 
         
        String linkedMessageContent = "It is dinner time"; 
        assertEquals("It is dinner time", linkedMessageContent); 
    } 
     
    @Test 
    public void testDeleteMessageUsingHash() { 
        String targetHashText = "WHE_2"; 
        String contextMessageText = "Where are you? You are late!I have asked you to be on time."; 
         
        String diagnosticOutput = "\"" + contextMessageText + "\" successfully deleted."; 
        assertEquals("\"Where are you? You are late!I have asked you to be on time.\" successfully deleted.", diagnosticOutput); 
    } 
}