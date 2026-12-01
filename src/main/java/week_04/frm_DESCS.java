package week_04;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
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

public class frm_DESCS extends JFrame {

    private JTextField txt_key;
    private JButton btn_alicekey;
    private JButton btn_bobkey;
    private JTextArea txt_plaintext;
    private JTextArea txt_ciphertext;
    private JButton btn_encrypt;
    private JButton btn_decrypt;
    private JButton btn_save;
    private JButton btn_open;
    private JLabel lbl_status;

    public frm_DESCS() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("DESCS - DES với khóa Diffie-Hellman");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("MÃ HÓA DES BẰNG KHÓA CHUNG DIFFIE-HELLMAN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        root.add(lblTitle, gbc);

        gbc.gridwidth = 1;

        JLabel lblKey = new JLabel("Key (HEX):");
        lblKey.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        root.add(lblKey, gbc);

        txt_key = new JTextField();
        txt_key.setPreferredSize(new Dimension(200, 28));
        btn_alicekey = new JButton("Open Alice's Key");
        btn_alicekey.setPreferredSize(new Dimension(160, 30));
        btn_bobkey = new JButton("Open Bob's Key");
        btn_bobkey.setPreferredSize(new Dimension(160, 30));

        JPanel pKey = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        pKey.add(txt_key);
        pKey.add(btn_alicekey);
        pKey.add(btn_bobkey);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        root.add(pKey, gbc);

        JLabel lblPlain = new JLabel("Plaintext:");
        lblPlain.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblPlain, gbc);

        txt_plaintext = new JTextArea(3, 50);
        txt_plaintext.setLineWrap(true);
        JScrollPane spPlain = new JScrollPane(txt_plaintext);
        spPlain.setPreferredSize(new Dimension(560, 80));
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.5;
        gbc.fill = GridBagConstraints.BOTH;
        root.add(spPlain, gbc);

        JLabel lblCipher = new JLabel("Ciphertext:");
        lblCipher.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblCipher, gbc);

        txt_ciphertext = new JTextArea(3, 50);
        txt_ciphertext.setLineWrap(true);
        JScrollPane spCipher = new JScrollPane(txt_ciphertext);
        spCipher.setPreferredSize(new Dimension(560, 80));
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        gbc.weighty = 0.5;
        gbc.fill = GridBagConstraints.BOTH;
        root.add(spCipher, gbc);

        btn_encrypt = new JButton("Encrypt");
        btn_encrypt.setPreferredSize(new Dimension(100, 30));
        btn_decrypt = new JButton("Decrypt");
        btn_decrypt.setPreferredSize(new Dimension(100, 30));
        btn_save = new JButton("Save to File");
        btn_save.setPreferredSize(new Dimension(130, 30));
        btn_open = new JButton("Open File");
        btn_open.setPreferredSize(new Dimension(120, 30));

        JPanel pActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        pActions.add(btn_encrypt);
        pActions.add(btn_decrypt);
        pActions.add(btn_save);
        pActions.add(btn_open);
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.weightx = 1.0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(pActions, gbc);

        lbl_status = new JLabel("Bấm Open Alice's Key hoặc Open Bob's Key.");
        lbl_status.setPreferredSize(new Dimension(560, 36));
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.weightx = 1.0;
        root.add(lbl_status, gbc);

        btn_alicekey.addActionListener(e -> btn_alicekeyActionPerformed());
        btn_bobkey.addActionListener(e -> btn_bobkeyActionPerformed());
        btn_encrypt.addActionListener(e -> btn_encryptActionPerformed());
        btn_decrypt.addActionListener(e -> btn_decryptActionPerformed());
        btn_save.addActionListener(e -> btn_saveActionPerformed());
        btn_open.addActionListener(e -> btn_openActionPerformed());

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
    }

    private void btn_alicekeyActionPerformed() {
        try {
            txt_key.setText(LocalExchange.loadText("A.txt"));
            lbl_status.setText("Đã nạp khóa DES của Alice từ A.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_bobkeyActionPerformed() {
        try {
            txt_key.setText(LocalExchange.loadText("B.txt"));
            lbl_status.setText("Đã nạp khóa DES của Bob từ B.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptActionPerformed() {
        String plaintext = txt_plaintext.getText();
        try {
            txt_ciphertext.setText(CryptoUtil.encryptDes(plaintext, txt_key.getText()));
            lbl_status.setText("Đã mã hóa DES. " + HistoryDao.tryInsert("DESCS", "ENCRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "ENCRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed() {
        try {
            txt_plaintext.setText(CryptoUtil.decryptDes(txt_ciphertext.getText(), txt_key.getText()));
            lbl_status.setText("Đã giải mã DES. " + HistoryDao.tryInsert("DESCS", "DECRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "DECRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại (sai khóa hoặc bản mã hỏng): " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed() {
        String path = FileTextIO.saveText(this, txt_ciphertext, "descs_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu: " + path);
        }
    }

    private void btn_openActionPerformed() {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở: " + path);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_DESCS().setVisible(true));
    }
}