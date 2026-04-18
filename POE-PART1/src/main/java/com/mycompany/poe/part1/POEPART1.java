/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe.part1;

import java.util.Scanner;

/**
 *
 * @author Agobokoe Dingan ST10522758
 */
public class POEPART1 {

  public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      
      
      
      //prompt and receiving user inputs
      System.out.print("Enter first name : ");
     String firstname = input.nextLine();
      
      System.out.print("Enter last name: ");
     String lastname = input.nextLine();
      
      
      
       
         
 
       // User enters username
        System.out.println("Create a username: ");
        String createUsername = input.nextLine();
     
        
        
        
        
       //Checking username criteria 
  
      while (true) {
    System.out.print("Enter a username (must include '_' and be max 5 characters): ");
    String username = input.nextLine();

    if (!IsusernameValid(username)) {
        System.out.println("Username is not correctly formatted, please ensure that your "
                + "username contains an underscore and is no longer than five characters in length ");
    } else {
        System.out.println("Username successfully captured ");
        break; // exit loop once valid
    }
}
       // Username creates password 
       System.out.println("Create password: ");
        String createPassword = input.nextLine();
        
       // Checking Password criteria 
       
       while (true) {
    System.out.print("Enter a password (must be 8 characters long and include a capital letter, number, and special character): ");
    String password = input.nextLine();
     
    if (isValidPassword(createPassword)) {
        System.out.println("Password successfully captured.");
        break; // exit loop when valid
    } else {
        System.out.println("Password is not correctly formatted. Please ensure that the password "
                + "contains at least 8 characters, a capital letter, a number, and a special character.");
    }
}


       
       
       // User enters cell number 
        System.out.println("Enter phone number, eg +27123456789.");
        String phoneNumber =  input.nextLine();
        
       
        
        System.out.println("Registration complete "  +  createUsername +  "!" );
        
        
        //Login 
        System.out.println("LOGIN");
        System.out.println("Enter username: ");
        String loginUsername = input.nextLine(); 
        
        System.out.println("Enter Password: ");
        String loginPassword = input.nextLine(); 
        
        String loginStatus = returnLoginStatus(createUsername, createPassword, loginUsername, loginPassword);
        System.out.println(loginStatus);

        input.close();
   }

        // Method that checks Password criteria 
         public static boolean isValidPassword(String password) {
        return password.length() >= 8 &&                   // At least 8 characters long 
               password.matches(".*[A-Z].*") &&       // Contain at least one capital letter 
               password.matches(".*\\d.*") &&         // Contain  at least one digit
               password.matches(".*[!@#$%^&*()-+=<>?].*");  // Contain at least one special character
         }
   
        // Method that checks username criteria 
         
         public static boolean IsusernameValid(String username) {
    return username.contains("_") && username.length() <= 5;
}
       public static boolean checkUsername(String username) {
              if (username.contains("_") && username.length() <= 5){
                  return true;
              }else{
                 return false;
       }
     }
        //Method to validate phone number
        public static boolean isValidPhoneNumber(String number) {
            return number.matches("\\+27\\d{9}"); // So that the user can input cell number using +27.. format
        }
  
       // Login status 
       public static String returnLoginStatus(String registeredUsername, String registeredPassword,
                                           String inputUsername, String inputPassword) {
        // Login Method 
        if (registeredUsername.equals(inputUsername) && registeredPassword.equals(inputPassword)) {
        return "Welcome" + registeredUsername + "it is great to see you again." ;
        } else {
            return "Username or pasword incorrect, please try again";
        }
     
        }
}
