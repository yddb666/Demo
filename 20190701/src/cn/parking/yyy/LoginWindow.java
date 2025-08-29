package cn.parking.yyy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 登录后的页面
 *
 *
 */
public class LoginWindow extends JFrame implements ActionListener {

	UserWindow userWindow = new UserWindow();
	JLabel prompt, username, pwd;
	JTextField name_t;
	JPasswordField pwd_t;
	JButton login, cancel;

	public LoginWindow() {
		super("登录");
		setLayout(new GridLayout(2,1, 5, 5));
		setSize(350, 350);
		setResizable(false);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

		prompt = new JLabel("请登录：");
		username = new JLabel("用户名");
		pwd = new JLabel("密码");
		name_t = new JTextField();
		pwd_t = new JPasswordField();
		login = new JButton("登录");
		cancel = new JButton("取消");

		add(prompt);
		add(new JLabel(""));
		add(username);
		add(name_t);
		add(pwd);
		add(pwd_t);
		add(login);
		add(cancel);

		login.addActionListener(this);
		cancel.addActionListener(this);


	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (((JButton)e.getSource()).getText().equals("登录")) {
			Connection conn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			try {
				conn = DBUtil.getConn();
				String sql = "select * from username where name=? and pwd=?";
				ps = conn.prepareStatement(sql);
				ps.setString(1, name_t.getText());
				ps.setString(2, new String(pwd_t.getPassword()));
				rs = ps.executeQuery();
				if (rs.next()) {
					this.setVisible(false);
					userWindow.userId=rs.getString(1);
					userWindow.setVisible(true);
				} else {
					System.out.println("登录失败!");
					JOptionPane.showConfirmDialog(null, "找不到该用户或密码错误，请重试！", "提示", JOptionPane.DEFAULT_OPTION);
				}
			} catch (SQLException e1) {
				e1.printStackTrace();
			}

		} else {
			this.setVisible(false);
			name_t.setText("");
			pwd_t.setText("");
		}
	}

}
