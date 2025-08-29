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

@WebServlet("/update")
public class UpdateServlet extends HttpServlet {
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
            String sql = "UPDATE `goods` SET `name` = ?, `specification` = ?, `price` = ?, `num` = ? WHERE `id` = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, request.getParameter("name"));
            ps.setString(2, request.getParameter("specification"));
            ps.setString(3, request.getParameter("price"));
            ps.setString(4, request.getParameter("num"));
            ps.setString(5, request.getParameter("id"));
            if (ps.executeUpdate()>0) {
                response.getWriter().print("<script language='javaScript'> alert('修改成功，点击确定后自动跳到主页。');</script>");
                response.setHeader("refresh", "1;url=list.jsp");
            } else {
                response.getWriter().print("<script language='javaScript'> alert('修改成功，点击确定后自动跳到主页。');</script>");
                response.setHeader("refresh", "1;url=list.jsp");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
