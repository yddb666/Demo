package com.demo.controller;

import com.demo.frame.ListFrame;
import com.demo.frame.LoginFrame;
import com.demo.frame.MainFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;

public class Controller {
    LoginFrame loginFrame;
    ListFrame listFrame;
    MainFrame kcFrame;
    MainFrame cjFrame;
    MainFrame classFrame;
    MainFrame professionFrame;
    List<String> kcList;
    List<String> cjList;
    String kcPath = "kc.txt";
    String cjPath = "cj.txt";

    public Controller(LoginFrame loginFrame, ListFrame listFrame, MainFrame kcFrame, MainFrame cjFrame) {
        this.loginFrame = loginFrame;
        this.listFrame = listFrame;
        this.kcFrame = kcFrame;
        this.cjFrame = cjFrame;
        initLoginFrame();
        initListFrame();
        initKcFrame();
        initCjFrame();
    }

    void initCjFrame() {
        readerCj();
        showCjTable();
        cjFrame.add.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String value = JOptionPane.showInputDialog("请按照格式输入:课程-姓名-分数");
                cjList.add(value);
                writerCj();
                showCjTable();
            }
        });
        cjFrame.delete.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTable table = cjFrame.table;
                String kc = (String) table.getValueAt(table.getSelectedRow(), 0);
                String xm = (String) table.getValueAt(table.getSelectedRow(), 1);
                String fs = (String) table.getValueAt(table.getSelectedRow(), 2);
                cjList.remove(kc + "-" + xm + "-" + fs);
                writerCj();
                showCjTable();
            }
        });
        cjFrame.update.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTable table = cjFrame.table;
                String kc = (String) table.getValueAt(table.getSelectedRow(), 0);
                String xm = (String) table.getValueAt(table.getSelectedRow(), 1);
                String fs = (String) table.getValueAt(table.getSelectedRow(), 2);
                String value = JOptionPane.showInputDialog(null, "请按照格式输入:课程-姓名-分数", kc + "-" + xm + "-" + fs);
                cjList.remove(kc + "-" + xm + "-" + fs);
                cjList.add(value);
                writerCj();
                showCjTable();
            }
        });
    }

    void initKcFrame() {
        readerKc();
        showKcTable();
        kcFrame.add.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String kc = JOptionPane.showInputDialog("课程");
                kcList.add(kc);
                writerKc();
                showKcTable();
            }
        });
        kcFrame.delete.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTable table = kcFrame.table;
                String kc = (String) table.getValueAt(table.getSelectedRow(), 0);
                kcList.remove(kc);
                writerKc();
                showKcTable();
            }
        });
        kcFrame.update.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTable table = kcFrame.table;
                String tableValue = (String) table.getValueAt(table.getSelectedRow(), 0);
                String kc = JOptionPane.showInputDialog(null, "课程", tableValue);
                kcList.remove(tableValue);
                kcList.add(kc);
                writerKc();
                showKcTable();
            }
        });
    }


    void initListFrame() {
        listFrame.jButton1.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kcFrame.setVisible(true);
            }
        });
        listFrame.jButton2.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cjFrame.setVisible(true);
            }
        });
    }

    void initLoginFrame() {
        loginFrame.jButton.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = loginFrame.jTextField1.getText();
                String password = loginFrame.jTextField2.getText();

                if (username == null || username.trim().equals("")) {
                    JOptionPane.showMessageDialog(null, "账号不能为空");
                    return;
                }
                if (password == null || password.trim().equals("")) {
                    JOptionPane.showMessageDialog(null, "密码不能为空");
                    return;
                }

                if (username.equals("root") && password.equals("root")) {
                    JOptionPane.showMessageDialog(null, "登录成功");
                    loginFrame.setVisible(false);
                    listFrame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "账号或密码错误");
                }
            }
        });
    }


    void readerKc() {
        try {
            File file = new File(kcPath);
            if (!file.exists()) {
                file.createNewFile();
            }
            kcList = new ArrayList<>();
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String len = null;
            while ((len = bufferedReader.readLine()) != null) {
                kcList.add(len);
            }
            bufferedReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void writerKc() {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(kcPath));
            if (kcList != null && kcList.size() > 0) {
                for (String kc : kcList) {
                    bufferedWriter.write(kc);
                    bufferedWriter.newLine();
                }
            }
            bufferedWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    void showKcTable() {
        Vector vector = new Vector();
        vector.add("课程");
        Vector<Vector> vectors = new Vector();
        for (String kc : kcList) {
            Vector row = new Vector();
            row.add(kc);
            vectors.add(row);
        }
        kcFrame.table.setModel(new DefaultTableModel(vectors, vector));
    }

    void readerCj() {
        try {
            File file = new File(cjPath);
            if (!file.exists()) {
                file.createNewFile();
            }
            cjList = new ArrayList<>();
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String len = null;
            while ((len = bufferedReader.readLine()) != null) {
                cjList.add(len);
            }
            bufferedReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void writerCj() {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(cjPath));
            if (cjList != null && cjList.size() > 0) {
                for (String cj : cjList) {
                    bufferedWriter.write(cj);
                    bufferedWriter.newLine();
                }
            }
            bufferedWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void showCjTable() {
        Vector vector = new Vector();
        vector.add("课程");
        vector.add("姓名");
        vector.add("分数");
        Vector<Vector> vectors = new Vector();
        for (String cj : cjList) {
            Vector row = new Vector();
            row.addAll(Arrays.asList(cj.split("-")));
            vectors.add(row);
        }
        cjFrame.table.setModel(new DefaultTableModel(vectors, vector));
    }
}
