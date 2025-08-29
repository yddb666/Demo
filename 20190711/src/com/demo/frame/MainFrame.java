package com.demo.frame;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.NumberFormat;

public class MainFrame extends JFrame {
    public MainFrame() {
        //设置标题
        setTitle("打字系统");
        //设置位置大小
        setBounds(500, 200, 500, 600);
        //设置空布局
        //设置关闭按钮作用
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel jLabel = new JLabel();


        JTextArea receiveText = new JTextArea();
        receiveText.setEditable(false);
        String string = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("D:\\IdeaProject\\Demo\\20190711\\src\\a.txt"));
            String len = null;
            while ((len = bufferedReader.readLine()) != null) {
                string += len;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        receiveText.setText(string);


        JTextArea sendText = new JTextArea();
        JScrollPane recjsPane = new JScrollPane();
        recjsPane.setViewportView(receiveText);
        recjsPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        recjsPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        JScrollPane sendjsPane = new JScrollPane();
        sendjsPane.setViewportView(sendText);
        sendjsPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        sendjsPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);


        sendText.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                char[] chars = receiveText.getText().toCharArray();
                char[] a = sendText.getText().toCharArray();
                int b = 0;
                for (int i = 0; i < a.length && i < chars.length; i++) {
                    b += chars[i] == a[i] ? 1 : 0;
                }

                NumberFormat numberFormat = NumberFormat.getInstance();
                numberFormat.setMaximumFractionDigits(2);
                String result = numberFormat.format((float) b / (float) a.length * 100);
                System.out.println(result.equals("�"));
                System.out.println(result);

                String string =
                        "文章总长度:" + chars.length + "\r\n" +
                                "已输入:" + a.length + "\r\n" +
                                "正确:" + b + "\r\n" +
                                "正确率:" + (!result.equals("�") ? result : "100") + "%";
                jLabel.setText(string);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                char[] chars = receiveText.getText().toCharArray();
                char[] a = sendText.getText().toCharArray();
                int b = 0;
                for (int i = 0; i < a.length && i < chars.length; i++) {
                    b += chars[i] == a[i] ? 1 : 0;
                }

                NumberFormat numberFormat = NumberFormat.getInstance();
                numberFormat.setMaximumFractionDigits(2);
                String result = numberFormat.format((float) b / (float) a.length * 100);
                System.out.println(result.equals("�"));
                System.out.println(result);

                String string =
                        "文章总长度:" + chars.length + "\r\n" +
                                "已输入:" + a.length + "\r\n" +
                                "正确:" + b + "\r\n" +
                                "正确率:" + (!result.equals("�") ? result : "100") + "%";
                jLabel.setText(string);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });


        JPanel centerpJPanel = new JPanel();
        centerpJPanel.setLayout(new GridLayout(3, 1));
        centerpJPanel.add(recjsPane);
        centerpJPanel.add(sendjsPane);
        centerpJPanel.add(jLabel);

        getContentPane().add(centerpJPanel);
        //设置窗口不能最大化
        setResizable(false);
        //设置显示
        setVisible(true);

    }


    public static void main(String[] args) {
        new MainFrame();
    }
}
