package servlet;

import beans.DBBean;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String id=request.getParameter("id");
        DBBean db = new DBBean();
        response.setHeader("Content-Type","text/html;charset=UTF-8");
        int i=db.executeUpdate("delete from s where id="+id);
        if(i==1){
            response.getWriter().print("<script language='javaScript'> alert('删除成功，点击确定后跳到主页！');</script>");
            response.setHeader("refresh","1;url=NewFile1.jsp");
        }
        else{
            response.getWriter().print("<script language='javaScript'> alert('删除失败，点击确定后跳到主页！');</script>");
            response.setHeader("refresh","1;url=NewFile1.jsp");
        }
        db.close();

    }
}
