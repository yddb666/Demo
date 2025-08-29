import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * @author yindadaibiao
 * @date 2019-07-14
 */
public class LoginJFrame extends JFrame {
    public LoginJFrame() {
        //设置标题
        setTitle("登录");
        //设置位置大小
        setBounds(500, 200, 270, 120);
        //设置空布局
        setLayout(null);
        //账号
        JLabel jLabel1 = new JLabel("账号:");
        //账号输入框
        JTextField jTextField1 = new JTextField();
        //密码
        JLabel jLabel2 = new JLabel("密码:");
        //密码输入框
        JTextField jTextField2 = new JTextField();
        //登录按钮
        JButton jButton = new JButton("登录");
        //设置大小坐标位置
        jLabel1.setBounds(20, 20, 50, 20);
        jTextField1.setBounds(60, 20, 100, 20);
        jLabel2.setBounds(20, 60, 50, 20);
        jTextField2.setBounds(60, 60, 100, 20);
        jButton.setBounds(180, 15, 70, 70);
        //获取窗体
        Container contentPane = getContentPane();
        //添加到窗体中
        contentPane.add(jLabel1);
        contentPane.add(jTextField1);
        contentPane.add(jLabel2);
        contentPane.add(jTextField2);
        contentPane.add(jButton);
        //创建主窗口对象
        MainJFrame mainJFrame = new MainJFrame();
        //设置登录按钮触发事件
        jButton.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //获取输入的账号
                String username = jTextField1.getText();
                //获取输入的密码
                String password = jTextField2.getText();
                if (username == null || username.trim().equals("")) {
                    JOptionPane.showMessageDialog(null, "账号不能为空");
                    return;
                }
                if (password == null || password.trim().equals("")) {
                    JOptionPane.showMessageDialog(null, "密码不能为空");
                    return;
                }

                if (username.equals("admin") && password.equals("admin")) {
                    JOptionPane.showMessageDialog(null, "登录成功");
                    setVisible(false);
                    mainJFrame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "账号或密码错误");
                }
            }
        });
        //设置关闭按钮作用
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置窗口不能最大化
        setResizable(false);
        //设置显示
        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginJFrame();
    }
}
