package com.demo.servlet;

import com.demo.pojo.User;
import com.demo.service.impl.UserServiceImpl;
import com.demo.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = "/user")
public class UserServlet extends HttpServlet {
    private UserService userService = new UserServiceImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //解决中文乱码
        response.setContentType("text/html;charset=utf-8");
        //请求解决乱码
        request.setCharacterEncoding("utf-8");
        //响应解决乱码
        response.setCharacterEncoding("utf-8");
        //获取要执行的方法
        String action = request.getParameter("action");
        if (action.equals("list")) {
            list(request, response);
        } else if (action.equals("toEdit")) {
            toEdit(request, response);
        } else if (action.equals("toAdd")) {
            toAdd(request, response);
        } else if (action.equals("delete")) {
            delete(request, response);
        } else if (action.equals("saveOrUpdate")) {
            saveOrUpdate(request, response);
        } else if (action.equals("updateRole")) {
            updateRole(request, response);
        }
    }

    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String page = request.getParameter("page");
        String size = request.getParameter("size");
        List<User> userList = userService.findByPage( Integer.parseInt(page), Integer.parseInt(size));
        int count = userService.findCount();
        request.setAttribute("list", userList);
        int pages = count/Integer.parseInt(size);
        if (count%Integer.parseInt(size)!=0){
            pages++;
        }
        request.setAttribute("pages",pages );
        request.setAttribute("page", page);
        request.getRequestDispatcher("userList.jsp").forward(request, response);
    }


    private void saveOrUpdate(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User user = new User();
        String id = request.getParameter("id");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");
        String sex = request.getParameter("sex");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String birthday = request.getParameter("birthday");


        user.setUsername(username);
        user.setPassword(password);
        user.setSex(Integer.parseInt(sex));
        user.setPhone(phone);
        user.setEmail(email);
        user.setBirthday(birthday);

        if (id != null && !id.trim().equals("")) {
            user.setId(Integer.parseInt(id));
            userService.update(user);
            response.sendRedirect("/index.jsp");
        } else {
            user.setRole(role);
            userService.save(user);
            response.sendRedirect("/login.jsp");

        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String id = request.getParameter("id");
        userService.delete(Integer.parseInt(id));
        response.sendRedirect("user?action=list&page=1&size=5");
    }

    private void updateRole(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String id = request.getParameter("id");
        String role = new String(request.getParameter("role").getBytes("ISO-8859-1"),"UTF-8");
        userService.updateRole(Integer.parseInt(id),role);
        response.sendRedirect("user?action=list&page=1&size=5");
    }

    private void toEdit(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String id = request.getParameter("id");
        if (id != null && !"".equals(id.trim())) {
            User user = userService.findById(Integer.parseInt(id));
            request.setAttribute("user", user);
        }
        request.getRequestDispatcher("userEdit.jsp").forward(request, response);
    }

    private void toAdd(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.getRequestDispatcher("userAdd.jsp").forward(request, response);
    }

}
