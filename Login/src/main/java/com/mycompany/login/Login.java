/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.login;

/**
 *
 * @author avela
 */
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Login {

    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    // Ensuring user name has an underscore and not more than 5 words
    public boolean checkUserName() {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    // Ensuring password meets complexity rules
    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) return false;

        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            if (Character.isDigit(c)) hasNumber = true;
            // Checks for any character that is not a letter or a digit
            if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        return hasCapital && hasNumber && hasSpecial;
    }

    /* Ensuring cellphone number starts with +27 and no more than 10 digits*/
    public boolean checkCellPhoneNumber() {
        if (phoneNumber == null) return false;
        // Regex: starts with +27, followed by 1 to 10 digits
        String regex;
        regex = "^\\+27\\d{1,10}$";
        Pattern pattern;
        pattern = Pattern.compile(regex);
        Matcher matcher;
        matcher = pattern.matcher(phoneNumber);
        return matcher.matches();
    }

    // Return messages after validation
    public String registerUser() {
        if (checkUserName()){
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }else if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.";
        } else if (!checkCellPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        } else {
            return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.\nUser has been registered successfully.";
        }
    }

   
    // Verify if login details match 
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return enteredUsername.equals(this.username) && enteredPassword.equals(this.password);
    }

    // Return login status
    public String returnLoginStatus(boolean loggedIn) {
        if (loggedIn) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}

