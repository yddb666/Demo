package servlet;

import beans.DBBean;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        DBBean db = new DBBean();
        int id = Integer.parseInt(request.getParameter("id"));
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String gender = request.getParameter("gender");
        String birthday = request.getParameter("birthday");
        String cellphone = request.getParameter("cellphone");
        String email = request.getParameter("email");
        String product = request.getParameter("product");
        String type = request.getParameter("type");
        String sql = "update s set username='" + username + "',gender='" + gender + "',birthday='" + birthday + " ',type1='" + type + "',cellphone='" + cellphone + "',email='" + email + "',product='" + product + "',password='" + password +"' where id=" + id;
        int i = db.executeUpdate(sql);
        response.setHeader("Content-Type", "text/html;charset=UTF-8");
        db.close();
        if (i == 1) {
            response.getWriter().print("<script language='javaScript'> alert('修改成功，点击确定后自动跳到主页。');</script>");
            response.setHeader("refresh", "1;url=NewFile1.jsp");
            return;
        } else {
            response.getWriter().print("<script language='javaScript'> alert('修改失败，点击确定后自动跳到主页。');</script>");
            response.setHeader("refresh", "1;url=NewFile1.jsp");
            return;
        }
    }
}
