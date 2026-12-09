
# Algorithm: ECC and ECDH Demonstrator

## Aim

To demonstrate Elliptic Curve Cryptography (ECC) and implement Elliptic Curve Diffie-Hellman (ECDH) key exchange using Java Cryptography APIs.

## Algorithm

1. Start the application.

2. Initialize the Elliptic Curve Key Pair Generator using the EC algorithm.

3. Select the secp256r1 elliptic curve.

4. Generate Alice's ECC key pair consisting of:
   - Alice's private key.
   - Alice's public key.

5. Generate Bob's ECC key pair consisting of:
   - Bob's private key.
   - Bob's public key.

6. Exchange the public keys between Alice and Bob.

7. Initialize the ECDH Key Agreement algorithm for Alice.

8. Use Alice's private key and Bob's public key to derive Alice's shared secret.

9. Initialize the ECDH Key Agreement algorithm for Bob.

10. Use Bob's private key and Alice's public key to derive Bob's shared secret.

11. Generate both shared secrets independently.

12. Compare the two shared secrets using MessageDigest.isEqual().

13. Generate SHA-256 fingerprints of both shared secrets for display.

14. If both shared secrets match:
    - Display a success message.
    - Display both fingerprints.
    - Confirm successful ECDH key exchange.

15. Otherwise:
    - Display a failure message.

16. End the demonstration.

## Java Cryptography APIs Used

| API | Purpose |
|---|---|
| KeyPairGenerator | Generates ECC key pairs |
| ECGenParameterSpec | Specifies the elliptic curve |
| SecureRandom | Provides cryptographically secure randomness |
| KeyAgreement | Performs ECDH key agreement |
| MessageDigest | Compares secrets and generates SHA-256 fingerprints |
| Base64 | Encodes public keys for display |
| HexFormat | Converts fingerprints into hexadecimal format |

## Expected Output

Alice and Bob independently generate the same shared secret without exchanging their private keys.

The application displays:

SUCCESS: Both Shared Secrets MATCH!
