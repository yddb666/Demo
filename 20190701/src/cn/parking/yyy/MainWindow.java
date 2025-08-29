package cn.parking.yyy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 注册登录页面
 *
 *
 *
 */
public class MainWindow extends JFrame implements ActionListener {

	RegWindow regWindow = new RegWindow();
	LoginWindow loginWindow = new LoginWindow();

	public MainWindow() {
		super("停车管理系统");
		this.setSize(400, 400);
		JButton register = new JButton("注册入口");
		register.addActionListener(this);
		JButton login = new JButton("登录入口");
		login.addActionListener(this);

		this.setLayout(new FlowLayout());

		this.add(register);
		this.add(login);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setVisible(true);
	}

	public static void main(String[] args) {
		new MainWindow();
	}

	public void actionPerformed(ActionEvent arg0) {
		if (((JButton) arg0.getSource()).getText().equals("注册入口")) {
			regWindow.setVisible(true);

		}
		if (((JButton) arg0.getSource()).getText().equals("登录入口")) {
			loginWindow.setVisible(true);
		}


	}
}
