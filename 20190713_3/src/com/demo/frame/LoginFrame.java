package com.demo.frame;

import javax.swing.*;
import java.awt.*;

/**
 * @author yindadaibiao
 * @date 2019-07-14
 */
public class LoginFrame extends JFrame {
    public JTextField jTextField1;
    public JTextField jTextField2;
    public JButton jButton;

    public LoginFrame() {
        setTitle("登录");
        setBounds(500, 200, 180, 160);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        Container contentPane = getContentPane();
        JLabel jLabel1 = new JLabel("账号:");
        jLabel1.setBounds(20, 20, 50, 20);
        contentPane.add(jLabel1);
        jTextField1 = new JTextField();
        jTextField1.setBounds(60, 20, 100, 20);
        contentPane.add(jTextField1);
        JLabel jLabel2 = new JLabel("密码:");
        jLabel2.setBounds(20, 60, 50, 20);
        contentPane.add(jLabel2);
        jTextField2 = new JTextField();
        jTextField2.setBounds(60, 60, 100, 20);
        contentPane.add(jTextField2);
        jButton = new JButton("登录");
        jButton.setBounds(40, 100, 100, 20);
        contentPane.add(jButton);
        setVisible(true);
       /* //创建主窗口对象
        MainJFrame mainJFrame = new MainJFrame();
        //设置登录按钮触发事件
        jButton.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //获取输入的账号
                String username = jTextField1.getText();
                //获取输入的密码
                String password = jTextField2.getText();
                if (username == null || username.trim().equals("")) {
                    JOptionPane.showMessageDialog(null, "账号不能为空");
                    return;
                }
                if (password == null || password.trim().equals("")) {
                    JOptionPane.showMessageDialog(null, "密码不能为空");
                    return;
                }

                if (username.equals("admin") && password.equals("admin")) {
                    JOptionPane.showMessageDialog(null, "登录成功");
                    setVisible(false);
                    mainJFrame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "账号或密码错误");
                }
            }
        });*/
    }
}
