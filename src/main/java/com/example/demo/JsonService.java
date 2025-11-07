package com.example.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Service demonstrating Jackson JSON operations
 */
@Service
public class JsonService {

    @Autowired
    private ObjectMapper objectMapper;

    public void demonstrateJsonOperations() {
        try {
            // Create a sample object
            Person person = new Person("John Doe", 30, "john.doe@example.com");
            
            // Serialize to JSON
            String jsonString = objectMapper.writeValueAsString(person);
            System.out.println("Serialized JSON: " + jsonString);
            
            // Deserialize from JSON
            Person deserializedPerson = objectMapper.readValue(jsonString, Person.class);
            System.out.println("Deserialized Person: " + deserializedPerson);
            
            // Work with Map
            Map<String, Object> dataMap = new HashMap<>();
            dataMap.put("library", "Jackson");
            dataMap.put("version", "2.8.11.4");
            dataMap.put("features", new String[]{"JSON parsing", "Data binding", "Tree model"});
            
            String mapJson = objectMapper.writeValueAsString(dataMap);
            System.out.println("Map as JSON: " + mapJson);
            
            @SuppressWarnings("unchecked")
            Map<String, Object> parsedMap = objectMapper.readValue(mapJson, Map.class);
            System.out.println("Parsed Map: " + parsedMap);
            
        } catch (Exception e) {
            System.err.println("Error in JSON operations: " + e.getMessage());
        }
    }

    // Inner class for demonstration
    public static class Person {
        private String name;
        private int age;
        private String email;

        // Default constructor for Jackson
        public Person() {}

        public Person(String name, int age, String email) {
            this.name = name;
            this.age = age;
            this.email = email;
        }

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        @Override
        public String toString() {
            return String.format("Person{name='%s', age=%d, email='%s'}", name, age, email);
        }
    }
}