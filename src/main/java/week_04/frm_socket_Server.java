package week_04;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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

public class frm_socket_Server extends JFrame {

    private ServerWorker worker;

    private JTextField txt_port;
    private JButton btn_start;
    private JButton btn_stop;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Server() {
        initComponents();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
    }

    private void initComponents() {
        setTitle("Socket Server - DH + AES-GCM");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        root.add(lblTitle, gbc);

        JLabel lblPort = new JLabel("Port:");
        lblPort.setPreferredSize(new Dimension(45, 22));
        txt_port = new JTextField("12345");
        txt_port.setPreferredSize(new Dimension(100, 28));
        btn_start = new JButton("Start");
        btn_start.setPreferredSize(new Dimension(100, 30));
        btn_stop = new JButton("Stop");
        btn_stop.setPreferredSize(new Dimension(100, 30));

        JPanel pTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        pTop.add(lblPort);
        pTop.add(txt_port);
        pTop.add(btn_start);
        pTop.add(btn_stop);
        gbc.gridx = 0;
        gbc.gridy = 1;
        root.add(pTop, gbc);

        JLabel lblLog = new JLabel("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã");
        gbc.gridx = 0;
        gbc.gridy = 2;
        root.add(lblLog, gbc);

        txt_log = new JTextArea(12, 54);
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        JScrollPane spLog = new JScrollPane(txt_log);
        spLog.setPreferredSize(new Dimension(640, 260));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        root.add(spLog, gbc);

        lbl_status = new JLabel("Server chưa chạy.");
        lbl_status.setPreferredSize(new Dimension(640, 24));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        root.add(lbl_status, gbc);

        btn_start.addActionListener(e -> btn_startActionPerformed());
        btn_stop.addActionListener(e -> btn_stopActionPerformed());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (worker != null && worker.isRunning()) {
                    worker.stop();
                }
            }
        });

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
    }

    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    private void btn_startActionPerformed() {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            worker = new ServerWorker(port, this::log);
            worker.start();
            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);
            lbl_status.setText("Đang chạy ở cổng " + port + ". " + HistoryDao.tryInsert("Server", "START " + port, "SUCCESS"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_stopActionPerformed() {
        if (worker != null) {
            worker.stop();
        }
        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);
        lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }
}