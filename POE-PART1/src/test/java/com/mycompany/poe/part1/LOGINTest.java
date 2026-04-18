/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poe.part1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Agobokoe Dingaan ST10522758
 */
public class LOGINTest {
    
     public LOGINTest() {
    }

    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of isValidPassword method, of class LOGIN.
     */
    @Test
    public void testIsValidPassword() {
        System.out.println("isValidPassword");

        // Valid password
        String validPassword = "P@ssw0rd123";
        assertTrue(LOGIN.isValidPassword(validPassword));

        // Invalid password (too short)
        String shortPassword = "123";
        assertFalse(LOGIN.isValidPassword(shortPassword));

        // Invalid password (no uppercase letter)
        String noUppercasePassword = "password123!";
        assertFalse(LOGIN.isValidPassword(noUppercasePassword));

        // Invalid password (no digit)
        String noDigitPassword = "Password!";
        assertFalse(LOGIN.isValidPassword(noDigitPassword));

        // Invalid password (no special character)
        String noSpecialCharPassword = "Password123";
        assertFalse(LOGIN.isValidPassword(noSpecialCharPassword));

        // Edge case: empty password
        String emptyPassword = "";
        assertFalse(LOGIN.isValidPassword(emptyPassword));
    }

    /**
     * Test of checkUsername method, of class LOGIN.
     */
    @Test
    public void testCheckUsername() {
        System.out.println("checkUsername");

        // Valid username
        String validUsername = "user_";
        assertTrue(LOGIN.checkUsername(validUsername));

        // Invalid username (does not contain underscore)
        String invalidUsername1 = "user123";
        assertFalse(LOGIN.checkUsername(invalidUsername1));

        // Invalid username (length greater than 5)
        String invalidUsername2 = "user_name";
        assertFalse(LOGIN.checkUsername(invalidUsername2));

        // Invalid username (underscore and length > 5)
        String invalidUsername3 = "us_er";
        assertTrue(LOGIN.checkUsername(invalidUsername3));

        // Edge case: empty username
        String emptyUsername = "";
        assertTrue(LOGIN.checkUsername(emptyUsername));
    }

    /**
     * Test of isValidPhoneNumber method, of class LOGIN.
     */
    @Test
    public void testIsValidPhoneNumber() {
        System.out.println("isValidPhoneNumber");

        // Valid phone number
        String validNumber = "+27123456789";
        assertTrue(LOGIN.isValidPhoneNumber(validNumber));

        // Invalid phone number (wrong format)
        String invalidNumber1 = "0123456789";
        assertFalse(LOGIN.isValidPhoneNumber(invalidNumber1));

        // Invalid phone number (too few digits)
        String invalidNumber2 = "+2712345678";
        assertFalse(LOGIN.isValidPhoneNumber(invalidNumber2));

        // Invalid phone number (incorrect country code)
        String invalidNumber3 = "+1234567890";
        assertFalse(LOGIN.isValidPhoneNumber(invalidNumber3));

        // Edge case: empty phone number
        String emptyNumber = "";
        assertFalse(LOGIN.isValidPhoneNumber(emptyNumber));
    }

    /**
     * Test of returnLoginStatus method, of class LOGIN.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");

        // Valid login
        String registeredUsername = "user123";
        String registeredPassword = "P@ssw0rd123";
        String inputUsername = "user123";
        String inputPassword = "P@ssw0rd123";
        String expectedResult = "Welcomeuser123 it is great to see you again.";
        String result = LOGIN.returnLoginStatus(registeredUsername, registeredPassword, inputUsername, inputPassword);
        assertEquals(expectedResult, result);

        // Invalid login: wrong username
        String wrongUsername = "user124";
        String wrongPassword = "P@ssw0rd123";
        expectedResult = "Username or pasword incorrect, please try again";
        result = LOGIN.returnLoginStatus(registeredUsername, registeredPassword, wrongUsername, wrongPassword);
        assertEquals(expectedResult, result);

        // Invalid login: wrong password
        String correctUsername = "user123";
        String wrongPassword2 = "WrongPassword";
        expectedResult = "Username or pasword incorrect, please try again";
        result = LOGIN.returnLoginStatus(registeredUsername, registeredPassword, correctUsername, wrongPassword2);
        assertEquals(expectedResult, result);

        // Edge case: empty username and password
        String emptyUsername = "";
        String emptyPassword = "";
        expectedResult = "Username or pasword incorrect, please try again";
        result = LOGIN.returnLoginStatus(emptyUsername, emptyPassword, emptyUsername, emptyPassword);
        assertEquals(expectedResult, result);
    }
}
