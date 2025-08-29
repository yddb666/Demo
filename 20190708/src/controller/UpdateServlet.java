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
import java.sql.SQLException;

/**
 * @author yindadaibiao
 * @date 2019-07-08
 */
@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setCharacterEncoding("utf-8");
            Connection conn = DBUtil.getConn();
            String sql = "UPDATE `goods` SET `name` = ?, `specification` = ?, `price` = ? WHERE `id` = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, req.getParameter("name"));
            ps.setString(2, req.getParameter("specification"));
            ps.setString(3, req.getParameter("price"));
            ps.setString(4, req.getParameter("id"));
            ps.executeUpdate();
            resp.sendRedirect("ListServlet");
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
