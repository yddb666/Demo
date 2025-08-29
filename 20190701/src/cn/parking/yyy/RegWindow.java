package cn.parking.yyy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Date;

/**
 * 注册页面
 *
 *
 */
public class RegWindow extends JFrame implements ActionListener {

	JTextField name_t, rname_t, tel_t;
	JPasswordField pwd_t;
	JButton submit, cancel;

	public RegWindow() {
		super("注册入口");
		setSize(500,650);
		setResizable(false);
		JPanel pan = new JPanel();
		setContentPane(pan);
		pan.setLayout(new GridLayout(8, 3, 18, 18));
		pan.add(new JLabel());

		JLabel label3 = new JLabel("基本的信息：  ");
		pan.add(label3);
		JLabel name = new JLabel("用户名：");
		pan.add(name);
		name_t = new JTextField("");
		pan.add(name_t);
		JLabel pwd = new JLabel("密码：");
		pan.add(pwd);
		pwd_t = new JPasswordField("");
		pan.add(pwd_t);
		JLabel rname = new JLabel("真实的姓名：");
		pan.add(rname);
		rname_t = new JTextField("");
		pan.add(rname_t);
		JLabel tel = new JLabel("手机的号：");
		pan.add(tel);
		tel_t = new JTextField("");
		pan.add(tel_t);

		submit = new JButton("提交");
		cancel = new JButton("取消");
		pan.add(submit);
		pan.add(cancel);
		submit.addActionListener(this);

		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		setLocationRelativeTo(null);
	}

	public void actionPerformed(ActionEvent ae) {
		String str = null;
		Connection conn = null;
		PreparedStatement ps = null;
		str = "用户名：" + name_t.getText() + "\n" + "密码：" + String.valueOf(pwd_t.getPassword()) + "\n" + "真实姓名："
				+ rname_t.getText() + "\n" + "手机号：" + tel_t.getText();

		int i = JOptionPane.showConfirmDialog(null, str, "提示", JOptionPane.OK_CANCEL_OPTION);
		if (i == JOptionPane.OK_OPTION) {
			// 1注册驱动
			// 2创建Connection对象
			// 3创建Statement对象(执行sql语句)
			// 4创建ResultSet对象
			try {
				conn = DBUtil.getConn();
				ps = conn.prepareStatement("insert into username (id,name,pwd,rname,tel) values(?,?,?,?,?)");

				String id, name, pwd, rname, tel;
				id = String.valueOf(new Date().getTime());
				name = name_t.getText();
				pwd = String.valueOf(pwd_t.getPassword());
				rname = rname_t.getText();
				tel = tel_t.getText();
				ps.setString(1, id);
				ps.setString(2, name);
				ps.setString(3, pwd);
				ps.setString(4, rname);
				ps.setString(5, tel);
				// PreparedStatement对象执行sql语句
				ps.executeUpdate();

				JOptionPane.showConfirmDialog(null, "注册成功！请登录", "提示", JOptionPane.DEFAULT_OPTION);

				this.setVisible(false);

			} catch (Exception ex) {
				ex.printStackTrace();
			} finally {
				DBUtil.close(conn, ps, null);
			}
		} else {
			System.out.println("Cancel");
		}
	}
}
