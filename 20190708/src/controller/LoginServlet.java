package controller;

import utils.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author yindadaibiao
 * @date 2019-07-08
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("username");
        String password = req.getParameter("password");
        if (name == null || name.equals("")) {
            req.setAttribute("msg","用户名不能为空!");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }
        if (password == null || password.equals("")) {
            req.setAttribute("msg","用户名不能为空!");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }
        try {
            Connection conn = DBUtil.getConn();
            String sql = "select * from user where username = ? and password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,name);
            ps.setString(2,password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                resp.sendRedirect("ListServlet");
                return;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        req.setAttribute("msg","用户名或密码错误!");
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }
}
