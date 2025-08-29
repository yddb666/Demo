package com.meitu.controller;

import com.meitu.bean.*;
import com.meitu.service.AdminService;
import com.meitu.service.impl.AdminServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private AdminService adminService = new AdminServiceImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // TODO Auto-generated method stub
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String method = request.getParameter("method");
        if ("login".equals(method)) {
            this.login(request, response);
        } else if (("list").equals(method)) {
            this.list(request, response);
        } else if (("updateRole").equals(method)) {
            this.updateRole(request, response);
        } else if (("toedit").equals(method)) {
            this.toedit(request, response);
        } else if (("updatePassword").equals(method)) {
            this.updatePassword(request, response);
        }

    }

    private void updatePassword(HttpServletRequest request, HttpServletResponse response) {
        Admin admin = new Admin();
        try {
            BeanUtils.populate(admin, request.getParameterMap());
            int count = adminService.updatePassword(admin);
            if (count > 0) {
                request.setAttribute("msg","修改成功!");
            } else {
                request.setAttribute("msg","修改失败!");
            }
            request.setAttribute("url","/admin?method=list&nowpage=1");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void toedit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Admin admin = adminService.findById(Integer.parseInt(request.getParameter("aid")));
        request.setAttribute("admin", admin);
        request.getRequestDispatcher("/WEB-INF/admin/addadmin.jsp").forward(request, response);

    }

    private void updateRole(HttpServletRequest request, HttpServletResponse response) {
        Admin admin = new Admin();
        try {
            BeanUtils.populate(admin, request.getParameterMap());
            int count = adminService.updateRole(admin);
            if (count > 0) {
                request.setAttribute("msg","设置成功!");
            } else {
                request.setAttribute("msg","设置失败!");
            }
            request.setAttribute("url","/admin?method=list&nowpage=1");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void login(HttpServletRequest request, HttpServletResponse response) {
        Admin login = new Admin();
        try {
            BeanUtils.populate(login, request.getParameterMap());
            AdminRole adminrole = adminService.login(login);
            if (adminrole != null) {
                HttpSession session = request.getSession();
                session.setAttribute("adminrole", adminrole);
                request.getRequestDispatcher("/WEB-INF/admin/main.jsp").forward(request, response);
            } else {
                request.setAttribute("msg", "管理员登录失败!");
                request.getRequestDispatcher("/adminlogin.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    protected void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int nowpage = Integer.parseInt(request.getParameter("nowpage"));
        PageBean<AdminRole> pagebean = new PageBean<AdminRole>();
        pagebean.setNowpage(nowpage);
        request.setAttribute("pagebean", adminService.findAll(pagebean));
        request.getRequestDispatcher("/WEB-INF/admin/adminlist.jsp").forward(request, response);
    }

}
