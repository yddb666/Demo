package com.server.servlet.user;

import com.server.dao.UserDao;
import com.server.dao.UserDaoImpl;
import com.server.login.beans.User;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class LoginServlet extends HttpServlet{
	


	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("utf-8");
		System.out.println("请求过来");
		//获取用户名
		String username = req.getParameter("username");
		//获取密码
		String password=req.getParameter("password");
		System.out.println("用户名："+username+"密码："+password );
		//获取dao对象
		UserDao userDao = new UserDaoImpl();
		User user = userDao.getUserByUsernameAndPassword(username, password);
		
		if (user == null) {
			//转发之前，绑定数据，将想要交给的下一个组件（jsp）处理的数据，绑定到request对象中
			req.setAttribute("msg", "用户名或密码错误");
			
			//获取转发器
			RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
			//开始转发
			rd.forward(req, resp);
			
		}else{
			/*out.println("<h1><font color='green'>welcome 登陆成功<h1><font>");*/
			
			//登录用户设置到session中
			HttpSession session =req.getSession();
			session.setAttribute("loginUser",user);//loginUser    main.jsp中的名字
			//resp.sendRedirect("main.jsp");
		resp.sendRedirect("empFindServlet");
		}
		
		//v1.0登录
	/*	if (user == null) {
			out.println("<h1><font color='red'>defeat 登陆失败<h1><font>");
		}else{
			out.println("<h1><font color='green'>welcome 登陆成功<h1><font>");
		}*/
		
	/*	if ("admin".equalsIgnoreCase(username) && "123456".equals(password)) {
			
			out.println("<h1><font color='green'>welcome 登陆成功<h1><font>");
		}else{
			out.println("<h1><font color='red'>defeat 登陆失败<h1><font>");
		}*/
		
		
	}
}
