
import javax.swing.*;
import java.awt.*;
import java.security.*;
import java.security.spec.ECGenParameterSpec;
import javax.crypto.KeyAgreement;
import java.util.Base64;
import java.util.HexFormat;

public class Main extends JFrame {

    private JTextArea aliceArea;
    private JTextArea bobArea;
    private JTextArea resultArea;
    private JLabel statusLabel;

    public Main() {

        setTitle("ECC & ECDH Demonstrator");
        setSize(1050, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("ECDH Demo", createDemoPanel());
        tabs.addTab("ECC Concepts", createConceptPanel());
        tabs.addTab("Key Exchange Flow", createFlowPanel());

        add(tabs);
    }

    // ---------------- ECDH DEMO TAB ----------------

    private JPanel createDemoPanel() {

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        mainPanel.setBackground(new Color(240, 244, 249));

        JLabel heading = new JLabel(
                "ECC & ECDH DEMONSTRATOR",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel(
                "Elliptic Curve Diffie-Hellman Key Exchange",
                SwingConstants.CENTER);

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setOpaque(false);
        header.add(heading);
        header.add(subtitle);

        aliceArea = createTextArea();
        bobArea = createTextArea();
        resultArea = createTextArea();

        JPanel endpoints = new JPanel(
                new GridLayout(1, 2, 15, 15));

        endpoints.add(
                createEndpointPanel("ALICE - ENDPOINT A", aliceArea));

        endpoints.add(
                createEndpointPanel("BOB - ENDPOINT B", bobArea));

        JButton generateButton = new JButton(
                "Generate Keys & Exchange Secret");

        JButton resetButton = new JButton("Reset");

        generateButton.setFont(
                new Font("Arial", Font.BOLD, 14));

        generateButton.addActionListener(e -> performECDH());
        resetButton.addActionListener(e -> resetDemo());

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.add(generateButton);
        buttons.add(resetButton);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setOpaque(false);
        center.add(endpoints, BorderLayout.CENTER);
        center.add(buttons, BorderLayout.SOUTH);

        statusLabel = new JLabel(
                "Status: Waiting for key exchange...",
                SwingConstants.CENTER);

        statusLabel.setFont(
                new Font("Arial", Font.BOLD, 15));

        JPanel result = new JPanel(new BorderLayout(5, 5));

        result.setBorder(
                BorderFactory.createTitledBorder(
                        "ECDH Verification"));

        result.add(statusLabel, BorderLayout.NORTH);
        result.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        result.setPreferredSize(new Dimension(900, 200));

        resultArea.setText(
                "Click Generate Keys & Exchange Secret to begin.");

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(center, BorderLayout.CENTER);
        mainPanel.add(result, BorderLayout.SOUTH);

        return mainPanel;
    }

    // ---------------- ECC CONCEPTS TAB ----------------

    private JPanel createConceptPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25));

        String concepts = "<html><body style='font-family:Arial; font-size:14px;'>" +

                "<h1>Elliptic Curve Cryptography (ECC)</h1>" +

                "<p>ECC is a public-key cryptographic technique based on " +
                "the mathematical properties of elliptic curves over finite fields.</p>" +

                "<h2>1. What is an Elliptic Curve?</h2>" +

                "<p>An elliptic curve commonly has the mathematical form:</p>" +

                "<h3>y² = x³ + ax + b</h3>" +

                "<p>In cryptography, calculations are performed over a finite field, " +
                "using defined curve parameters.</p>" +

                "<h2>2. Public Key and Private Key</h2>" +

                "<ul>" +
                "<li><b>Private Key:</b> A secret number known only to its owner.</li>" +
                "<li><b>Public Key:</b> A point on the elliptic curve derived " +
                "from the private key.</li>" +
                "</ul>" +

                "<p>The public key can be shared, but the private key must remain secret.</p>" +

                "<h2>3. What is ECDH?</h2>" +

                "<p>Elliptic Curve Diffie-Hellman (ECDH) is a key agreement " +
                "protocol that allows two parties to independently calculate " +
                "the same shared secret.</p>" +

                "<h2>4. How Does ECDH Work?</h2>" +

