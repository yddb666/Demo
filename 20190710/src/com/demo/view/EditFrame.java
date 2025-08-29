package com.demo.view;

import javax.swing.*;
import java.util.Vector;

public class EditFrame extends JFrame {

    public JComboBox kcCb;

    public JComboBox zyCb;

    public JComboBox bjCb;

    public JButton saveBt;

    public EditFrame() {
        setTitle("编辑");
        setLayout(null);
        setBounds(100, 50, 200, 200);

        JPanel jPanel = new JPanel();
        jPanel.setLayout(null);
        jPanel.setBounds(0, 0, 200, 300);

        JLabel kc = new JLabel("课程:");
        kc.setBounds(20, 20, 50, 25);
        Vector kcVec = new Vector();
        kcVec.add("请选择");
        kcVec.add("高数");
        kcVec.add("英语");
        kcVec.add("思修");
        kcCb = new JComboBox(kcVec);
        kcCb.setBounds(60, 20, 130, 25);
        jPanel.add(kc);
        jPanel.add(kcCb);


        JLabel zy = new JLabel("专业:");
        zy.setBounds(20, 60, 50, 25);
        Vector zyVec = new Vector();
        zyVec.add("请选择");
        zyVec.add("计算机");
        zyVec.add("通讯");
        zyCb = new JComboBox(zyVec);
        zyCb.setBounds(60, 60, 130, 25);
        jPanel.add(zy);
        jPanel.add(zyCb);


        JLabel bj = new JLabel("班级:");
        bj.setBounds(20, 100, 50, 25);
        Vector bjVec = new Vector();
        bjVec.add("请选择");
        bjVec.add("计算机1班");
        bjVec.add("计算机2班");
        bjVec.add("计算机3班");
        bjVec.add("通讯1班");
        bjVec.add("通讯2班");
        bjCb = new JComboBox(bjVec);
        bjCb.setBounds(60, 100, 130, 25);
        jPanel.add(bj);
        jPanel.add(bjCb);


        saveBt = new JButton("保存");
        saveBt.setBounds(50, 140, 100, 25);
        add(saveBt);

        add(jPanel);

        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
    }
}
