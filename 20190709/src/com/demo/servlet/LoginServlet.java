package com.demo.servlet;

import com.demo.utils.JdbcUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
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
            String sql = "select * from user where u = " + u + " and p = " + p;
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                response.getWriter().print("<script language='javaScript'> alert('登录成功，点击确定后自动跳到主页。');</script>");
                response.setHeader("refresh", "1;url=list.jsp");
            } else {
                response.getWriter().print("<script language='javaScript'> alert('登录失败，点击确定后自动跳到登录页面。');</script>");
                response.setHeader("refresh", "1;url=login.jsp");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
