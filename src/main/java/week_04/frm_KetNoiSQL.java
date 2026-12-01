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
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class frm_KetNoiSQL extends JFrame {

    private JTextField txt_server;
    private JTextField txt_port;
    private JTextField txt_database;
    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_test;
    private JButton btn_history;
    private JLabel lbl_status;

    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("KẾT NỐI MICROSOFT SQL SERVER", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(450, 34));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        root.add(lblTitle, gbc);

        gbc.gridwidth = 1;

        JLabel lblServer = new JLabel("Server:");
        lblServer.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        root.add(lblServer, gbc);

        txt_server = new JTextField("127.0.0.1");
        txt_server.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        root.add(txt_server, gbc);

        JLabel lblPort = new JLabel("Port:");
        lblPort.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        root.add(lblPort, gbc);

        txt_port = new JTextField("1433");
        txt_port.setPreferredSize(new Dimension(120, 28));
        JPanel pPort = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pPort.add(txt_port);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        root.add(pPort, gbc);

        JLabel lblDatabase = new JLabel("Database:");
        lblDatabase.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        root.add(lblDatabase, gbc);

        txt_database = new JTextField("LAB4_DHSocket");
        txt_database.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        root.add(txt_database, gbc);

        JLabel lblUser = new JLabel("User:");
        lblUser.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        root.add(lblUser, gbc);

        txt_user = new JTextField("lab4_user");
        txt_user.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.weightx = 1.0;
        root.add(txt_user, gbc);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setPreferredSize(new Dimension(100, 22));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0;
        root.add(lblPassword, gbc);

        txt_password = new JPasswordField();
        txt_password.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.weightx = 1.0;
        root.add(txt_password, gbc);

        btn_test = new JButton("Test Connection");
        btn_test.setPreferredSize(new Dimension(150, 30));
        btn_history = new JButton("Xem lịch sử");
        btn_history.setPreferredSize(new Dimension(130, 30));

        JPanel pButtons = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        pButtons.add(btn_test);
        pButtons.add(btn_history);
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.weightx = 1.0;
        root.add(pButtons, gbc);

        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setPreferredSize(new Dimension(450, 44));
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        root.add(lbl_status, gbc);

        btn_test.addActionListener(e -> btn_testActionPerformed());
        btn_history.addActionListener(e -> btn_historyActionPerformed());

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
    }

    private void btn_testActionPerformed() {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                    txt_user.getText().trim(), txt_password.getPassword());
            lbl_status.setText("<html>" + DbConfig.test() + "</html>");
        } catch (Exception ex) {
            DbConfig.clear();
            lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_historyActionPerformed() {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }
}