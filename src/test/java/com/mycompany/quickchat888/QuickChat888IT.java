/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat888;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_Lab
 */
public class QuickChat888IT {
    
    public QuickChat888IT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkMessageID method, of class QuickChat888.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        long messageID = 0L;
        QuickChat888 instance = new QuickChat888();
        boolean expResult = false;
        boolean result = instance.checkMessageID(messageID);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkRecipientCell method, of class QuickChat888.
     */
    @Test
    public void testCheckRecipientCell() {
        System.out.println("checkRecipientCell");
        String recipient = "";
        QuickChat888 instance = new QuickChat888();
        boolean expResult = false;
        boolean result = instance.checkRecipientCell(recipient);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of createMessageHash method, of class QuickChat888.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String message = "";
        QuickChat888 instance = new QuickChat888();
        String expResult = "";
        String result = instance.createMessageHash(message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of SentMessage method, of class QuickChat888.
     */
    @Test
    public void testSentMessage() {
        System.out.println("SentMessage");
        QuickChat888 instance = new QuickChat888();
        instance.SentMessage();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of printMessages method, of class QuickChat888.
     */
    @Test
    public void testPrintMessages() {
        System.out.println("printMessages");
        QuickChat888 instance = new QuickChat888();
        instance.printMessages();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayLongestMessage method, of class QuickChat888.
     */
    @Test
    public void testDisplayLongestMessage() {
        System.out.println("displayLongestMessage");
        QuickChat888 instance = new QuickChat888();
        instance.displayLongestMessage();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchByMessageID method, of class QuickChat888.
     */
    @Test
    public void testSearchByMessageID() {
        System.out.println("searchByMessageID");
        long id = 0L;
        QuickChat888 instance = new QuickChat888();
        instance.searchByMessageID(id);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchByRecipient method, of class QuickChat888.
     */
    @Test
    public void testSearchByRecipient() {
        System.out.println("searchByRecipient");
        String recipient = "";
        QuickChat888 instance = new QuickChat888();
        instance.searchByRecipient(recipient);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteByHash method, of class QuickChat888.
     */
    @Test
    public void testDeleteByHash() {
        System.out.println("deleteByHash");
        String hash = "";
        QuickChat888 instance = new QuickChat888();
        instance.deleteByHash(hash);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayReport method, of class QuickChat888.
     */
    @Test
    public void testDisplayReport() {
        System.out.println("displayReport");
        QuickChat888 instance = new QuickChat888();
        instance.displayReport();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of storeMessage method, of class QuickChat888.
     */
    @Test
    public void testStoreMessage() {
        System.out.println("storeMessage");
        QuickChat888 instance = new QuickChat888();
        instance.storeMessage();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnTotalMessages method, of class QuickChat888.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        QuickChat888 instance = new QuickChat888();
        int expResult = 0;
        int result = instance.returnTotalMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
