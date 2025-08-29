package servlet;

import beans.DBBean;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/AddServlet")
public class AddServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String gender = req.getParameter("gender");
        String birthday = req.getParameter("birthday");
        String cellphone = req.getParameter("cellphone");
        String email = req.getParameter("email");
        String product = req.getParameter("product");
        String type = req.getParameter("type");
        String sql = "insert into s(username,gender,birthday,cellphone,email,product,type1,password) values('" + username + "','" + gender + "','" + birthday + "','" + cellphone + "','" + email + "','" + product + "','" + type +"','" + password + "')";
        int result = 0;
        try {
            result = new DBBean().stmt.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        resp.setHeader("Content-Type","text/html;charset=UTF-8");
        if (result == 1) {
            resp.getWriter().print("<script language='javaScript'> alert('添加成功,点击确定跳转到主页!');</script>");
            resp.setHeader("refresh", "1;url=NewFile1.jsp");
        } else {
            resp.getWriter().print("<script language='javaScript'> alert('添加失败，点击确定返回添加页面！');</script>");
            resp.setHeader("refresh", "1;url=add.jsp");
        }
    }
}
