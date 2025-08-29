package com.demo.controller;

import com.demo.view.AddFrame;
import com.demo.view.BottonPanel;
import com.demo.view.EditFrame;
import com.demo.view.TablePanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class Controller {
    BottonPanel bottonPanel;
    EditFrame editFrame;
    TablePanel tablePanel;
    AddFrame addFrame;
    List<String[]> list;
    String[] update;

    public Controller(BottonPanel bottonPanel, EditFrame editFrame, TablePanel tablePanel, AddFrame addFrame) {
        this.bottonPanel = bottonPanel;
        this.editFrame = editFrame;
        this.tablePanel = tablePanel;
        this.addFrame = addFrame;
        init();
    }

    //初始化
    public void init() {
        reader();
        JButton add = bottonPanel.add;
        add.addActionListener(new AddButtonListener());
        JButton delete = bottonPanel.delete;
        delete.addActionListener(new DeleteButtonListener());
        JButton update = bottonPanel.update;
        update.addActionListener(new UpdateButtonListener());
        addFrame.saveBt.addActionListener(new AddBtListener());
        editFrame.saveBt.addActionListener(new EditBtListener());
        tableData();
    }

    //新增按钮
    class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            addFrame.zyCb.setSelectedIndex(0);
            addFrame.kcCb.setSelectedIndex(0);
            addFrame.bjCb.setSelectedIndex(0);
            addFrame.setVisible(true);
        }
    }

    //修改按钮
    class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (tablePanel.table.getSelectedRowCount() > 0) {
                String tbj = (String) tablePanel.table.getValueAt(tablePanel.table.getSelectedRow(), 0);
                String tzy = (String) tablePanel.table.getValueAt(tablePanel.table.getSelectedRow(), 1);
                String tkc = (String) tablePanel.table.getValueAt(tablePanel.table.getSelectedRow(), 2);
                editFrame.kcCb.setSelectedItem(tkc);
                editFrame.zyCb.setSelectedItem(tzy);
                editFrame.bjCb.setSelectedItem(tbj);
                for (String[] strings : list) {
                    String bj = strings[0];
                    String zy = strings[1];
                    String kc = strings[2];
                    boolean b = bj.equals(tbj) && zy.equals(tzy) && kc.equals(tkc);
                    if (b) {
                        update = strings;
                        break;
                    }
                }
                editFrame.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "请选择一行数据!");
            }
        }
    }

    //删除按钮
    class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String tbj = (String) tablePanel.table.getValueAt(tablePanel.table.getSelectedRow(), 0);
            String tzy = (String) tablePanel.table.getValueAt(tablePanel.table.getSelectedRow(), 1);
            String tkc = (String) tablePanel.table.getValueAt(tablePanel.table.getSelectedRow(), 2);
            for (String[] strings : list) {
                String bj = strings[0];
                String zy = strings[1];
                String kc = strings[2];
                boolean b = bj.equals(tbj) && zy.equals(tzy) && kc.equals(tkc);
                if (b) {
                    list.remove(new String[]{bj,zy,kc});
                }
            }
            writer();
            tableData();
        }
    }

    //新增界面保存按钮
    class AddBtListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String bj = (String) addFrame.bjCb.getSelectedItem();
            String kc = (String) addFrame.kcCb.getSelectedItem();
            String zy = (String) addFrame.zyCb.getSelectedItem();
            list.add(new String[]{bj, zy, kc});
            addFrame.setVisible(false);
            writer();
            tableData();
        }
    }

    //修改界面保存按钮
    class EditBtListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            update[0] = (String) editFrame.bjCb.getSelectedItem();
            update[1] = (String) editFrame.kcCb.getSelectedItem();
            update[2] = (String) editFrame.zyCb.getSelectedItem();
            editFrame.setVisible(false);
            writer();
            tableData();
        }
    }

    //读取文本
    void reader() {
        try {
            list = new ArrayList<>();
            BufferedReader bufferedReader = new BufferedReader(new FileReader("D:\\IdeaProject\\Demo\\20190710\\src\\a.txt"));
            String len = null;
            while ((len = bufferedReader.readLine()) != null) {
                list.add(len.split("~"));
            }
            bufferedReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //写入文本
    void writer() {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("D:\\IdeaProject\\Demo\\20190710\\src\\a.txt"));
            for (String[] strings : list) {
                bufferedWriter.write(strings[0] + "~" + strings[1] + "~" + strings[2]);
                bufferedWriter.newLine();
            }
            bufferedWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    //生成表格数据
    void tableData() {
        Vector<Vector> data = new Vector();
        for (String[] strings : list) {
            Vector row = new Vector();
            row.add(strings[0]);
            row.add(strings[1]);
            row.add(strings[2]);
            data.add(row);
        }
        Vector title = new Vector();
        title.add("班级");
        title.add("专业");
        title.add("课程");
        tablePanel.table.setModel(new DefaultTableModel(data, title));
    }
}
