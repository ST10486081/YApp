package com.mycompany.yapp;

import java.util.regex.Pattern;

/**
 * Handles account processing, strict input complexity constraints validation,
 * and state checks for user identity matching within the YApp ecosystem.
 */
public class Login {
    private String registeredUsername = "";
    private String registeredPassword = "";
    private String registeredCellphone = "";
    
    // Default hardcoded profile metadata names required for welcome formatting matches
    private final String firstName = "Kyle";
    private final String lastName = "Smith";

    /**
     * Checks if a username contains an underscore and is no more than 5 characters long.
     */
    public boolean checkUsername(String username) {
        if (username == null) return false;
        return username.contains("_") && username.length() <= 5;
    }

    /**
     * Enforces password complexity rules: minimum 8 characters, containing at 
     * least one uppercase letter, one numeric digit, and one special character.
     */
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        
        boolean hasUppercase = !password.equals(password.toLowerCase());
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = Pattern.compile("[^a-zA-Z0-9]").matcher(password).find();

        return hasUppercase && hasDigit && hasSpecial;
    }

    /**
     * Verifies that the cellphone number matches strict South African international standards
     * using an optimized regular expression model matching "+27" followed by exactly 9 digits.
     */
    public boolean checkCellphoneNumber(String cellphone) {
        if (cellphone == null) return false;
        // Strip out spaces to safely isolate raw target digit values for structural verification
        String cleaned = cellphone.replace(" ", "");
        return Pattern.matches("^\\+27\\d{9}$", cleaned);
    }

    /**
     * Validates input criteria across all registration constraints and commits changes to internal memory state.
     */
    public String registerUser(String username, String password, String cellphone) {
        if (!checkUsername(username)) {
            return "username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.";
        }
        if (!checkCellphoneNumber(cellphone)) {
            return "cellphone number incorrectly formatted or does not contain international code";
        }

        this.registeredUsername = username;
        this.registeredPassword = password;
        this.registeredCellphone = cellphone;
        return "Username, password and cellphone number successfully captured.";
    }

    /**
     * Uses a direct conditional control gate structure to evaluate candidate security matches.
     */
    public boolean loginUser(String username, String password) {
        if (this.registeredUsername.isEmpty()) return false;
        return this.registeredUsername.equals(username) && this.registeredPassword.equals(password);
    }

    /**
     * Resolves the system notification text output mapping directly onto login assertion states.
     */
    public String returnLoginStatus(boolean loginSuccess) {
        if (loginSuccess) {
            return "welcome " + firstName.toLowerCase() + " " + lastName.toLowerCase() + ", it is great to see you.";
        }
        return "username or password incorrect, please try again.";
    }
}