package com.demo.view;

import javax.swing.*;

public class BottonPanel extends JPanel {
    public JButton add;
    public JButton delete;
    public JButton update;

    public BottonPanel() {
        setLayout(null);
        setBounds(0, 0, 300, 50);
        add = new JButton("新增");
        add.setBounds(10, 10, 50, 25);
        add(add);
        delete = new JButton("删除");
        delete.setBounds(65, 10, 50, 25);
        add(delete);
        update = new JButton("修改");
        update.setBounds(120, 10, 50, 25);
        add(update);
        setFocusable(true);
        setVisible(true);
    }
}
