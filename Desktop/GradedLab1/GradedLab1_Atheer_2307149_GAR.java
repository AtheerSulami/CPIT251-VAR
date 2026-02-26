import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GradedLab1_Atheer_2307149_GAR extends JFrame {

    static public String key;
    String alpha = "abcdefghijklmnopqrstuvwxyz";

    // GUI Components
    JTextField txtPlain = new JTextField();
    JTextField txtCipher = new JTextField();
    JTextField txtOriginal = new JTextField();
    JTextField txtKey = new JTextField();

    JButton btnEncrypt = new JButton("Encrypt");
    JButton btnDecrypt = new JButton("Decrypt");

    JLabel lblPlain = new JLabel("Plaintext");
    JLabel lblCipher = new JLabel("Ciphertext");
    JLabel lblOriginal = new JLabel("Original Text");
    JLabel lblKey = new JLabel("VIGENERE Key");

    public GradedLab1_Atheer_2307149_GAR() {
        setTitle("Vigenere Cipher");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setSize(520, 280);
        setLocationRelativeTo(null);

        setLayout(null);

        int leftX = 35;          // labels
        int fieldX = 140;        // textfields
        int btnX = 385;          // Right Butttons
        int wField = 230;        // field's width
        int h = 26;              // Hieght
        int y1 = 35;             // Plaintext row
        int y2 = 85;             // Ciphertext row
        int y3 = 145;            // Original row
        int y4 = 195;            // Key row

        int wLabel = 95;
        int wBtn = 95;

        // Row 1
        lblPlain.setBounds(leftX, y1, wLabel, h);
        txtPlain.setBounds(fieldX, y1, wField, h);
        btnEncrypt.setBounds(btnX, y1 - 2, wBtn, h + 4);

        // Row 2
        lblCipher.setBounds(leftX, y2, wLabel, h);
        txtCipher.setBounds(fieldX, y2, wField, h);
        btnDecrypt.setBounds(btnX, y2 - 2, wBtn, h + 4);

        // Row 3
        lblOriginal.setBounds(leftX, y3, wLabel, h);
        txtOriginal.setBounds(fieldX, y3, wField, h);

        // Row 4
        lblKey.setBounds(leftX, y4, wLabel, h);
        txtKey.setBounds(fieldX, y4, wField, h);

        // Add to frame
        add(lblPlain); add(txtPlain); add(btnEncrypt);
        add(lblCipher); add(txtCipher); add(btnDecrypt);
        add(lblOriginal); add(txtOriginal);
        add(lblKey); add(txtKey);

        btnEncrypt.addActionListener(e -> doEncrypt());
        btnDecrypt.addActionListener(e -> doDecrypt());
    }

    // Encrypt 
    private void doEncrypt() {
        key = txtKey.getText().toLowerCase().trim();
        String plaintext = txtPlain.getText().toLowerCase();

        String ct = "";
        int keyIndex = 0;

        for (int i = 0; i < plaintext.length(); i++) {
            char ch = plaintext.charAt(i);

            if (Character.isWhitespace(ch)) {
                ct += ch;
            } else {
                int p = alpha.indexOf(ch);

                if (p == -1) { ct += ch; continue; }

                int k = alpha.indexOf(key.charAt(keyIndex % key.length()));
                int c = (p + k) % 26;

                ct += alpha.charAt(c);
                keyIndex++;
            }
        }

        txtCipher.setText(ct);
    }

    private void doDecrypt() {
        key = txtKey.getText().toLowerCase().trim();
        String ciphertext = txtCipher.getText().toLowerCase();

        String pt = "";
        int keyIndex = 0;

        for (int i = 0; i < ciphertext.length(); i++) {
            char ch = ciphertext.charAt(i);

           // from lab1, we use iswhitespace to skip the space and move the pointer
            if (Character.isWhitespace(ch)) {
                pt += ch;
            } else {
                int c = alpha.indexOf(ch);

                if (c == -1) { pt += ch; continue; }

                int k = alpha.indexOf(key.charAt(keyIndex % key.length()));
                int p = (c - k + 26) % 26;

                pt += alpha.charAt(p);
                keyIndex++;
            }
        }

        txtOriginal.setText(pt);
    }

    public static void main(String[] args) {
        new GradedLab1_Atheer_2307149_GAR().setVisible(true);
    }
}