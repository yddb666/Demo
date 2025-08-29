package com.server.servlet.user;

import com.server.dao.UserDao;
import com.server.dao.UserDaoImpl;
import com.server.login.beans.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class RegistServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1.获取用户提交的注册信息
        String username = req.getParameter("username");
        String password1 = req.getParameter("password1");
        String password2 = req.getParameter("password2");
        //2.判断是否可用
        UserDao userDao = new UserDaoImpl();
        User user = userDao.getUserByUsername(username);
        if (user != null) {
            //注册失败，回到注册页面，并提示(转发)
            req.setAttribute("msg", "用户名已存在");
            req.getRequestDispatcher("regist.jsp").forward(req, resp);
        } else if (!password1.equals(password2)) {
            req.setAttribute("msg", "两次密码不一致");
            req.getRequestDispatcher("regist.jsp").forward(req, resp);
        } else {
            //可以注册3.将用户注册信息插入到数据库
            userDao.insertUser(username, password1);
            //4.注册成功去往登录页面，失败回到注册页面，并提示
            resp.sendRedirect("index.jsp");
            System.out.println("录入信息为" + username + "密码为" + password1);
        }

    }
}
