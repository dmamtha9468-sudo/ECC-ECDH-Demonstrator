
# Flowchart: ECC and ECDH Demonstrator

```mermaid
flowchart TD
    A([Start]) --> B[Initialize ECC Key Pair Generator]
    B --> C[Select secp256r1 Curve]
    C --> D[Generate Alice's Key Pair]
    D --> E[Generate Bob's Key Pair]

    E --> F[Exchange Public Keys]

    F --> G[Alice Uses Her Private Key and Bob's Public Key]
    F --> H[Bob Uses His Private Key and Alice's Public Key]

    G --> I[Derive Alice's Shared Secret]
    H --> J[Derive Bob's Shared Secret]

    I --> K[Generate SHA-256 Fingerprints]
    J --> K

    K --> L{Do Both Shared Secrets Match?}

    L -->|Yes| M[Display SUCCESS Message]
    L -->|No| N[Display FAILURE Message]

    M --> O[Display Both Fingerprints]
    N --> O

    O --> P([End])
```

## Explanation

1. The application initializes the ECC key pair generator.
2. The secp256r1 elliptic curve is selected.
3. Alice and Bob independently generate their key pairs.
4. Both endpoints exchange their public keys.
5. Alice and Bob independently derive their shared secrets using ECDH.
6. SHA-256 fingerprints are generated for display.
7. The application compares the actual shared secrets.
8. A success or failure message is displayed.
9. The demonstration ends.
