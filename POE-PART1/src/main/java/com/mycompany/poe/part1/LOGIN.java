/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe.part1;

/**
 *
 * @author Agobokoe Dingaan ST105227582
 */
public class LOGIN {

        // Method that checks Password criteria 
         public static boolean isValidPassword(String password) {
        return password.length() >= 8 &&                   // At least 8 characters long 
               password.matches(".*[A-Z].*") &&       // Contain at least one capital letter 
               password.matches(".*\\d.*") &&         // Contain  at least one digit
               password.matches(".*[!@#$%^&*()-+=<>?].*");  // Contain at least one special character
         }
   
        // Method that checks username criteria 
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
