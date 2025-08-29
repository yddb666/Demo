package controller;

import model.Goods;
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
@WebServlet("/ToUpdateServlet")
public class ToUpdateServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Connection conn = DBUtil.getConn();
            String sql = "select * from goods where id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, req.getParameter("id"));
            ResultSet rs = ps.executeQuery();
            rs.next();
            Goods goods = new Goods(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4));
            req.setAttribute("goods", goods);
            req.getRequestDispatcher("update.jsp").forward(req, resp);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
