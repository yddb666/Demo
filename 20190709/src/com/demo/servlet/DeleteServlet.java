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

@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {
    private Connection connection = JdbcUtils.getConnection();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String id = (String) request.getParameter("id");
        response.setHeader("Content-Type", "text/html;charset=UTF-8");
        try {
            String sql = "delete from goods where id="+id;
            PreparedStatement ps = connection.prepareStatement(sql);
            if (ps.executeUpdate()>0) {
                response.getWriter().print("<script language='javaScript'> alert('删除成功，点击确定后跳到主页！');</script>");
            }
            else{
                response.getWriter().print("<script language='javaScript'> alert('删除失败，点击确定后跳到主页！');</script>");
            }
            response.setHeader("refresh","1;url=list.jsp");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
