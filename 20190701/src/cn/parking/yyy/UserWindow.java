package cn.parking.yyy;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;


/**
 * 用户界面
 */
public class UserWindow extends JFrame implements ActionListener {

    JTabbedPane jtp = new JTabbedPane(JTabbedPane.BOTTOM);// 选项卡，底部
    JTable table;
    Connection conn;
    PreparedStatement ps;
    ResultSet rs;
    JLabel jLabel;
    String userId;

    public UserWindow() {

        jtp.addTab("查询", null, selTab(), "查询车位");
        jtp.addTab("修改", null, updTab(), "修改状态");
        jtp.addTab("个人信息", null, userTab(), "个人信息");
        add(jtp);
        setTitle("停车管理系统");
        setSize(800, 400);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

    }

    public JPanel selTab() {
        JPanel pan = new JPanel();
        JButton select = new JButton("查看车位情况");
        select.addActionListener(this);

        pan.add(select);
        table = new JTable();
        table.setEnabled(false);
        table.getTableHeader().setPreferredSize(new Dimension(0, 45));
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setResizingAllowed(false);
        table.setRowHeight(35);
        JScrollPane jsp = new JScrollPane(table);
        JPanel mainPan = new JPanel();
        mainPan.setLayout(new BorderLayout());
        mainPan.add(pan, BorderLayout.NORTH);

        mainPan.add(jsp, BorderLayout.CENTER);
        return mainPan;
    }

