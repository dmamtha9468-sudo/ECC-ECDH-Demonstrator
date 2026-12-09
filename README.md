
# ECC & ECDH Demonstrator

A Java-based graphical application that demonstrates Elliptic Curve Cryptography (ECC) and Elliptic Curve Diffie-Hellman (ECDH) key exchange between two simulated endpoints — Alice and Bob.

The project illustrates how two parties can independently generate the same shared secret without exchanging their private keys.

## Project Overview

Elliptic Curve Cryptography (ECC) is a public-key cryptographic technique that provides strong security using relatively small key sizes.

Elliptic Curve Diffie-Hellman (ECDH) is a key agreement protocol that allows two parties to establish a common shared secret over an insecure communication channel.

This project implements ECDH using Java Cryptography Architecture (JCA) and provides a graphical interface to visualize the key exchange process.

## Objectives

- Understand the fundamentals of Elliptic Curve Cryptography.
- Generate ECC public and private key pairs.
- Implement ECDH using Java cryptography APIs.
- Simulate communication between Alice and Bob.
- Derive shared secrets independently at both endpoints.
- Verify that both endpoints generate identical shared secrets.
- Understand the importance of public-key cryptography in secure communication.

## Features

### 1. ECDH Demonstration
- Generates ECC key pairs for Alice and Bob.
- Uses the secp256r1 elliptic curve.
- Performs ECDH key agreement.
- Displays public keys in Base64 format.
- Generates SHA-256 fingerprints of shared secrets.
- Verifies whether both endpoints derive identical secrets.

### 2. ECC Concepts
- Introduction to Elliptic Curve Cryptography.
- Explanation of public and private keys.
- Understanding the ECDH algorithm.
- Advantages and applications of ECC.
- Security considerations.

### 3. Key Exchange Visualization
- Illustrates the key generation process.
- Shows public-key exchange between Alice and Bob.
- Explains independent shared-secret derivation.
- Demonstrates the final verification process.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical user interface |
| Java Cryptography Architecture | Cryptographic operations |
| ECC | Public-key cryptography |
| ECDH | Shared-secret key agreement |
| SHA-256 | Shared-secret fingerprint generation |
| Git & GitHub | Version control and hosting |

## Cryptographic Parameters

| Parameter | Value |
|---|---|
| Key Algorithm | EC |
| Key Agreement | ECDH |
| Elliptic Curve | secp256r1 |
| Fingerprint Algorithm | SHA-256 |
| Public Key Encoding | Base64 |

## How It Works

1. Alice generates an ECC public-private key pair.
2. Bob generates an ECC public-private key pair.
3. Alice and Bob exchange their public keys.
4. Alice derives the shared secret using her private key and Bob's public key.
5. Bob derives the shared secret using his private key and Alice's public key.
6. Both shared secrets are compared.
7. SHA-256 fingerprints are generated and displayed.
8. The application displays the verification result.

**Expected Result:**

SUCCESS: Both Shared Secrets MATCH!

## Project Structure

```text
ECC-ECDH-Demonstrator/
│
├── src/
│   └── Main.java
│
├── docs/
│   ├── algorithm.md
│   └── flowchart.md
│
├── screenshots/
│
├── .gitignore
└── README.md
```

## Requirements

- Java Development Kit (JDK 17 or above)
- Visual Studio Code or any Java-compatible IDE
- Git

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/dmamtha9468-sudo/ECC-ECDH-Demonstrator.git
```

### 2. Navigate to the project directory

```bash
cd ECC-ECDH-Demonstrator
```

### 3. Compile the Java program

```bash
javac -d out src/Main.java
```

### 4. Run the application

```bash
java -cp out Main
```

## Screenshots

### ECDH Demonstration
![ECDH Demo](screenshots/ecdh-demo.png)

### ECC Concepts
![ECC Concepts](screenshots/ecc-concepts.png)

### Key Exchange Flow
![Key Exchange Flow](screenshots/key-exchange-flow.png)


## Learning Outcomes

- Understanding ECC and elliptic curve mathematics.
- Practical implementation of ECDH.
- Understanding public-key and private-key operations.
- Learning how shared secrets are established.
- Exploring Java cryptography APIs.
- Understanding the role of key agreement in secure communication.

## Security Note

This project is an educational demonstration.

ECDH alone does not authenticate communicating parties and is vulnerable to man-in-the-middle attacks without additional authentication.

The derived shared secret should be processed using a suitable key-derivation function before being used for encryption in a real-world system.

## Author

**Mamtha D**

GitHub: https://github.com/dmamtha9468-sudo

## Academic Project

Cryptography Mini Project

**Topic:** ECC Concept and ECDH Demonstrator

**Syllabus Alignment:** Module 2 – Elliptic-Curve Cryptography
