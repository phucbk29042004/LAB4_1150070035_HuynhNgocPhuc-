package week_04;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.Socket;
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

public class frm_socket_Client extends JFrame {

    private SocketProtocol.Channel channel;

    private JTextField txt_host;
    private JTextField txt_port;
    private JButton btn_connect;
    private JButton btn_disconnect;
    private JTextArea txt_message;
    private JButton btn_send;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Client() {
        initComponents();
        setLocationRelativeTo(null);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    private void initComponents() {
        setTitle("Socket Client - DH + AES-GCM");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        root.add(lblTitle, gbc);

        JLabel lblHost = new JLabel("Server IP:");
        lblHost.setPreferredSize(new Dimension(65, 22));
        txt_host = new JTextField("127.0.0.1");
        txt_host.setPreferredSize(new Dimension(150, 28));
        JLabel lblPort = new JLabel("Port:");
        lblPort.setPreferredSize(new Dimension(35, 22));
        txt_port = new JTextField("12345");
        txt_port.setPreferredSize(new Dimension(80, 28));
        btn_connect = new JButton("Connect");
        btn_connect.setPreferredSize(new Dimension(110, 30));
        btn_disconnect = new JButton("Disconnect");
        btn_disconnect.setPreferredSize(new Dimension(120, 30));

        JPanel pConn = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        pConn.add(lblHost);
        pConn.add(txt_host);
        pConn.add(lblPort);
        pConn.add(txt_port);
        pConn.add(btn_connect);
        pConn.add(btn_disconnect);
        gbc.gridx = 0;
        gbc.gridy = 1;
        root.add(pConn, gbc);

        JLabel lblMsg = new JLabel("Thông điệp:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        root.add(lblMsg, gbc);

        txt_message = new JTextArea(3, 54);
        txt_message.setLineWrap(true);
        JScrollPane spMsg = new JScrollPane(txt_message);
        spMsg.setPreferredSize(new Dimension(640, 75));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weighty = 0.35;
        gbc.fill = GridBagConstraints.BOTH;
        root.add(spMsg, gbc);

        btn_send = new JButton("Send to Server");
        btn_send.setPreferredSize(new Dimension(160, 30));
        JPanel pSend = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pSend.add(btn_send);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        root.add(pSend, gbc);

        JLabel lblLog = new JLabel("Nhật ký phía Client:");
        gbc.gridx = 0;
        gbc.gridy = 5;
        root.add(lblLog, gbc);

        txt_log = new JTextArea(6, 54);
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        JScrollPane spLog = new JScrollPane(txt_log);
        spLog.setPreferredSize(new Dimension(640, 140));
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weighty = 0.65;
        gbc.fill = GridBagConstraints.BOTH;
        root.add(spLog, gbc);

        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setPreferredSize(new Dimension(640, 24));
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        root.add(lbl_status, gbc);

        btn_connect.addActionListener(e -> btn_connectActionPerformed());
        btn_send.addActionListener(e -> btn_sendActionPerformed());
        btn_disconnect.addActionListener(e -> btn_disconnectActionPerformed());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (Exception ignored) {
                    }
                    channel = null;
                }
            }
        });

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
    }

    private void btn_connectActionPerformed() {
        try {
            String host = txt_host.getText().trim();
            int port = Integer.parseInt(txt_port.getText().trim());
            Socket socket = new Socket(host, port);
            channel = SocketProtocol.client(socket);
            txt_log.append("Đã kết nối " + host + ":" + port + " | vân tay khóa AES = " + channel.keyFingerprint() + "\n");
            btn_connect.setEnabled(false);
            btn_send.setEnabled(true);
            btn_disconnect.setEnabled(true);
            lbl_status.setText("Đã kết nối. " + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" + port, "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "CONNECT", "FAIL");
            JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_sendActionPerformed() {
        String message = txt_message.getText();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp.");
            return;
        }
        try {
            String ciphertext = channel.send(message);
            txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n");
            lbl_status.setText("Đã gửi " + message.length() + " ký tự. " + HistoryDao.tryInsert("Client", "SEND", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "SEND", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_disconnectActionPerformed() {
        try {
            channel.close();
        } catch (Exception ex) {
        }
        channel = null;
        txt_log.append("Đã ngắt kết nối.\n");
        btn_connect.setEnabled(true);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
        lbl_status.setText("Đã ngắt kết nối. " + HistoryDao.tryInsert("Client", "DISCONNECT", "SUCCESS"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }
}