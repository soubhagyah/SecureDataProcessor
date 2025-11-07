package com.example.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.security.MessageDigest;
import java.security.Security;
import java.util.HashMap;
import java.util.Map;

/**
 * SecureDataProcessor - Main application showcasing secure data processing
 * with JSON serialization (Jackson), dependency injection (Spring), and cryptography (Bouncy Castle)
 */
@Configuration
public class DemoApplication {

    public static void main(String[] args) {
        System.out.println("=== SecureDataProcessor Starting ===");
        
        // Initialize Spring application context
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DemoApplication.class);
        
        try {
            // Get services from Spring context
            JsonService jsonService = context.getBean(JsonService.class);
            CryptoService cryptoService = context.getBean(CryptoService.class);
            
            // Demo Jackson functionality
            System.out.println("\n=== Jackson Demo ===");
            jsonService.demonstrateJsonOperations();
            
            // Demo Bouncy Castle functionality
            System.out.println("\n=== Bouncy Castle Demo ===");
            cryptoService.demonstrateCrypto();
            
            System.out.println("\n=== SecureDataProcessor Completed Successfully ===");
            
        } catch (Exception e) {
            System.err.println("Error during demo: " + e.getMessage());
            e.printStackTrace();
        } finally {
            context.close();
        }
    }

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }

    @Bean
    public JsonService jsonService() {
        return new JsonService();
    }

    @Bean
    public CryptoService cryptoService() {
        return new CryptoService();
    }
}