package com.demo.servlet;

import com.demo.utils.JdbcUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private Connection connection = JdbcUtils.getConnection();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String u = (String) request.getParameter("u");
        String p = (String) request.getParameter("p");
        response.setHeader("Content-Type", "text/html;charset=UTF-8");
        try {
            String sql = "INSERT INTO `user`( `u`, `p`) VALUES ("+u+","+p+")";
            PreparedStatement ps = connection.prepareStatement(sql);
            if (ps.executeUpdate()>0) {
                response.getWriter().print("<script language='javaScript'> alert('注册成功，点击确定后自动跳到登录页面。');</script>");
                response.setHeader("refresh", "1;url=login.jsp");
            } else {
                response.getWriter().print("<script language='javaScript'> alert('注册失败，点击确定后自动跳到注册页面。');</script>");
                response.setHeader("refresh", "1;url=register.jsp");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
