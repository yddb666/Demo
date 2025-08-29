package com.demo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ChatGuiTest01 extends JFrame implements ActionListener {
    JTextField foreignIp;
    JTextField foreignPort;
    JTextField localIp;
    JTextField localPort;
    JTextArea receiveText;
    JTextArea sendText;
    JTextArea oldText;
    JButton send;
    JButton close;
    JButton clear;
    JButton wenjian;
    JButton linkbButton;
    ServerSocket serverSocket;
    Connection conn;
    PreparedStatement ps;
    ResultSet rs;

    public ChatGuiTest01() {
        setSize(700, 400);
        JPanel topp = new JPanel();
        String localIPS = null;
        try {
            localIPS = InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        JLabel l1 = new JLabel("远程IP");
        foreignIp = new JTextField(localIPS);

        JLabel l2 = new JLabel("远程端口");
        foreignPort = new JTextField("8080");

        JLabel l3 = new JLabel("本地IP");

        localIp = new JTextField(localIPS);
        JLabel l4 = new JLabel("本地端口");
        localPort = new JTextField("8081");
        linkbButton = new JButton("监听");
        linkbButton.addActionListener(this);
        topp.add(l1);
        topp.add(foreignIp);
        topp.add(l2);
        topp.add(foreignPort);
        topp.add(l3);
        topp.add(localIp);
        topp.add(l4);
        topp.add(localPort);
        topp.add(linkbButton);

        Container contentPanel = this.getContentPane();
        contentPanel.add(topp, BorderLayout.NORTH);
        receiveText = new JTextArea();
        sendText = new JTextArea();
        JScrollPane recjsPane = new JScrollPane();
        recjsPane.setViewportView(receiveText);
        recjsPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        recjsPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        JScrollPane sendjsPane = new JScrollPane();
        sendjsPane.setViewportView(sendText);
        sendjsPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        sendjsPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);


        JPanel centerpJPanel = new JPanel();
        centerpJPanel.setLayout(new GridLayout(2, 1));
        centerpJPanel.add(recjsPane);
        centerpJPanel.add(sendjsPane);
        contentPanel.add(centerpJPanel);

        send = new JButton("发送");
        wenjian = new JButton("聊天记录");
        close = new JButton("关闭");
        clear = new JButton("清除");
        send.addActionListener(this);
        wenjian.addActionListener(this);
        close.addActionListener(this);
        clear.addActionListener(this);

        JPanel botPanel = new JPanel();
        botPanel.setLayout(new GridLayout(1, 4));
        botPanel.add(send);
        botPanel.add(wenjian);
        botPanel.add(close);
        botPanel.add(clear);
        contentPanel.add(botPanel, BorderLayout.SOUTH);


        this.setVisible(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new ChatGuiTest01();

    }

    public void actionPerformed(ActionEvent arg0) {
        JButton button = (JButton) arg0.getSource();
        if (button.getActionCommand().equals("发送")) {

            try {
                System.out.println(foreignIp.getText() + "--" + foreignPort.getText());
                Socket socket = new Socket(foreignIp.getText(), Integer.parseInt(foreignPort.getText()));
                //输出流
                OutputStream os = socket.getOutputStream();//os是字节流
                OutputStreamWriter osw = new OutputStreamWriter(os);
                String dateString = (new Date()).toLocaleString();
                osw.write(dateString + "<>" + sendText.getText());
                try {
                    String sql = "INSERT INTO record (`localIp`, `foreignIp`, `content`, `date`, `status`) VALUES ( ?, ?, ?, ?, ?)";
                    conn = DBUtil.getConn();
                    ps = conn.prepareStatement(sql);
                    ps.setString(1, localIp.getText() + ":" + localPort.getText());
                    ps.setString(2, foreignIp.getText() + ":" + foreignPort.getText());
                    ps.setString(3, sendText.getText());
                    ps.setTimestamp(4, new Timestamp(new Date().getTime()));
                    ps.setInt(5, 0);
                    ps.executeUpdate();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
                sendText.setText("");
                osw.close();
                os.close();
                socket.close();
            } catch (Exception e) {

                e.printStackTrace();
            }

        } else if (button.getActionCommand().equals("清除")) {
            sendText.setText("");

        } else if (button.getActionCommand().equals("关闭")) {
            System.exit(0);
        } else if (button.getActionCommand().equals("监听")) {
            if (serverSocket == null || !serverSocket.isBound()) {
                Thread thread = new Thread(new Runnable() {
                    public void run() {
                        while (true)
                            accept();
                    }
                });
                thread.start();
                button.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(null, "对不起,端口被占用!");
            }


        } else if (button.getActionCommand().equals("聊天记录")) {
            JFrame jFrame = new JFrame();
            jFrame.setSize(600, 300);
            Container contentPane = jFrame.getContentPane();

            oldText = new JTextArea();
            oldText.setEnabled(false);
            oldText.setText("");
            JScrollPane recjsPane = new JScrollPane();
            recjsPane.setViewportView(oldText);
            recjsPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            recjsPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            contentPane.add(recjsPane);

            JComboBox comboBox = new JComboBox();
            try {
                String sql = "select foreignIp from record where localIp = ? GROUP BY foreignIp";
                conn = DBUtil.getConn();
                ps = conn.prepareStatement(sql);
                ps.setString(1, localIp.getText() + ":" + localPort.getText());
                rs = ps.executeQuery();
                System.out.println(localIp.getText() + ":" + localPort.getText());
                while (rs.next()) {
                    comboBox.addItem(rs.getString("foreignIp"));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            comboBox.addActionListener(l -> {
                String selectedItem = (String) ((JComboBox) l.getSource()).getSelectedItem();
                try {
                    String sql = "select * from record where localIp = ? and foreignIp = ? ORDER BY date asc";
                    conn = DBUtil.getConn();
                    ps = conn.prepareStatement(sql);
                    ps.setString(1, localIp.getText() + ":" + localPort.getText());
                    ps.setString(2, selectedItem);
                    rs = ps.executeQuery();
                    String str = "";
                    while (rs.next()) {
                        String oldLocalIp = rs.getString("localIp");
                        String oldForeignIp = rs.getString("foreignIp");
                        int status = rs.getInt("status");
                        String content = rs.getString("content");
                        String date = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date(rs.getTimestamp("date").getTime()));
                        str += ((status == 0) ? oldLocalIp : oldForeignIp) + "(" + date + ")\r\n" + content + "\r\n\r\n";
                    }
                    oldText.setText(str);
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            });
            contentPane.add(comboBox, BorderLayout.NORTH);
            jFrame.setVisible(true);
            jFrame.setLocationRelativeTo(null);
            jFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        }
    }

    public void accept() {
        try {
            int port = 0;
            port = Integer.parseInt(localPort.getText());
            serverSocket = new ServerSocket(port);
            Socket socket = serverSocket.accept();
            InputStream is = socket.getInputStream();
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);
            char c[] = new char[1024];
            int len = 0;
            String s = "";
            while ((len = br.read(c, 0, 1024)) > 0) {
                s = s + String.valueOf(c, 0, len);
            }
            String dateString = "";//(new Date()).toLocaleString();
            receiveText.setText(dateString + "<>" + s + "\r\n" + receiveText.getText());
            try {
                String sql = "INSERT INTO record (`localIp`, `foreignIp`, `content`, `date`, `status`) VALUES ( ?, ?, ?, ?, ?)";
                conn = DBUtil.getConn();
                ps = conn.prepareStatement(sql);
                ps.setString(1, localIp.getText() + ":" + localPort.getText());
                ps.setString(2, foreignIp.getText() + ":" + foreignPort.getText());
                ps.setString(3, s.split("<>")[1]);
                ps.setTimestamp(4, new Timestamp(new Date().getTime()));
                ps.setInt(5, 1);
                ps.executeUpdate();
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
            br.close();
            isr.close();
            is.close();
            socket.close();
            serverSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
