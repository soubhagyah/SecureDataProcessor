package com.example.demo;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.encoders.Hex;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.Security;
import java.security.SecureRandom;

/**
 * Service demonstrating Bouncy Castle cryptographic operations
 */
@Service
public class CryptoService {

    static {
        // Add Bouncy Castle provider
        Security.addProvider(new BouncyCastleProvider());
    }

    public void demonstrateCrypto() {
        try {
            System.out.println("Bouncy Castle Provider: " + new BouncyCastleProvider().getInfo());
            
            // Demonstrate hashing
            demonstrateHashing();
            
            // Demonstrate random number generation
            demonstrateSecureRandom();
            
            // Show available algorithms
            showAvailableAlgorithms();
            
        } catch (Exception e) {
            System.err.println("Error in crypto operations: " + e.getMessage());
        }
    }

    private void demonstrateHashing() throws Exception {
        String message = "Hello, Bouncy Castle!";
        
        // SHA-256 hashing
        MessageDigest sha256 = MessageDigest.getInstance("SHA-256", "BC");
        byte[] hash = sha256.digest(message.getBytes("UTF-8"));
        System.out.println("Original message: " + message);
        System.out.println("SHA-256 hash: " + Hex.toHexString(hash));
        
        // SHA-3 hashing (available through Bouncy Castle)
        MessageDigest sha3 = MessageDigest.getInstance("SHA3-256", "BC");
        byte[] sha3Hash = sha3.digest(message.getBytes("UTF-8"));
        System.out.println("SHA3-256 hash: " + Hex.toHexString(sha3Hash));
    }

    private void demonstrateSecureRandom() throws Exception {
        // Generate secure random bytes
        SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG");
        byte[] randomBytes = new byte[32];
        secureRandom.nextBytes(randomBytes);
        System.out.println("Random bytes: " + Hex.toHexString(randomBytes));
    }

    private void showAvailableAlgorithms() {
        System.out.println("Available MessageDigest algorithms from BC:");
        java.security.Provider bcProvider = Security.getProvider("BC");
        if (bcProvider != null) {
            bcProvider.getServices().stream()
                    .filter(service -> "MessageDigest".equals(service.getType()))
                    .map(service -> service.getAlgorithm())
                    .sorted()
                    .distinct()
                    .limit(10) // Limit output for readability
                    .forEach(algorithm -> System.out.println("  - " + algorithm));
        }
    }
}