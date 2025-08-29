package com.nit.dbms.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu extends JFrame {
    private static final long serialVersionUID = 1L;
    // 程序主框架
    private JFrame jFrame;
    // 按钮面板，四个
    private JPanel jpOne, jpTwo, jpThr, jpFour;
    // 查询按钮
    private JButton jButtonStudent, jButtonClass, jButtonCourse, jButtonGrade;
    Integer role = 0;

    public Menu(Integer role) {
        this.role = role;
        jpOne = new JPanel();
        jpTwo = new JPanel();
        jpThr = new JPanel();
        jpFour = new JPanel();
        jButtonStudent = new JButton("申请管理");
        jButtonStudent.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ApplyFrame("申请管理", role);
            }
        });
        if (role == 1) {
            jButtonClass = new JButton("库存管理");
            jButtonClass.addActionListener(new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new GoodFrame("库存管理");
                }
            });
        } else {
            jButtonClass = new JButton("");
        }
        jButtonCourse = new JButton("");
        jButtonGrade = new JButton("");
        // 设置按钮大小
        Dimension preferredSize = new Dimension(160, 150);
        jButtonStudent.setPreferredSize(preferredSize);
        jButtonClass.setPreferredSize(preferredSize);
        jButtonCourse.setPreferredSize(preferredSize);
        jButtonGrade.setPreferredSize(preferredSize);
        jpOne.add(jButtonStudent);
        jpTwo.add(jButtonClass);
        jpThr.add(jButtonCourse);
        jpFour.add(jButtonGrade);
        // 定义主界面框架
        jFrame = new JFrame("耗材管理系统");
        // 设置显示大小及位置等属性
        Dimension screensize = Toolkit.getDefaultToolkit().getScreenSize();
        int SwingX = 400;
        int SwingY = 400;
        jFrame.setBounds(screensize.width / 2 - SwingX / 2, screensize.height / 2 - SwingY / 2, SwingX, SwingY);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(15, 5, 5, 5));
        jFrame.setContentPane(contentPane);
        //设置布局管理器
        contentPane.setLayout(new GridLayout(2, 2));
        contentPane.add(jpOne);
        contentPane.add(jpTwo);
        contentPane.add(jpThr);
        contentPane.add(jpFour);
        jFrame.setResizable(false);
        jFrame.setVisible(true);

        // 查询消息按钮单击事件
        jButtonStudent.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 单击触发事件
                try {
                    // new Student();
                } catch (Exception en) {
                    en.printStackTrace();
                }
            }
        });

    }

}
