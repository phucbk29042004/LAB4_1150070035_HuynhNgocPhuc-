package week_04;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.security.KeyPair;
import java.security.PublicKey;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class frm_Bob extends JFrame {

    private KeyPair myKeys;
    private PublicKey peerKey;
    private byte[] secret;

    private JButton btn_generate;
    private JButton btn_display;
    private JButton btn_secret;
    private JButton btn_encryptkey;
    private JTextArea txt_mykey;
    private JTextArea txt_peerkey;
    private JTextArea txt_secret;
    private JTextField txt_fingerprint;
    private JTextField txt_deskey;
    private JLabel lbl_status;

    public frm_Bob() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Bob - Diffie-Hellman");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("BOB - TRAO ĐỔI KHÓA DIFFIE-HELLMAN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        root.add(lblTitle, gbc);

        gbc.gridwidth = 1;

        btn_generate = new JButton("Bob's Key Generate");
        btn_generate.setPreferredSize(new Dimension(200, 30));
        JPanel pGen = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pGen.add(btn_generate);
        pGen.add(new JLabel("  → lưu data_lab4\\B.pub"));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        root.add(pGen, gbc);

        JLabel lblMyKey = new JLabel("Bob public key:");
        lblMyKey.setPreferredSize(new Dimension(125, 22));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblMyKey, gbc);

        txt_mykey = new JTextArea(3, 48);
        txt_mykey.setLineWrap(true);
        txt_mykey.setEditable(false);
        JScrollPane spMyKey = new JScrollPane(txt_mykey);
        spMyKey.setPreferredSize(new Dimension(560, 62));
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.33;
        gbc.fill = GridBagConstraints.BOTH;
        root.add(spMyKey, gbc);

        btn_display = new JButton("Alice's Key Display");
        btn_display.setPreferredSize(new Dimension(200, 30));
        JPanel pDisp = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pDisp.add(btn_display);
        pDisp.add(new JLabel("  ← đọc data_lab4\\A.pub"));
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(pDisp, gbc);

        JLabel lblPeerKey = new JLabel("Alice public key:");
        lblPeerKey.setPreferredSize(new Dimension(125, 22));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblPeerKey, gbc);

        txt_peerkey = new JTextArea(3, 48);
        txt_peerkey.setLineWrap(true);
        txt_peerkey.setEditable(false);
        JScrollPane spPeerKey = new JScrollPane(txt_peerkey);
        spPeerKey.setPreferredSize(new Dimension(560, 62));
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.weightx = 1.0;
        gbc.weighty = 0.33;
        gbc.fill = GridBagConstraints.BOTH;
        root.add(spPeerKey, gbc);

        btn_secret = new JButton("Make Secret Key");
        btn_secret.setPreferredSize(new Dimension(200, 30));
        JPanel pSecretBtn = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pSecretBtn.add(btn_secret);
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(pSecretBtn, gbc);

        JLabel lblSecret = new JLabel("Shared secret:");
        lblSecret.setPreferredSize(new Dimension(125, 22));
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblSecret, gbc);

        txt_secret = new JTextArea(3, 48);
        txt_secret.setLineWrap(true);
        txt_secret.setEditable(false);
        JScrollPane spSecret = new JScrollPane(txt_secret);
        spSecret.setPreferredSize(new Dimension(560, 62));
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.weightx = 1.0;
        gbc.weighty = 0.33;
        gbc.fill = GridBagConstraints.BOTH;
        root.add(spSecret, gbc);

        JLabel lblFp = new JLabel("Vân tay SHA-256:");
        lblFp.setPreferredSize(new Dimension(125, 22));
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(lblFp, gbc);

        txt_fingerprint = new JTextField();
        txt_fingerprint.setEditable(false);
        txt_fingerprint.setPreferredSize(new Dimension(200, 28));
        JPanel pFp = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pFp.add(txt_fingerprint);
        pFp.add(new JLabel("  (so sánh với form bên kia: phải giống nhau)"));
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.weightx = 1.0;
        root.add(pFp, gbc);

        btn_encryptkey = new JButton("Encrypt Secret Key");
        btn_encryptkey.setPreferredSize(new Dimension(200, 30));
        JPanel pEncBtn = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pEncBtn.add(btn_encryptkey);
        pEncBtn.add(new JLabel("  → tạo khóa DES, lưu data_lab4\\B.txt"));
        gbc.gridx = 1;
        gbc.gridy = 8;
        gbc.weightx = 1.0;
        root.add(pEncBtn, gbc);

        JLabel lblDesKey = new JLabel("Khóa DES (HEX):");
        lblDesKey.setPreferredSize(new Dimension(125, 22));
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.weightx = 0;
        root.add(lblDesKey, gbc);

        txt_deskey = new JTextField();
        txt_deskey.setEditable(false);
        txt_deskey.setPreferredSize(new Dimension(200, 28));
        JPanel pDes = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pDes.add(txt_deskey);
        gbc.gridx = 1;
        gbc.gridy = 9;
        gbc.weightx = 1.0;
        root.add(pDes, gbc);

        lbl_status = new JLabel("Sẵn sàng.");
        lbl_status.setPreferredSize(new Dimension(560, 38));
        gbc.gridx = 1;
        gbc.gridy = 10;
        gbc.weightx = 1.0;
        root.add(lbl_status, gbc);

        btn_generate.addActionListener(e -> btn_generateActionPerformed());
        btn_display.addActionListener(e -> btn_displayActionPerformed());
        btn_secret.addActionListener(e -> btn_secretActionPerformed());
        btn_encryptkey.addActionListener(e -> btn_encryptkeyActionPerformed());

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
    }

    private void btn_generateActionPerformed() {
        try {
            PublicKey aliceKey = LocalExchange.loadPublicKey("A.pub");
            myKeys = CryptoUtil.generateDhKeyPair(aliceKey);
            LocalExchange.savePublicKey("B.pub", myKeys.getPublic());
            txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));
            txt_mykey.setCaretPosition(0);
            secret = null;
            txt_secret.setText("");
            txt_fingerprint.setText("");
            txt_deskey.setText("");
            lbl_status.setText("<html>Đã tạo khóa Bob, lưu " + LocalExchange.path("B.pub") + " "
                    + HistoryDao.tryInsert("Bob", "GENERATE_KEY", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "GENERATE_KEY", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_displayActionPerformed() {
        try {
            peerKey = LocalExchange.loadPublicKey("A.pub");
            txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
            txt_peerkey.setCaretPosition(0);
            lbl_status.setText("Đã đọc khóa công khai của Alice. "
                    + HistoryDao.tryInsert("Bob", "READ_A.PUB", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "READ_A.PUB", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_secretActionPerformed() {
        if (myKeys == null || peerKey == null) {
            JOptionPane.showMessageDialog(this, "Cần bấm Bob's Key Generate và Alice's Key Display trước.");
            return;
        }
        try {
            secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey);
            txt_secret.setText(CryptoUtil.toHex(secret));
            txt_secret.setCaretPosition(0);
            txt_fingerprint.setText(CryptoUtil.fingerprint(secret));
            lbl_status.setText("Bí mật chung " + secret.length + " byte. "
                    + HistoryDao.tryInsert("Bob", "MAKE_SECRET", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "MAKE_SECRET", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptkeyActionPerformed() {
        if (secret == null) {
            JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");
            return;
        }
        try {
            String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
            LocalExchange.saveText("B.txt", desKey);
            txt_deskey.setText(desKey);
            lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("B.txt") + " "
                    + HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Bob().setVisible(true));
    }
}