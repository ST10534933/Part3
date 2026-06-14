package com.mycompany.registration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MessageStorageTest {

    private MessageStorage storage;

    @BeforeEach
    public void setUp() {

        storage = new MessageStorage();

        storage.addMessage("+27831234567", "1", "+27834557896",
                "Did you get the cake?", "HASH1");

        storage.addMessage("+27831234567", "2", "+27838884567",
                "Where are you? You are late! I have asked you to be on time.",
                "HASH2");

        storage.addMessage("+27831234567", "3", "+27834484567",
                "Yohoooo, I am at your gate.",
                "HASH3");

        storage.addMessage("+27831234567", "4", "0838884567",
                "It is dinner time!",
                "HASH4");

        storage.addMessage("+27831234567", "5", "+27838884567",
                "Ok, I am leaving without you.",
                "HASH5");
    }

    @Test
    public void testMessagesArrayPopulated() {
        assertEquals(5, storage.getTotalMessages());
    }

    @Test
    public void testLongestMessage() {
        assertEquals(
                "Where are you? You are late! I have asked you to be on time.",
                storage.getLongestMessage());
    }

    @Test
    public void testSearchMessageByID() {
        assertEquals(
                "It is dinner time!",
                storage.searchMessageByID("4"));
    }

    @Test
    public void testSearchByRecipient() {

        String result = storage.searchByRecipient("+27838884567");

        assertTrue(result.contains("Where are you? You are late!"));
        assertTrue(result.contains("Ok, I am leaving without you."));
    }

    @Test
    public void testDeleteMessageByHash() {

        assertEquals(
                "Message with hash HASH2 deleted successfully.",
                storage.deleteMessageByHash("HASH2"));

        assertEquals(4, storage.getTotalMessages());
    }

    @Test
    public void testPrintMessages() {

        String output = storage.printMessages();

        assertTrue(output.contains("Did you get the cake?"));
        assertTrue(output.contains("It is dinner time!"));
        assertTrue(output.contains("HASH4"));
    }

    @Test
    public void testDisplaySenderAndRecipient() {

        String output = storage.displaySenderAndRecipient();

        assertTrue(output.contains("+27831234567"));
        assertTrue(output.contains("+27834557896"));
    }

    @Test
    public void testGenerateReport() {

        String report = storage.generateReport();

        assertTrue(report.contains("HASH1"));
        assertTrue(report.contains("HASH5"));
        assertTrue(report.contains("Did you get the cake?"));
    }
}