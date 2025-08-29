package com.nit.dbms.ui;

import com.nit.dbms.dao.GoodDao;
import com.nit.dbms.pojo.Good;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.Vector;

public class GoodFrame extends JFrame {
    public JButton add;
    public JButton delete;
    public JButton update;
    public JTable table;
    private GoodDao goodDao = new GoodDao();

    public GoodFrame(String title) {
        setTitle(title);
        setBounds(500, 200, 500, 550);
        setLayout(null);
        Container contentPane = getContentPane();
        JPanel jPanel1 = new JPanel();
        jPanel1.setLayout(null);
        jPanel1.setBounds(0, 0, 300, 50);
        add = new JButton("新增");
        add.setBounds(10, 10, 50, 25);
        add.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Edit edit = new Edit("新增");
                edit.setVisible(true);
                edit.jb1.addActionListener(new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        Good good = edit.get();
                        goodDao.save(good);
                        showTable();
                        edit.setVisible(false);
                    }
                });
            }
        });
        jPanel1.add(add);
        delete = new JButton("删除");
        delete.setBounds(65, 10, 50, 25);
        delete.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer g_no = (Integer) table.getValueAt(table.getSelectedRow(), 0);
                goodDao.delete(g_no);
                showTable();
            }
        });
        jPanel1.add(delete);
        update = new JButton("修改");
        update.setBounds(120, 10, 50, 25);
        update.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer g_no = (Integer) table.getValueAt(table.getSelectedRow(), 0);
                Good good = goodDao.findOne(g_no);
                Edit edit = new Edit("修改");
                edit.set(good);
                edit.setVisible(true);
                edit.jb1.addActionListener(new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        Good good1 = edit.get();
                        goodDao.update(good1);
                        showTable();
                        edit.setVisible(false);
                    }
                });

            }
        });
        jPanel1.add(update);
        jPanel1.setFocusable(true);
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
        showTable();
        setResizable(false);
        setVisible(true);
    }

    void showTable() {
        Vector vector = new Vector();
        vector.add("耗材序号");
        vector.add("耗材名称");
        vector.add("库存");
        vector.add("耗材编号");
        Vector<Vector> vectors = new Vector();
        List<Good> list = goodDao.findAll();
        for (Good good : list) {
            Vector row = new Vector();
            row.add(good.getG_no());
            row.add(good.getG_name());
            row.add(good.getG_stock());
            row.add(good.getG_id());
            vectors.add(row);
        }
        table.setModel(new DefaultTableModel(vectors, vector));
    }

    class Edit extends JFrame {
        public JButton jb1;
        JLabel jlb1, jlb2, jlb3, jlb4, jlb5;
        JTextField jtf1, jtf2, jtf3;

        public Edit(String title) {
            int SwingX = 500;
            int SwingY = 400;
            JPanel jp1 = new JPanel();
            jp1.setBounds(0, 0, SwingX, SwingY);
            jp1.setLayout(null);
            // 设置显示大小及位置等属性
            Dimension screensize = Toolkit.getDefaultToolkit().getScreenSize();
            setBounds(screensize.width / 2 - SwingX / 2, screensize.height / 2 - SwingY / 2, SwingX, SwingY);
            setTitle(title);

            Container contentPane = getContentPane();

            jlb1 = new JLabel("耗材序号");
            jlb1.setBounds(100, 50, 200, 25);
            jlb2 = new JLabel();
            jlb2.setBounds(200, 50, 200, 25);
            jp1.add(jlb1);
            jp1.add(jlb2);

            jlb3 = new JLabel("耗材名称");
            jlb3.setBounds(100, 100, 200, 25);
            jtf1 = new JTextField(15);
            jtf1.setBounds(200, 100, 200, 25);
            jp1.add(jlb3);
            jp1.add(jtf1);

            jlb4 = new JLabel("库存");
            jlb4.setBounds(100, 150, 200, 25);
            jtf2 = new JTextField(15);
            jtf2.setBounds(200, 150, 200, 25);
            jp1.add(jlb4);
            jp1.add(jtf2);

            jlb5 = new JLabel("耗材编号");
            jlb5.setBounds(100, 200, 200, 25);
            jtf3 = new JTextField(15);
            jtf3.setBounds(200, 200, 200, 25);
            jp1.add(jlb5);
            jp1.add(jtf3);

            jb1 = new JButton("保存");
            jb1.setBounds(200, 250, 100, 25);
            jp1.add(jb1);

            //设置布局管理器
            contentPane.add(jp1);

        }

        public Good get() {

            Integer g_no = null;
            try {
                g_no = Integer.parseInt(jlb2.getText());
            } catch (NumberFormatException e) {
            }
            String g_name = jtf1.getText();

            Integer g_stock = null;
            try {
                g_stock = Integer.parseInt(jtf2.getText());
            } catch (NumberFormatException e) {
            }

            Integer g_id = null;
            try {
                g_id = Integer.parseInt(jtf3.getText());
            } catch (NumberFormatException e) {

            }
            Good good = new Good();
            good.setG_id(g_id);
            good.setG_stock(g_stock);
            good.setG_name(g_name);
            good.setG_no(g_no);
            return good;
        }

        public void set(Good good) {
            jlb2.setText(good.getG_no() + "");
            jtf1.setText(good.getG_name());
            jtf2.setText(good.getG_stock() + "");
            jtf3.setText(good.getG_id() + "");
        }
    }

    public static void main(String[] args) {
        GoodFrame goodFrame = new GoodFrame("");
        goodFrame.setVisible(true);
        Edit edit = goodFrame.new Edit("添加");
    }
}
