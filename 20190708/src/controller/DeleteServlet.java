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
@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Connection conn = DBUtil.getConn();
            String sql = "delete from goods where id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, req.getParameter("id"));
            ps.executeUpdate();
            resp.sendRedirect("ListServlet");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