                "<ol>" +
                "<li>Alice generates a private and public key.</li>" +
                "<li>Bob generates a private and public key.</li>" +
                "<li>They exchange their public keys.</li>" +
                "<li>Alice calculates a shared secret using her private key " +
                "and Bob's public key.</li>" +
                "<li>Bob calculates a shared secret using his private key " +
                "and Alice's public key.</li>" +
                "</ol>" +

                "<h2>5. Why Do Both Secrets Match?</h2>" +

                "<p>Let dA and dB be the private keys, and QA and QB " +
                "be their corresponding public keys.</p>" +

                "<p>Alice calculates: <b>SA = dA × QB</b></p>" +
                "<p>Bob calculates: <b>SB = dB × QA</b></p>" +

                "<p>Since QA = dA × G and QB = dB × G, " +
                "both calculations produce the same elliptic-curve point.</p>" +

                "<h2>6. Advantages of ECC</h2>" +

                "<ul>" +
                "<li>Strong security with relatively small key sizes.</li>" +
                "<li>Efficient computation and communication.</li>" +
                "<li>Suitable for modern secure communication systems.</li>" +
                "</ul>" +

                "<h2>7. Applications</h2>" +

                "<ul>" +
                "<li>Secure communication protocols.</li>" +
                "<li>Digital signatures.</li>" +
                "<li>Key establishment in TLS.</li>" +
                "<li>Mobile and resource-constrained devices.</li>" +
                "</ul>" +

                "<h2>8. Security Consideration</h2>" +

                "<p>ECDH alone does not authenticate the participants. " +
                "Authentication is needed to protect against man-in-the-middle attacks. " +
                "The resulting shared secret should also be processed through " +
                "a key-derivation function before being used for encryption.</p>" +

                "</body></html>";

        JEditorPane content = new JEditorPane();

        content.setContentType("text/html");
        content.setText(concepts);
        content.setEditable(false);
        content.setCaretPosition(0);

        panel.add(new JScrollPane(content), BorderLayout.CENTER);

