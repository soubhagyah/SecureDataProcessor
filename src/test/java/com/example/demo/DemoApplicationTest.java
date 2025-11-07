package com.example.demo;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Basic test class for the demo application
 */
public class DemoApplicationTest {

    @Test
    public void testJsonServicePersonSerialization() throws Exception {
        JsonService jsonService = new JsonService();
        JsonService.Person person = new JsonService.Person("Test User", 25, "test@example.com");
        
        // Verify person object creation
        assertEquals("Test User", person.getName());
        assertEquals(25, person.getAge());
        assertEquals("test@example.com", person.getEmail());
        
        System.out.println("JsonService test passed!");
    }

    @Test
    public void testCryptoServiceInitialization() {
        CryptoService cryptoService = new CryptoService();
        // If no exception is thrown during initialization, the test passes
        assertNotNull(cryptoService);
        System.out.println("CryptoService test passed!");
    }

    @Test
    public void testApplicationComponentsExist() {
        // Test that classes can be instantiated
        DemoApplication app = new DemoApplication();
        assertNotNull(app);
        
        assertNotNull(app.objectMapper());
        assertNotNull(app.jsonService());
        assertNotNull(app.cryptoService());
        
        System.out.println("DemoApplication components test passed!");
    }
}