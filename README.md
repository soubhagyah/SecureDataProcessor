# SecureDataProcessor - Java Integration Showcase

A comprehensive Java application showcasing secure data processing with JSON serialization and cryptographic operations using **FasterXML Jackson DataBind 2.8.11.4**, **Spring Framework 5.3.39**, and **Bouncy Castle Java 1.70**.

## 🎯 Project Overview

SecureDataProcessor demonstrates:
- **JSON processing** with Jackson DataBind
- **Dependency injection** with Spring Framework
- **Cryptographic operations** with Bouncy Castle
- **Maven build system** with proper dependency management
- **Unit testing** with JUnit

## 🛠️ Technology Stack

| Library | Version | Purpose |
|---------|---------|---------|
| Jackson DataBind | 2.8.11.4 | JSON serialization/deserialization |
| Spring Framework | 5.3.39 | Dependency injection and application context |
| Bouncy Castle | 1.70 | Cryptographic operations |
| JUnit | 4.13.2 | Unit testing |
| Maven | 3.9.5+ | Build and dependency management |

## 📁 Project Structure

```
SecureDataProcessor/
├── .github/
│   └── copilot-instructions.md
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java      # Main application entry point
│   │   │   ├── JsonService.java          # Jackson demonstration
│   │   │   └── CryptoService.java        # Bouncy Castle demonstration
│   │   └── resources/
│   └── test/
│       └── java/com/example/demo/
│           └── DemoApplicationTest.java   # Unit tests
├── .vscode/
│   └── tasks.json                        # VS Code build tasks
├── pom.xml                               # Maven configuration
├── mvnw                                  # Maven wrapper script
├── LICENSE                               # MIT License file
├── SECURITY.md                           # Security policy and guidelines
├── sbom.json                             # Software Bill of Materials (SBOM)
└── README.md                             # This file
```

## 🚀 Quick Start

### Prerequisites
- **Java 8+** (tested with OpenJDK 8)
- **Maven** (or use the included Maven wrapper)

### Building the Project

```bash
# Using Maven wrapper (recommended)
./mvnw clean compile

# Or with system Maven
mvn clean compile
```

### Running Tests

```bash
# Using Maven wrapper
./mvnw test

# Or with system Maven
mvn test
```

### Running the Demo

```bash
# Using Maven wrapper
./mvnw exec:java

# Or with system Maven
mvn exec:java
```

## 🎮 VS Code Integration

The project includes VS Code tasks for easy development:

1. **Maven: Build** - Compiles the project
2. **Maven: Test** - Runs unit tests
3. **Maven: Run Demo** - Executes the demonstration

Access these via: `Cmd/Ctrl + Shift + P` → "Tasks: Run Task"

## 📋 Features Demonstrated

### 1. Jackson JSON Processing
- Object serialization to JSON
- JSON deserialization to objects
- Map-to-JSON conversion
- Custom POJOs with proper getters/setters

### 2. Spring Framework Integration
- Application context configuration
- Dependency injection with `@Autowired`
- Service layer organization with `@Service`
- Bean configuration with `@Bean`

### 3. Bouncy Castle Cryptography
- Security provider registration
- SHA-256 and SHA-3 hashing
- Secure random number generation
- Algorithm discovery and listing

## 🧪 Sample Output

When you run the application, you'll see:

```
=== SecureDataProcessor Starting ===

=== Jackson Demo ===
Serialized JSON: {"name":"John Doe","age":30,"email":"john.doe@example.com"}
Deserialized Person: Person{name='John Doe', age=30, email='john.doe@example.com'}
Map as JSON: {"features":["JSON parsing","Data binding","Tree model"],"library":"Jackson","version":"2.8.11.4"}
Parsed Map: {features=[JSON parsing, Data binding, Tree model], library=Jackson, version=2.8.11.4}

=== Bouncy Castle Demo ===
Bouncy Castle Provider: BouncyCastle Security Provider v1.70
Original message: Hello, Bouncy Castle!
SHA-256 hash: 462efdaa5f8ae3c4f5664f30ff716ccddc7ad464a23af7d9c2342145dbe95bf7
SHA3-256 hash: a0f355a5efbf63d85de784592c77c820e834cdfe7d55e78851d32ccc0bb97d7e
Random bytes: 947abad6ce41899ba4cfd8cf0ba57d764e460cbdbd41e6812e0141d870f96d98
Available MessageDigest algorithms from BC: [List of supported algorithms]

=== SecureDataProcessor Completed Successfully ===
```

## � Security & SCA Scanning

This project is designed to be SCA (Software Composition Analysis) tool friendly:

### Security Documentation
- **LICENSE**: MIT License for clear licensing information
- **SECURITY.md**: Security policy and vulnerability reporting
- **sbom.json**: Software Bill of Materials in CycloneDX format

### Maven Metadata
- Comprehensive project information in `pom.xml`
- Proper manifest generation with component identification
- Clear dependency versions and licensing information
- Developer and organization information

### Component Identification
All dependencies include:
- Explicit version declarations
- Group ID and artifact ID information
- License information where available
- Clear dependency tree structure

## �🔧 Development

### Adding New Features
1. Create new service classes in `src/main/java/com/example/demo/`
2. Add corresponding unit tests in `src/test/java/com/example/demo/`
3. Register new beans in `DemoApplication.java` if needed
4. Update documentation

### Dependencies
All dependencies are managed through Maven. Key dependencies:
- **Jackson DataBind**: JSON processing capabilities
- **Spring Context**: Core Spring functionality
- **Spring Web**: Additional web utilities
- **Bouncy Castle Provider & PKIX**: Cryptographic operations
- **JUnit**: Unit testing framework

### Maven Wrapper
The project includes a Maven wrapper (`mvnw`) that automatically downloads and uses the correct Maven version, ensuring consistent builds across environments.

## 🐛 Troubleshooting

### Common Issues

1. **Maven not found**: Use the Maven wrapper `./mvnw` instead of `mvn`
2. **Java version issues**: Ensure Java 8+ is installed and `JAVA_HOME` is set correctly
3. **Permission denied on mvnw**: Run `chmod +x mvnw` to make it executable

### Verification Steps

```bash
# Check Java version
java -version

# Verify project structure
./mvnw dependency:tree

# Run diagnostics
./mvnw verify
```

## 📝 License

This is a demonstration project for educational purposes.

## 🤝 Contributing

This is a demo project showcasing library integration. Feel free to extend it for your learning purposes!

---

**Built with ❤️ using VS Code, Java, Maven, and open-source libraries**