    public JPanel updTab() {
        JLabel label = new JLabel("选择修改车位:");
        JPanel mainPan = new JPanel();
        JLabel car_num = new JLabel("车牌号：");
        JLabel status = new JLabel("车位状态：");
        JTextField num_t = new JTextField(20);
        JTextField status_t = new JTextField(20);
        Connection conn = DBUtil.getConn();
        try {
            String sql = "select carport from park where 1=1";
            PreparedStatement ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            Vector vec = new Vector();
            while (rs.next()) {
                vec.add(rs.getString("carport"));
            }
            JComboBox jcb = new JComboBox<>(vec);
            jcb.addActionListener(new ActionListener() {

                @Override
                public void actionPerformed(ActionEvent e) {
                    String sql1 = "select car_num, status from park where carport=?";
                    try {
                        PreparedStatement ps = conn.prepareStatement(sql1);
                        ps.setString(1, (String) jcb.getSelectedItem());
                        rs = ps.executeQuery();
                        while (rs.next()) {
                            num_t.setText(rs.getString("car_num"));
                            status_t.setText(rs.getString("status"));
                        }
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }
                }
            });
            JButton update = new JButton("修改");
            update.addActionListener(new ActionListener() {

                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        Connection conn = DBUtil.getConn();
                        String sql = "update park set car_num=?,status=?,date=? where carport=" + "\"" + jcb.getSelectedItem() + "\"";
                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setString(1, num_t.getText());
                        ps.setString(2, status_t.getText());
                        ps.setString(3, new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date()));
                        int i = ps.executeUpdate();
                        if (i == 1) {
                            JOptionPane.showConfirmDialog(null, "修改成功了！", "提示", JOptionPane.DEFAULT_OPTION);
                        } else {
                            JOptionPane.showConfirmDialog(null, "修改失败了！", "提示", JOptionPane.DEFAULT_OPTION);
                        }
                    } catch (SQLException e1) {
                        e1.printStackTrace();
                    }

                }
            });
            JPanel pan = new JPanel();
            pan.add(label);
            pan.add(jcb);

            JPanel cPan = new JPanel();
            cPan.add(car_num);
            cPan.add(num_t);
            cPan.add(status);
            cPan.add(status_t);

            JPanel ePan = new JPanel();
            ePan.add(update);

            mainPan.setLayout(new BorderLayout());
            mainPan.add(pan, BorderLayout.NORTH);
            mainPan.add(cPan, BorderLayout.CENTER);
            mainPan.add(ePan, BorderLayout.SOUTH);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return mainPan;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton btn = (JButton) e.getSource();
        if (btn.getText().equals("查看车位情况")) {

            System.out.println("查询");
            conn = DBUtil.getConn();
            String sql = "select * from park where 1=1";
            try {
                ps = conn.prepareStatement(sql);
                rs = ps.executeQuery();

                Vector<Vector> data = new Vector();
                while (rs.next()) {
                    Vector row = new Vector();
                    row.add(rs.getString("carport"));
                    row.add(rs.getString("car_num"));
                    row.add(rs.getString("date"));
                    row.add(rs.getString("status"));
                    data.add(row);
                }

                Vector title = new Vector();
                title.add("车位编号");
                title.add("车牌号");
                title.add("停车时间");
                title.add("车位状态");

                table.setModel(new DefaultTableModel(data, title));

            } catch (SQLException ex) {
                ex.printStackTrace();
            }

        }

    }


    public JPanel userTab() {
        JPanel mainPan = new JPanel(new GridLayout(8, 1, 5, 5));
        JPanel jp = new JPanel();
        JButton btn = new JButton("获取用户信息");
        btn.addActionListener(e -> {
            JPanel jp1 = new JPanel(new GridLayout(1, 2, 5, 5));
            JPanel jp2 = new JPanel(new GridLayout(1, 2, 5, 5));
            JPanel jp3 = new JPanel(new GridLayout(1, 2, 5, 5));
            JPanel jp4 = new JPanel(new GridLayout(1, 2, 5, 5));
            JPanel jp6 = new JPanel();
            String sql = "select * from username where id=" + userId;
            System.out.println();
            try {
                conn = DBUtil.getConn();
                ps = conn.prepareStatement(sql);
                rs = ps.executeQuery();
                rs.next();
                jp1.add(new JLabel("用户ID:", JLabel.CENTER));
                jp1.add(jLabel = new JLabel(rs.getString(1), JLabel.CENTER));
                jp2.add(new JLabel("用户名:", JLabel.CENTER));
                jp2.add(new JLabel(rs.getString(2), JLabel.CENTER));
                jp3.add(new JLabel("姓名:", JLabel.CENTER));
                jp3.add(new JLabel(rs.getString(4), JLabel.CENTER));
                jp4.add(new JLabel("手机:", JLabel.CENTER));
                jp4.add(new JLabel(rs.getString(5), JLabel.CENTER));
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            JButton btn1 = new JButton("修改密码");
            btn1.addActionListener(e1 -> {
                String password = JOptionPane.showInputDialog("新密码");
                if (password != null) {
                    String sql1 = "update user set pwd =" + password + " where id=" + userId;
                    try {
                        ps = conn.prepareStatement(sql1);
                        if (ps.executeUpdate() > 0) {
                            JOptionPane.showConfirmDialog(null, "修改成功!", "提示", JOptionPane.DEFAULT_OPTION);

                        } else {
                            JOptionPane.showConfirmDialog(null, "修改失败!", "提示", JOptionPane.DEFAULT_OPTION);

                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            });
            jp6.add(btn1);
            JButton btn2 = new JButton("注销用户");
            btn2.addActionListener(e2 -> {
                String sql1 = "delete from username where id=" + userId;
                try {
                    ps = conn.prepareStatement(sql1);
                    if (ps.executeUpdate() > 0) {
                        JOptionPane.showConfirmDialog(null, "注销成功!", "提示", JOptionPane.DEFAULT_OPTION);

                    } else {
                        JOptionPane.showConfirmDialog(null, "注销失败!", "提示", JOptionPane.DEFAULT_OPTION);

                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            });
            jp6.add(btn2);
            mainPan.add(jp1);
            mainPan.add(jp2);
            mainPan.add(jp3);
            mainPan.add(jp4);
            mainPan.add(jp6);
            btn.setEnabled(false);
        });
        jp.add(btn);
        mainPan.add(jp);
        return mainPan;
    }

}
