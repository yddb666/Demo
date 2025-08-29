package servlet;

import beans.DBBean;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * LoginServlet implementation class LoginServlet
 */
@WebServlet("/logcheck")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;


    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // TODO Auto-generated method stub
        doPost(request, response);
        //response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // TODO Auto-generated method stub
        //doGet(request, response);
        request.setCharacterEncoding("UTF-8");
        DBBean db = new DBBean();
        String userid = request.getParameter("username");
        String userpwd = request.getParameter("password");
        String usercheckcode = request.getParameter("checkcode");
        String info = "";
        String role = request.getParameter("role");
        String sql;
        if (role.equals("0")) {
            sql = "select * from j where jname=" + userid + " and jpassword=" + userpwd;
        } else {
            sql = "select * from s where username=" + userid + " and password=" + userpwd;
        }
        ResultSet rs = db.executeQuery(sql);
        HttpSession session = request.getSession();
        String servercheckcode = (String) session.getAttribute("checkCode");
        if (!servercheckcode.equalsIgnoreCase(usercheckcode)) {
            info = "验证码不正确";
        } else {
            try {
                if (rs.next()) {
                    info = "登陆成功";
                    response.setHeader("Content-Type", "text/html;charset=UTF-8");
                    response.getWriter().print("<script language='javaScript'> alert('登录成功,点击确定跳转到主页!');</script>");
                    if (role.equals("0")) {
                        response.setHeader("refresh", "1;url=NewFile1.jsp");
                    } else {
                        response.setHeader("refresh", "1;url=NewFile.jsp");
                    }
                    return;
                } else {
                    info = "用户名或密码不正确";
                }
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        request.setAttribute("info", info);
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

}


