import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/**
 * @author yindadaibiao
 * @date 2019-07-14
 */
public class MainJFrame extends JFrame {
    String classPath = "D:\\IdeaProject\\Demo\\20190713\\src\\class.txt";
    String studentPath = "D:\\IdeaProject\\Demo\\20190713\\src\\student.txt";

    public MainJFrame() {
        //设置标题
        setTitle("学生成绩管理系统");
        //设置位置大小
        setBounds(500, 200, 500, 500);
        //设置空布局
        setLayout(null);
        //创建标签对象
        JTabbedPane jTabbedPane = new JTabbedPane();
        //设置大小
        jTabbedPane.setBounds(0, 0, 500, 500);
        //添加标签
        jTabbedPane.addTab("课程管理", classTab());
        jTabbedPane.addTab("学生管理", studentTab());
        //获取窗体对象
        Container contentPane = getContentPane();
        //添加标签对象
        contentPane.add(jTabbedPane);
        //设置关闭按钮作用
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置窗口不能最大化
        setResizable(false);
    }


    public JPanel classTab() {
        JPanel jPanel = new JPanel();
        //创建表格对象
        JTable jTable = new JTable();
        //设置表格头大小
        jTable.getTableHeader().setPreferredSize(new Dimension(0, 45));
        //设置行高
        jTable.setRowHeight(35);
        //设置是否能选中单元格
        jTable.setCellSelectionEnabled(true);
        //设置行选中模式
        jTable.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //创建显示对象
        JScrollPane jScrollPane = new JScrollPane(jTable);
        //设置表格头数据
        Vector vector = new Vector();
        vector.add("课程");
        //设置表格数据
        Vector<Vector> data = new Vector();
        for (String string : readerClass()) {
            Vector row = new Vector();
            row.add(string);
            data.add(row);
        }
        //将数据设置进表格
        jTable.setModel(new DefaultTableModel(data, vector));

        //创建按钮
        JButton jButton1 = new JButton("新增");
        JButton jButton2 = new JButton("修改");
        JButton jButton3 = new JButton("删除");
        //设置按钮触发事件
        jButton1.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //获取新输入的值
                String string = JOptionPane.showInputDialog(null, "课程", "新增", JOptionPane.OK_CANCEL_OPTION);
                if (string != null && !string.trim().equals("")) {
                    List<String> list = readerClass();
                    list.add(string);
                    writerClass(list);
                    Vector vector = new Vector();
                    vector.add("课程");
                    //设置表格数据
                    Vector<Vector> data = new Vector();
                    for (String s : list) {
                        Vector row = new Vector();
                        row.add(s);
                        data.add(row);
                    }
                    //将数据设置进表格
                    jTable.setModel(new DefaultTableModel(data, vector));
                }
            }
        });
        jButton2.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //获取选中的值
                String tableValue = (String) jTable.getValueAt(jTable.getSelectedRow(), 0);
                //获取新输入的值
                String string = (String) JOptionPane.showInputDialog(null, "课程", "修改", JOptionPane.OK_CANCEL_OPTION, null, null, tableValue);
                if (string != null && !string.trim().equals("")) {
                    List<String> list = readerClass();
                    for (String s : list) {
                        if (s.equals(tableValue)) {
                            list.remove(s);
                            break;
                        }
                    }
                    list.add(string);
                    writerClass(list);
                    Vector vector = new Vector();
                    vector.add("课程");
                    //设置表格数据
                    Vector<Vector> data = new Vector();
                    for (String s : list) {
                        Vector row = new Vector();
                        row.add(s);
                        data.add(row);
                    }
                    //将数据设置进表格
                    jTable.setModel(new DefaultTableModel(data, vector));
                }
            }
        });
        jButton3.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //获取选中的值
                String tableValue = (String) jTable.getValueAt(jTable.getSelectedRow(), 0);
                List<String> list = readerClass();
                for (String s : list) {
                    if (s.equals(tableValue)) {
                        list.remove(s);
                        break;
                    }
                }
                writerClass(list);
                Vector vector = new Vector();
                vector.add("课程");
                //设置表格数据
                Vector<Vector> data = new Vector();
                for (String s : list) {
                    Vector row = new Vector();
                    row.add(s);
                    data.add(row);
                }
                //将数据设置进表格
                jTable.setModel(new DefaultTableModel(data, vector));
            }
        });
        //添加到容器中
        jPanel.add(jButton1);
        jPanel.add(jButton2);
        jPanel.add(jButton3);
        jPanel.add(jScrollPane);
        return jPanel;
    }

    public JPanel studentTab() {
        JPanel jPanel = new JPanel();
        //创建表格对象
        JTable jTable = new JTable();
        //设置表格头大小
        jTable.getTableHeader().setPreferredSize(new Dimension(0, 45));
        //设置行高
        jTable.setRowHeight(35);
        //设置是否能选中单元格
        jTable.setCellSelectionEnabled(true);
        //设置行选中模式
        jTable.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //创建显示对象
        JScrollPane jScrollPane = new JScrollPane(jTable);
        //设置表格头数据
        Vector vector = new Vector();
        vector.add("学生");
        vector.add("课程");
        vector.add("分数");

        //创建按钮
        JButton jButton1 = new JButton("新增");
        JButton jButton2 = new JButton("修改");
        JButton jButton3 = new JButton("删除");
        //设置按钮触发事件
        jButton1.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame jFrame = new JFrame();
                jFrame.setTitle("新增");
                jFrame.setLayout(null);
                jFrame.setBounds(100, 50, 200, 200);
                JPanel jPanel = new JPanel();
                jPanel.setLayout(null);
                jPanel.setBounds(0, 0, 200, 300);
                JLabel jLabel1 = new JLabel("学生");
                jLabel1.setBounds(20, 20, 50, 25);
                JTextArea jTextArea1 = new JTextArea();
                jTextArea1.setBounds(60, 20, 130, 25);
                jPanel.add(jLabel1);
                jPanel.add(jTextArea1);


                JLabel jLabel2 = new JLabel("课程");
                jLabel2.setBounds(20, 60, 50, 25);
                JTextArea jTextArea2 = new JTextArea();
                jTextArea2.setBounds(60, 60, 130, 25);
                jPanel.add(jLabel2);
                jPanel.add(jTextArea2);

                JLabel jLabel3 = new JLabel("分数");
                jLabel3.setBounds(20, 100, 50, 25);
                JTextArea jTextArea3 = new JTextArea();
                jTextArea3.setBounds(60, 100, 130, 25);
                jPanel.add(jLabel3);
                jPanel.add(jTextArea3);


                JButton jButton1 = new JButton("保存");
                jButton1.setBounds(50, 140, 100, 25);
                jButton1.addActionListener(new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        //获取新输入的值
                        List<String[]> list = readerStudent();
                        list.add(new String[]{jTextArea1.getText(), jTextArea2.getText(), jTextArea3.getText()});
                        writerStudent(list);
                        Vector<Vector> data = new Vector();
                        for (String[] strings : list) {
                            Vector row = new Vector();
                            row.add(strings[0]);
                            row.add(strings[1]);
                            row.add(strings[2]);
                            data.add(row);
                        }
                        //将数据设置进表格
                        jTable.setModel(new DefaultTableModel(data, vector));
                        jFrame.setVisible(false);
                    }
                });
                jPanel.add(jButton1);
                jFrame.add(jPanel);
                jFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                jFrame.setVisible(true);
            }
        });
        jButton2.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String txs = (String) jTable.getValueAt(jTable.getSelectedRow(), 0);
                String tkc = (String) jTable.getValueAt(jTable.getSelectedRow(), 1);
                String tfs = (String) jTable.getValueAt(jTable.getSelectedRow(), 2);

                JFrame jFrame = new JFrame();
                jFrame.setTitle("修改");
                jFrame.setLayout(null);
                jFrame.setBounds(100, 50, 200, 200);
                JPanel jPanel = new JPanel();
                jPanel.setLayout(null);
                jPanel.setBounds(0, 0, 200, 300);
                JLabel jLabel1 = new JLabel("学生");
                jLabel1.setBounds(20, 20, 50, 25);
                JTextArea jTextArea1 = new JTextArea();
                jTextArea1.setBounds(60, 20, 130, 25);
                jPanel.add(jLabel1);
                jPanel.add(jTextArea1);


                JLabel jLabel2 = new JLabel("课程");
                jLabel2.setBounds(20, 60, 50, 25);
                JTextArea jTextArea2 = new JTextArea();
                jTextArea2.setBounds(60, 60, 130, 25);
                jPanel.add(jLabel2);
                jPanel.add(jTextArea2);

                JLabel jLabel3 = new JLabel("分数");
                jLabel3.setBounds(20, 100, 50, 25);
                JTextArea jTextArea3 = new JTextArea();
                jTextArea3.setBounds(60, 100, 130, 25);
                jPanel.add(jLabel3);
                jPanel.add(jTextArea3);

                jTextArea1.setText(txs);
                jTextArea2.setText(tkc);
                jTextArea3.setText(tfs);

                JButton jButton1 = new JButton("保存");
                jButton1.setBounds(50, 140, 100, 25);
                jButton1.addActionListener(new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        //获取新输入的值
                        List<String[]> list = readerStudent();
                        for (String[] s : list) {
                            String xs = s[0];
                            String kc = s[1];
                            String fs = s[2];
                            if (xs.equals(txs) && kc.equals(tkc) && fs.equals(tfs)) {
                                s[0] = jTextArea1.getText();
                                s[1] = jTextArea2.getText();
                                s[2] = jTextArea3.getText();
                                break;
                            }
                        }
                        writerStudent(list);
                        Vector<Vector> data = new Vector();
                        for (String[] strings : list) {
                            Vector row = new Vector();
                            row.add(strings[0]);
                            row.add(strings[1]);
                            row.add(strings[2]);
                            data.add(row);
                        }
                        //将数据设置进表格
                        jTable.setModel(new DefaultTableModel(data, vector));
                        jFrame.setVisible(false);
                    }
                });
                jPanel.add(jButton1);
                jFrame.add(jPanel);
                jFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                jFrame.setVisible(true);
            }
        });
        jButton3.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //获取选中的值
                String txs = (String) jTable.getValueAt(jTable.getSelectedRow(), 0);
                String tkc = (String) jTable.getValueAt(jTable.getSelectedRow(), 1);
                String tfs = (String) jTable.getValueAt(jTable.getSelectedRow(), 2);
                List<String[]> list = readerStudent();
                for (String[] s : list) {
                    String xs = s[0];
                    String kc = s[1];
                    String fs = s[2];
                    if (xs.equals(txs) && kc.equals(tkc) && fs.equals(tfs)) {
                        list.remove(s);
                        break;
                    }
                }
                writerStudent(list);
                //设置表格头数据

                Vector<Vector> data = new Vector();
                for (String[] strings : readerStudent()) {
                    Vector row = new Vector();
                    row.add(strings[0]);
                    row.add(strings[1]);
                    row.add(strings[2]);
                    data.add(row);
                }
                //将数据设置进表格
                jTable.setModel(new DefaultTableModel(data, vector));
            }
        });
        //设置表格数据
        Vector<Vector> data = new Vector();
        for (String[] strings : readerStudent()) {
            Vector row = new Vector();
            row.add(strings[0]);
            row.add(strings[1]);
            row.add(strings[2]);
            data.add(row);
        }
        //将数据设置进表格
        jTable.setModel(new DefaultTableModel(data, vector));
        //添加到容器中
        jPanel.add(jButton1);
        jPanel.add(jButton2);
        jPanel.add(jButton3);
        jPanel.add(jScrollPane);
        return jPanel;
    }

    //读取课程
    List<String> readerClass() {
        List<String> list = new ArrayList<String>();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(classPath));
            String len = null;
            while ((len = bufferedReader.readLine()) != null) {
                list.add(len);
            }
            bufferedReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    //读取学生
    List<String[]> readerStudent() {
        List<String[]> list = new ArrayList<String[]>();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(studentPath));
            String len = null;
            while ((len = bufferedReader.readLine()) != null) {
                list.add(len.split("-"));
            }
            bufferedReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    //写入课程
    void writerClass(List<String> list) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(classPath));
            for (String string : list) {
                bufferedWriter.write(string);
                bufferedWriter.newLine();
            }
            bufferedWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //写入课程
    void writerStudent(List<String[]> list) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(studentPath));
            for (String[] string : list) {
                bufferedWriter.write(string[0] + "-" + string[1] + "-" + string[2]);
                bufferedWriter.newLine();
            }
            bufferedWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
