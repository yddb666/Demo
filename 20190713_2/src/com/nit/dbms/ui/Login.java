package com.nit.dbms.ui;

import com.nit.dbms.utils.JdbcUtils;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login extends JFrame {

    private static final long serialVersionUID = 1L;
    private JFrame jFrame;
    private JPanel jpOne, jpTwo, jpThr, jpFour;
    private JLabel jlbLoginName, jlbLoginPwd;
    private JTextField jtfLoginName;
    private JPasswordField jpfLoginPwd;
    private JRadioButton jrbUser, jrbAdmin;
    private ButtonGroup jrbGroup;
    private String userType = "员工";
    private JButton jbOK, jbCanel;
    private RadioButtonListener radioButtonListener = new RadioButtonListener();

    //构造函数
    public Login() {
        jpOne = new JPanel();
        jpTwo = new JPanel();
        jpThr = new JPanel();
        jpFour = new JPanel();
        jlbLoginName = new JLabel("管理员：");
        jlbLoginPwd = new JLabel("密    码：");
        jtfLoginName = new JTextField(15);
        jpfLoginPwd = new JPasswordField(15);
        jrbUser = new JRadioButton("员工", true);
        jrbUser.addActionListener(radioButtonListener);
        jrbAdmin = new JRadioButton("管理员");
        jrbAdmin.addActionListener(radioButtonListener);
        jrbGroup = new ButtonGroup();
        jbOK = new JButton("登录");
        jbCanel = new JButton("取消");
        //加入各个组件
        jrbGroup.add(jrbUser);
        jrbGroup.add(jrbAdmin);
        jpOne.add(jlbLoginName);
        jpOne.add(jtfLoginName);
        jpTwo.add(jlbLoginPwd);
        jpTwo.add(jpfLoginPwd);
        jpThr.add(jrbUser);
        jpThr.add(jrbAdmin);
        jpFour.add(jbOK);
        jpFour.add(jbCanel);
        // 定义主界面框架
        jFrame = new JFrame("系统登录");
        // 设置显示大小及位置等属性
        Dimension screensize = Toolkit.getDefaultToolkit().getScreenSize();
        int SwingX = 400;
        int SwingY = 240;
        jFrame.setBounds(screensize.width / 2 - SwingX / 2, screensize.height / 2 - SwingY / 2, SwingX, SwingY);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(20, 5, 5, 5));
        jFrame.setContentPane(contentPane);
        //设置布局管理器
        contentPane.setLayout(new GridLayout(4, 1));
        contentPane.add(jpOne);
        contentPane.add(jpTwo);
        contentPane.add(jpThr);
        contentPane.add(jpFour);
        jFrame.setResizable(false);
        jFrame.setVisible(true);

        // 登录按钮单击事件
        jbOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 单击触发事件
                try {
                    //获取文本框内容，并于数据库信息进行比较
                    String loginName = jtfLoginName.getText();
                    String loginPwd = String.valueOf(jpfLoginPwd.getPassword());
                    // 根据单选按钮的值进行比较判断，进入不同的操作界面
                    String sql = "";
                    if (userType.equals("员工")) {
                        sql = "SELECT * FROM `t_worker` WHERE  `w_name` = ? AND `w_s` = ?";

                    } else if (userType.equals("管理员")) {
                        sql = "SELECT * FROM `t_manage` WHERE `m_name` = ? AND `m_s` = ?";
                    }

                    Connection connection = JdbcUtils.getConnection();
                    PreparedStatement preparedStatement = connection.prepareStatement(sql);
                    preparedStatement.setString(1, loginName);
                    preparedStatement.setString(2, loginPwd);
                    ResultSet resultSet = preparedStatement.executeQuery();
                    if (resultSet.next()) {
                        JOptionPane.showMessageDialog(null, "登录成功");
                        Menu menu = new Menu(userType.equals("管理员") ? 1 : 0);
                        jFrame.dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "用户名或者密码错误！", "提示信息", JOptionPane.WARNING_MESSAGE);
                    }

                } catch (Exception en) {
                    en.printStackTrace();
                }
            }
        });
        // 取消按钮单击事件
        jbCanel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // 单击触发事件
                try {
                    System.exit(0);
                } catch (Exception en) {
                    en.printStackTrace();
                }
            }
        });
    }

    public class RadioButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent arg0) {
            JRadioButton temp = (JRadioButton) arg0.getSource();
            if (temp.isSelected()) {
                userType = temp.getText();
            }
        }

    }

    public static void main(String args[]) {
        new Login();
    }
}
