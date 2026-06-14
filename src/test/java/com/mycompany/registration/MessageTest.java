/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.registration;

import com.mycompany.registration.Message;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    public void testCheckMessageID() {

        Message instance = new Message();

        instance.messageID = "1234567890";

        assertTrue(instance.checkMessageID());
    }

    @Test
    public void testCheckRecipientCell() {

        Message instance = new Message();

        instance.recipient = "+27831234567";

        assertEquals(
                "Cellphone number successfully captured.",
                instance.checkRecipientCell()
        );
    }

    @Test
    public void testCreateMessageHash() {

        Message instance = new Message();

        instance.messageID = "00ABC";
        instance.messagesSent = 0;
        instance.message = "Hi tonight";

        assertEquals(
                "00:0:HITONIGHT",
                instance.createMessageHash()
        );
    }

    @Test
    public void testSentMessage() {

        Message instance = new Message();

        instance.message = "Hello";

        assertEquals(
                "Message successfully sent.",
                instance.sentMessage()
        );
    }

    @Test
    public void testAddMessage() {

        Message instance = new Message();

        instance.messageID = "12345";
        instance.messageHash = "12:0:HELLOWORLD";
        instance.recipient = "+27831234567";
        instance.message = "Hello World";
        instance.status = "Message successfully sent.";

        instance.addMessage();

        assertEquals(1, instance.messageCount);
    }

    @Test
    public void testPrintMessages() {

        Message instance = new Message();

        instance.messageID = "12345";
        instance.messageHash = "12:0:HELLOWORLD";
        instance.recipient = "+27831234567";
        instance.message = "Hello World";
        instance.status = "Message successfully sent.";

        instance.addMessage();

        String result = instance.printMessages();

        assertNotNull(result);
        assertTrue(result.contains("Hello World"));
    }

    @Test
    public void testReturnTotalMessage() {

        Message instance = new Message();

        instance.messageID = "1";
        instance.messageHash = "11:0:TEST";
        instance.recipient = "+27831234567";
        instance.message = "Test";
        instance.status = "Message successfully sent.";

        instance.addMessage();

        assertEquals(1, instance.returnTotalMessage());
    }
}