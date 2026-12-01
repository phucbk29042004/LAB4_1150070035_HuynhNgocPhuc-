package week_04;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class frm_Menu extends JFrame {

    private JButton btn_alice;
    private JButton btn_bob;
    private JButton btn_descs;
    private JButton btn_server;
    private JButton btn_client;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 4 - Diffie-Hellman và Socket");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(18, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("LAB 4 - DIFFIE-HELLMAN VÀ TCP SOCKET");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setPreferredSize(new Dimension(640, 38));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        root.add(lblTitle, gbc);

        JLabel lblSub = new JLabel("Chọn form cần mở (có thể mở nhiều form cùng lúc):");
        lblSub.setPreferredSize(new Dimension(640, 22));
        gbc.gridx = 0;
        gbc.gridy = 1;
        root.add(lblSub, gbc);

        btn_alice = createMenuButton("4.1 Alice");
        btn_bob = createMenuButton("4.1 Bob");
        btn_descs = createMenuButton("4.1 DESCS");
        btn_server = createMenuButton("4.2 Socket Server");
        btn_client = createMenuButton("4.2 Socket Client");
        btn_sql = createMenuButton("Kết nối SQL Server");
        btn_history = createMenuButton("Xem lịch sử");

        JPanel pGrid = new JPanel(new GridLayout(3, 3, 12, 10));
        pGrid.add(btn_alice);
        pGrid.add(btn_bob);
        pGrid.add(btn_descs);
        pGrid.add(btn_server);
        pGrid.add(btn_client);
        pGrid.add(btn_sql);
        pGrid.add(btn_history);
        pGrid.add(new JLabel());
        pGrid.add(new JLabel());

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 4, 4, 4);
        root.add(pGrid, gbc);

        btn_alice.addActionListener(e -> new frm_Alice().setVisible(true));
        btn_bob.addActionListener(e -> new frm_Bob().setVisible(true));
        btn_descs.addActionListener(e -> new frm_DESCS().setVisible(true));
        btn_server.addActionListener(e -> new frm_socket_Server().setVisible(true));
        btn_client.addActionListener(e -> new frm_socket_Client().setVisible(true));
        btn_sql.addActionListener(e -> new frm_KetNoiSQL().setVisible(true));
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(200, 30));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}