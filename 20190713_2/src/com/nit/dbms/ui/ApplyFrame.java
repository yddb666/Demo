package com.nit.dbms.ui;

import com.nit.dbms.dao.ApplyDao;
import com.nit.dbms.dao.GoodDao;
import com.nit.dbms.dao.ManageDao;
import com.nit.dbms.dao.WorkerDao;
import com.nit.dbms.pojo.Apply;
import com.nit.dbms.pojo.Item;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.Vector;

public class ApplyFrame extends JFrame {
    public JButton add;
    public JButton delete;
    public JButton update;
    public JButton allow;
    public JTable table;
    private GoodDao goodDao = new GoodDao();
    private ManageDao manageDao = new ManageDao();
    private WorkerDao workerDao = new WorkerDao();
    private ApplyDao applyDao = new ApplyDao();
    private Integer role;

    public ApplyFrame(String title, Integer role) {
        this.role = role;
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
                        Apply apply = edit.get();
                        applyDao.save(apply);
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
                Integer a_no = (Integer) table.getValueAt(table.getSelectedRow(), 0);
                applyDao.delete(a_no);
                showTable();
            }
        });
        jPanel1.add(delete);
        update = new JButton("修改");
        update.setBounds(120, 10, 50, 25);
        update.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer a_no = (Integer) table.getValueAt(table.getSelectedRow(), 0);
                Apply apply = applyDao.findOne(a_no);
                Edit edit = new Edit("修改");
                edit.set(apply);
                edit.setVisible(true);
                edit.jb1.addActionListener(new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        Apply apply1 = edit.get();
                        applyDao.update(apply1);
                        showTable();
                        edit.setVisible(false);
                    }
                });

            }
        });
        jPanel1.add(update);
        allow = new JButton("允许");
        allow.setBounds(175, 10, 50, 25);
        allow.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer g_no = (Integer) table.getValueAt(table.getSelectedRow(), 1);
                Integer num = (Integer) table.getValueAt(table.getSelectedRow(), 4);
                goodDao.updateNum(g_no,num);
                Integer a_no = (Integer) table.getValueAt(table.getSelectedRow(), 0);
                applyDao.delete(a_no);
                showTable();
            }
        });
        jPanel1.add(allow);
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
        vector.add("领用编号");
        vector.add("耗材序号");
        vector.add("员工序号");
        vector.add("管理人序号");
        vector.add("领用数");
        vector.add("领用申请");
        Vector<Vector> vectors = new Vector();
        List<Apply> list = applyDao.findAll();
        for (Apply apply : list) {
            Vector row = new Vector();
            row.add(apply.getA_no());
            row.add(apply.getG_no());
            row.add(apply.getW_no());
            row.add(apply.getM_no());
            row.add(apply.getA_number());
            row.add(apply.getA_a());
            vectors.add(row);
        }
        table.setModel(new DefaultTableModel(vectors, vector));
    }

    class Edit extends JFrame {

        public JButton jb1;
        JLabel jlb1, jlb2, jlb3, jlb4, jlb5, jlb6, jlb7;
        JTextField jtf4, jtf5;
        JComboBox jcb1, jcb2, jcb3;

        public Edit(String title) {
            int SwingX = 500;
            int SwingY = 500;
            JPanel jp1 = new JPanel();
            jp1.setBounds(0, 0, SwingX, SwingY);
            jp1.setLayout(null);
            // 设置显示大小及位置等属性
            Dimension screensize = Toolkit.getDefaultToolkit().getScreenSize();
            setBounds(screensize.width / 2 - SwingX / 2, screensize.height / 2 - SwingY / 2, SwingX, SwingY);
            setTitle(title);

            Container contentPane = getContentPane();

            jlb1 = new JLabel("领用编号");
            jlb1.setBounds(100, 50, 200, 25);
            jlb2 = new JLabel();
            jlb2.setBounds(200, 50, 200, 25);
            jp1.add(jlb1);
            jp1.add(jlb2);

            jlb3 = new JLabel("耗材序号");
            jlb3.setBounds(100, 100, 200, 25);
            jcb1 = new JComboBox();
            jcb1.setBounds(200, 100, 200, 25);
            jp1.add(jlb3);
            jp1.add(jcb1);

            jlb4 = new JLabel("员工序号");
            jlb4.setBounds(100, 150, 200, 25);
            jcb2 = new JComboBox();
            jcb2.setBounds(200, 150, 200, 25);
            jp1.add(jlb4);
            jp1.add(jcb2);

            jlb5 = new JLabel("管理人序号");
            jlb5.setBounds(100, 200, 200, 25);
            jcb3 = new JComboBox();
            jcb3.setBounds(200, 200, 200, 25);
            jp1.add(jlb5);
            jp1.add(jcb3);

            jlb6 = new JLabel("领用数");
            jlb6.setBounds(100, 250, 200, 25);
            jtf4 = new JTextField(15);
            jtf4.setBounds(200, 250, 200, 25);
            jp1.add(jlb6);
            jp1.add(jtf4);

            jlb7 = new JLabel("领用申请");
            jlb7.setBounds(100, 300, 200, 25);
            jtf5 = new JTextField(15);
            jtf5.setBounds(200, 300, 200, 25);
            jp1.add(jlb7);
            jp1.add(jtf5);

            jb1 = new JButton("保存");
            jb1.setBounds(200, 350, 100, 25);
            jp1.add(jb1);
            showComboBox();
            //设置布局管理器
            contentPane.add(jp1);

        }

        public Apply get() {
            Apply apply = new Apply();
            Integer a_no = null;
            try {
                a_no = Integer.parseInt(jlb2.getText());
            } catch (NumberFormatException e) {
            }
            apply.setA_no(a_no);
            Integer g_no = null;
            try {
                g_no = Integer.parseInt(((Item) jcb1.getSelectedItem()).value);
            } catch (NumberFormatException e) {
            }
            apply.setG_no(g_no);
            Integer w_no = null;
            try {
                w_no = Integer.parseInt(((Item) jcb2.getSelectedItem()).value);
            } catch (NumberFormatException e) {
            }
            apply.setW_no(w_no);
            Integer m_no = null;
            try {
                m_no = Integer.parseInt(((Item) jcb3.getSelectedItem()).value);
            } catch (NumberFormatException e) {
            }
            apply.setM_no(m_no);

            Integer a_number = null;
            try {
                a_number = Integer.parseInt(jtf4.getText());
            } catch (NumberFormatException e) {
            }
            apply.setA_number(a_number);
            String a_a = jtf5.getText();
            apply.setA_a(a_a);
            return apply;
        }

        public void set(Apply apply) {
            jlb2.setText(apply.getA_no() + "");
            for (int i = 0; i < jcb1.getItemCount(); i++) {
                if (((Item) jcb1.getItemAt(i)).value.equals(apply.getG_no() + "")) {
                    jcb1.setSelectedIndex(i);
                    break;
                }
            }
            for (int i = 0; i < jcb2.getItemCount(); i++) {
                if (((Item) jcb2.getItemAt(i)).value.equals(apply.getW_no() + "")) {
                    jcb2.setSelectedIndex(i);
                    break;
                }
            }
            for (int i = 0; i < jcb3.getItemCount(); i++) {
                if (((Item) jcb3.getItemAt(i)).value.equals(apply.getM_no() + "")) {
                    jcb3.setSelectedIndex(i);
                    break;
                }
            }
            jtf4.setText(apply.getA_number() + "");
            jtf5.setText(apply.getA_a());
        }

        public void showComboBox() {
            List<Item> good = goodDao.findItem();
            for (Item item : good) {
                jcb1.addItem(item);
            }
            List<Item> worker = workerDao.findItem();
            for (Item item : worker) {
                jcb2.addItem(item);
            }
            List<Item> manage = manageDao.findItem();
            for (Item item : manage) {
                jcb3.addItem(item);
            }
        }
    }

    public static void main(String[] args) {

    }
}
