package com.meitu.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meitu.bean.Category;
import com.meitu.service.CategoryService;
import com.meitu.service.impl.CategoryServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet implementation class CategoryServlet
 */
@WebServlet("/category")
public class CategoryServlet extends HttpServlet {
    private CategoryService categoryService = new CategoryServiceImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String method = request.getParameter("method");
        if ("list".equals(method)) {
            this.list(request, response);
        } else if ("toedit".equals(method)) {
            this.toedit(request, response);
        } else if ("add".equals(method)) {
            this.add(request, response);
        } else if ("delete".equals(method)) {
            this.delete(request, response);
        } else if ("findJson".equals(method)) {
            this.findJson(request, response);
        }
    }

    private void findJson(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pid = request.getParameter("pid");
        int pid1 = 0;
        if (pid != null && !pid.trim().equals("")) {
            pid1 = Integer.parseInt(pid);
        }
        List<Category> list = categoryService.findByPid(pid1);
        ObjectMapper om = new ObjectMapper();
        String jsonLss = om.writeValueAsString(list);
        response.getWriter().write(jsonLss);
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String cid = request.getParameter("cid");
        int count = categoryService.delete(Integer.parseInt(cid));
        if (count > 0) {
            request.setAttribute("msg","删除成功!");
        } else {
            request.setAttribute("msg","删除失败!");
        }
        request.setAttribute("url","/category?method=list&nowpage=1");
        request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
    }

    private void add(HttpServletRequest request, HttpServletResponse response) {
        Category category = new Category();
        try {
            BeanUtils.populate(category, request.getParameterMap());
            int count = categoryService.add(category);
            if (count > 0) {
                request.setAttribute("msg","保存成功!");
            } else {
                request.setAttribute("msg","保存失败!");
            }
            request.setAttribute("url","/category?method=list&nowpage=1");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void toedit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Category category = new Category();
        String id = request.getParameter("cid");
        if (id != null && !id.trim().equals("")) {
            category = categoryService.findById(Integer.parseInt(id));
        }
        String pid = request.getParameter("pid");

        if (pid != null && !pid.trim().equals("")) {
            category.setPid(Integer.parseInt(pid));
        } else {
            category.setPid(0);
        }
        request.setAttribute("category", category);
        request.getRequestDispatcher("/WEB-INF/admin/addcategory.jsp").forward(request, response);
    }

    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pid = request.getParameter("pid");
        int pid1 = 0;
        if (pid != null && !pid.trim().equals("")) {
            pid1 = Integer.parseInt(pid);
        }
        List<Category> list = categoryService.findByPid(pid1);
        request.setAttribute("list", list);
        request.setAttribute("pid", pid1);
        request.getRequestDispatcher("/WEB-INF/admin/categorylist.jsp").forward(request, response);
    }
}
