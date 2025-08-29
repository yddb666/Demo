package com.demo.frame;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public JButton add;
    public JButton delete;
    public JButton update;
    public JTable table;

    public MainFrame(String title) {
        setTitle(title);
        setBounds(500, 200, 500, 550);
        setLayout(null);
        Container contentPane = getContentPane();
        JPanel jPanel1 = new JPanel();
        jPanel1.setLayout(null);
        jPanel1.setBounds(0, 0, 300, 50);
        add = new JButton("新增");
        add.setBounds(10, 10, 50, 25);
        jPanel1.add(add);
        delete = new JButton("删除");
        delete.setBounds(65, 10, 50, 25);
        jPanel1.add(delete);
        update = new JButton("修改");
        update.setBounds(120, 10, 50, 25);
        jPanel1.add(update);
        jPanel1.setFocusable(true);
        jPanel1.setVisible(true);

        JPanel jPanel2 = new JPanel();
        jPanel2.setBounds(0, 50, 500, 500);
        table = new JTable();
        table.getTableHeader().setPreferredSize(new Dimension(0, 45));
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setResizingAllowed(false);
        table.setRowHeight(35);
        table.setShowGrid(true);
        table.setCellSelectionEnabled(true);
        ListSelectionModel selectionModel = table.getSelectionModel();
        selectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane jsp = new JScrollPane(table);
        jPanel2.add(jsp);

        contentPane.add(jPanel1);
        contentPane.add(jPanel2);
        setResizable(false);


    }

}
