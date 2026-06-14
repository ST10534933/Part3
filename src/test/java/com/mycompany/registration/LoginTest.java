/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.registration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    private Login login;

    @BeforeEach
    public void setUp() {
        login = new Login();
        login.firstName = "Test";
        login.lastName = "User";
    }

    private void setValidDefaults() {
        login.userName = "kyl_1";
        login.password = "Ch&&sec@ke99!";
        login.cellPhone = "+27838968976";
    }

    // ---------------- LOGIN ----------------

    @Test
    public void testLoginStatusSuccess() {

        setValidDefaults();

        login.enteredUser = "kyl_1";
        login.enteredPass = "Ch&&sec@ke99!";
        login.enteredCell = "+27838968976";

        assertEquals(
                "Successful login\nWelcome Test User, it is great to see you again",
                login.returnLoginStatus()
        );
    }

    @Test
    public void testLoginStatusFailure() {

        setValidDefaults();

        login.enteredUser = "wrong";
        login.enteredPass = "Ch&&sec@ke99!";
        login.enteredCell = "+27838968976";

        assertEquals(
                "A failed login\nUsername or Password incorrect, please try again",
                login.returnLoginStatus()
        );
    }

    // ---------------- USERNAME ----------------

    @Test
    public void testUsernameValid() {
        login.userName = "abc_d";
        assertTrue(login.checkUserName());
    }

    @Test
    public void testUsernameInvalidNoUnderscore() {
        login.userName = "abcde";
        assertFalse(login.checkUserName());
    }

    @Test
    public void testUsernameInvalidTooLong() {
        login.userName = "abcdef_";
        assertFalse(login.checkUserName());
    }

    // ---------------- PASSWORD ----------------

    @Test
    public void testPasswordValid() {
        login.password = "Abc@1234";
        assertTrue(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordMissingUppercase() {
        login.password = "abc@1234";
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordMissingDigit() {
        login.password = "Abc@defg";
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordMissingSpecialCharacter() {
        login.password = "Abc12345";
        assertFalse(login.checkPasswordComplexity());
    }

    // ---------------- PHONE ----------------

    @Test
    public void testCellPhoneValid() {
        login.cellPhone = "+27838968976";
        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testCellPhoneInvalid() {
        login.cellPhone = "0831234567";
        assertFalse(login.checkCellPhoneNumber());
    }

    // ---------------- REGISTER ----------------

    @Test
    public void testRegisterUserAllValid() {

        setValidDefaults();

        String result = login.registerUser();

        assertTrue(result.contains("Username successfully captured."));
        assertTrue(result.contains("Password successfully captured."));
        assertTrue(result.contains("Cellphone number successfully registered"));
    }

    @Test
    public void testRegisterUserInvalidUsername() {

        login.userName = "kyle";
        login.password = "Ch&&sec@ke99!";
        login.cellPhone = "+27838968976";

        assertEquals(
                "Username is not correctly formatted, please ensure that your username contains an underscore and is at least 5 characters in length.",
                login.registerUser()
        );
    }

    @Test
    public void testRegisterUserInvalidPassword() {

        login.userName = "kyl_1";
        login.password = "password";
        login.cellPhone = "+27838968976";

        assertEquals(
                "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number, and a special character",
                login.registerUser()
        );
    }

    @Test
    public void testRegisterUserInvalidPhone() {

        login.userName = "kyl_1";
        login.password = "Ch&&sec@ke99!";
        login.cellPhone = "0831234567";

        assertTrue(
                login.registerUser().contains("Cellphone number incorrectly formatted")
        );
    }

    @Test
    public void testLoginWrongCellPhone() {

        setValidDefaults();

        login.enteredUser = "kyl_1";
        login.enteredPass = "Ch&&sec@ke99!";
        login.enteredCell = "+27831111111";

        assertFalse(login.loginUser());
    }
}