        return panel;
    }

    // ---------------- KEY EXCHANGE FLOW TAB ----------------

    private JPanel createFlowPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel heading = new JLabel(
                "ECDH KEY EXCHANGE PROCESS",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        JTextArea flow = new JTextArea();

        flow.setEditable(false);
        flow.setFont(new Font("Consolas", Font.PLAIN, 15));
        flow.setMargin(new Insets(20, 20, 20, 20));

        flow.setText(
                "             ALICE                         BOB\n" +
                        "        (Endpoint A)                  (Endpoint B)\n\n" +

                        "       Generate Keys                 Generate Keys\n" +
                        "             |                              |\n" +
                        "             v                              v\n" +
                        "       Private Key dA                 Private Key dB\n" +
                        "       Public Key QA                  Public Key QB\n" +
                        "             |                              |\n" +
                        "             |-------- Public Keys ---------|\n" +
                        "             |                              |\n" +
                        "             v                              v\n" +
                        "    Calculate Shared Secret       Calculate Shared Secret\n" +
                        "        dA x QB                       dB x QA\n" +
                        "             |                              |\n" +
                        "             v                              v\n" +
                        "         Secret SA                    Secret SB\n" +
                        "             |                              |\n" +
                        "             +--------------+---------------+\n" +
                        "                            |\n" +
                        "                            v\n" +
                        "                    Compare Both Secrets\n" +
                        "                            |\n" +
                        "                            v\n" +
                        "                  SAME SHARED SECRET!\n\n" +

                        "NOTE:\n" +
                        "Private keys are never exchanged.\n" +
                        "Only public keys are shared between Alice and Bob.\n\n" +

                        "Curve: secp256r1\n" +
                        "Algorithm: Elliptic Curve Diffie-Hellman (ECDH)\n");

        JLabel explanation = new JLabel(
                "<html><center>Both endpoints independently derive " +
                        "the same shared secret without exchanging their private keys." +
                        "</center></html>",
                SwingConstants.CENTER);

        explanation.setFont(
                new Font("Arial", Font.BOLD, 14));

        panel.add(heading, BorderLayout.NORTH);
        panel.add(new JScrollPane(flow), BorderLayout.CENTER);
        panel.add(explanation, BorderLayout.SOUTH);

        return panel;
    }

    // ---------------- COMMON COMPONENTS ----------------

    private JTextArea createTextArea() {

        JTextArea area = new JTextArea();

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setFont(
                new Font("Consolas", Font.PLAIN, 12));

        return area;
    }

    private JPanel createEndpointPanel(
            String title,
            JTextArea area) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBorder(
                BorderFactory.createTitledBorder(title));

        panel.add(
                new JScrollPane(area),
                BorderLayout.CENTER);

        return panel;
    }

    // ---------------- ECDH IMPLEMENTATION ----------------

    private void performECDH() {

        try {

            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("EC");

            keyGen.initialize(
                    new ECGenParameterSpec("secp256r1"),
                    new SecureRandom());

            KeyPair aliceKeyPair = keyGen.generateKeyPair();
            KeyPair bobKeyPair = keyGen.generateKeyPair();

            // Alice derives shared secret
            KeyAgreement aliceAgreement = KeyAgreement.getInstance("ECDH");

            aliceAgreement.init(aliceKeyPair.getPrivate());

            aliceAgreement.doPhase(
                    bobKeyPair.getPublic(), true);

            byte[] aliceSecret = aliceAgreement.generateSecret();

            // Bob derives shared secret
            KeyAgreement bobAgreement = KeyAgreement.getInstance("ECDH");

            bobAgreement.init(bobKeyPair.getPrivate());

            bobAgreement.doPhase(
                    aliceKeyPair.getPublic(), true);

            byte[] bobSecret = bobAgreement.generateSecret();

            // Compare secrets
            boolean match = MessageDigest.isEqual(
                    aliceSecret, bobSecret);

            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");

            String aliceFingerprint = HexFormat.of().formatHex(
                    sha256.digest(aliceSecret));

            String bobFingerprint = HexFormat.of().formatHex(
                    sha256.digest(bobSecret));

            aliceArea.setText(
                    "ALICE - ENDPOINT A\n\n" +
                            "Algorithm: ECC\n" +
                            "Curve: secp256r1\n" +
                            "Key Agreement: ECDH\n\n" +
                            "PUBLIC KEY:\n" +
                            Base64.getEncoder().encodeToString(
                                    aliceKeyPair.getPublic().getEncoded())
                            +
                            "\n\nSHARED SECRET FINGERPRINT:\n" +
                            aliceFingerprint +
                            "\n\nPrivate key: Kept secret.");

            bobArea.setText(
                    "BOB - ENDPOINT B\n\n" +
                            "Algorithm: ECC\n" +
                            "Curve: secp256r1\n" +
                            "Key Agreement: ECDH\n\n" +
                            "PUBLIC KEY:\n" +
                            Base64.getEncoder().encodeToString(
                                    bobKeyPair.getPublic().getEncoded())
                            +
                            "\n\nSHARED SECRET FINGERPRINT:\n" +
                            bobFingerprint +
                            "\n\nPrivate key: Kept secret.");

            if (match) {

                statusLabel.setText(
                        "SUCCESS: Both Shared Secrets MATCH!");

                statusLabel.setForeground(
                        new Color(0, 130, 65));

            } else {

                statusLabel.setText(
                        "FAILURE: Shared Secrets DO NOT MATCH!");

                statusLabel.setForeground(Color.RED);
            }

            resultArea.setText(
                    "ECDH KEY EXCHANGE COMPLETED\n\n" +
                            "1. Alice generated her ECC key pair.\n" +
                            "2. Bob generated his ECC key pair.\n" +
                            "3. Both public keys were exchanged.\n" +
                            "4. Alice independently derived a shared secret.\n" +
                            "5. Bob independently derived a shared secret.\n\n" +
                            "Alice's SHA-256 fingerprint:\n" +
                            aliceFingerprint +
                            "\n\nBob's SHA-256 fingerprint:\n" +
                            bobFingerprint +
                            "\n\nVerification: " +
                            (match ? "PASSED" : "FAILED"));

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "ECDH Error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ---------------- RESET ----------------

    private void resetDemo() {

        aliceArea.setText("");
        bobArea.setText("");

        resultArea.setText(
                "Generate new keys to begin.");

        statusLabel.setText(
                "Status: Waiting for key exchange...");

        statusLabel.setForeground(Color.BLACK);
    }

    // ---------------- MAIN ----------------

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Main app = new Main();

            app.setVisible(true);

        });
    }
}
