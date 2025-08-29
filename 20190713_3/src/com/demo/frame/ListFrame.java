package com.demo.frame;

import javax.swing.*;
import java.awt.*;

/**
 * @author yindadaibiao
 * @date 2019-07-14
 */
public class ListFrame extends JFrame {
    public JButton jButton1;
    public JButton jButton2;
    public JButton jButton3;
    public JButton jButton4;

    public ListFrame() {
        setTitle("列表");
        setBounds(500, 200, 180, 120);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        Container contentPane = getContentPane();

        jButton1 = new JButton("课程管理");
        jButton1.setBounds(40, 20, 100, 20);
        contentPane.add(jButton1);

        jButton2 = new JButton("成绩管理");
        jButton2.setBounds(40, 60, 100, 20);
        contentPane.add(jButton2);


    }
}
