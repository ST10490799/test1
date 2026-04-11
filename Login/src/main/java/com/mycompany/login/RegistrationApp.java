/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.login;

/**
 *
 * @author avela
 */
import java.util.Scanner;

public class RegistrationApp {
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login userAccount = new Login();
        
        String firstName = "Avela";
        String lastName = "Dwala";
        String username = "Dwala_06";
        String password = "June@06";
        String phoneNumber = "+27 60 967 1376";

        System.out.println("--- REGISTRATION ---");
        System.out.print("Enter First Name: ");
        userAccount.setFirstName(scanner.nextLine());
        
        System.out.print("Enter Last Name: ");
        userAccount.setLastName(scanner.nextLine());
        
        System.out.print("Enter Username: ");
        userAccount.setUsername(scanner.nextLine());
        
        System.out.print("Enter Password: ");
        userAccount.setPassword(scanner.nextLine());
        
        System.out.print("Enter SA Phone Number: ");
        userAccount.setPhoneNumber(scanner.nextLine());
        
        // Registration process
        String regMessage = userAccount.registerUser();
        System.out.println("\n" + regMessage);

        // Login after successful registration
        if (regMessage.contains("successfully registered")) {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Username: ");
            String loginUser = scanner.nextLine();
            System.out.print("Password: ");
            String loginPass = scanner.nextLine();

            boolean loginSuccess = userAccount.loginUser(loginUser, loginPass);
            System.out.println(userAccount.returnLoginStatus(loginSuccess));
        }
    }
}


    
