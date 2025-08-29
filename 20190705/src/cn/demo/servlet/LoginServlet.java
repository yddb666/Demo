package cn.demo.servlet;

import cn.demo.pojo.User;
import cn.demo.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class LoginServlet extends HttpServlet {
    private UserService userService = new UserService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取验证码
        String checkCode = (String) request.getParameter("checkCode");
        //获取用户名
        String username = (String) request.getParameter("username");
        //获取密码
        String password = (String) request.getParameter("password");
        //获取session验证码
        String sessionCheckCode = (String) request.getSession().getAttribute("sessionCheckCode");
        //判断用户名是否为null || 判断用户名是否为"" || 判断密码是否为null || 判断密码是否为""
        if (username == null || username.trim().equals("") || password == null || password.trim().equals("")) {
            //设置返回错误信息
            request.setAttribute("error", username == null || username.trim().equals("") ? "用户名不能为空!" : "密码不能为空!");
            //转发到login.jsp
            request.getRequestDispatcher("login.jsp").forward(request, response);
            //结束方法
            return;
        }
        //判断验证码是否为null || 判断验证码是否为""
        if (checkCode == null || checkCode.trim().equals("")) {
            //设置返回错误信息
            request.setAttribute("error", "验证码不能为空!");
            //转发到login.jsp
            request.getRequestDispatcher("login.jsp").forward(request, response);
            //结束方法
            return;
        }
        //判断验证码是否正确
        if (!checkCode.equalsIgnoreCase(sessionCheckCode)) {
            //设置返回错误信息
            request.setAttribute("error", "验证码错误!");
            //转发到login.jsp
            request.getRequestDispatcher("login.jsp").forward(request, response);
            //结束方法
            return;
        }
        //根据用户名密码查询用户
        List<User> userList = userService.findByUsernameAndPassword(username, password);
        //判断是否查询到用户
        if (userList != null && userList.size() > 0) {
            //登录成功
            //重定向到list
            response.sendRedirect("student?action=list");
        } else {
            //设置返回错误信息
            request.setAttribute("error", "用户名或密码有误!");
            //转发到login.jsp
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
