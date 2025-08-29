package com.meitu.controller;

import com.meitu.bean.Category;
import com.meitu.bean.PageBean;
import com.meitu.bean.Picture;
import com.meitu.service.CategoryService;
import com.meitu.service.PictureService;
import com.meitu.service.impl.CategoryServiceImpl;
import com.meitu.service.impl.PictureServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet implementation class UserServlet
 */
@WebServlet("/picture")
public class PictureServlet extends HttpServlet {
    private PictureService pictureService = new PictureServiceImpl();
    private CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String method = request.getParameter("method");
        if ("toadd".equals(method)) {
            this.toadd(request, response);
        } else if ("add".equals(method)) {
            this.add(request, response);
        } else if ("list".equals(method)) {
            this.list(request, response);
        } else if ("picturelist".equals(method)) {
            this.picturelist(request, response);
        }else if ("raiselist".equals(method)) {
            this.raiselist(request, response);
        }else if ("indexlist".equals(method)) {
            this.indexlist(request, response);
        }else if ("updateRaise".equals(method)) {
            this.updateRaise(request, response);
        }

    }

    private void updateRaise(HttpServletRequest request, HttpServletResponse response) {
        Picture picture = new Picture();
        try {
            BeanUtils.populate(picture, request.getParameterMap());
            int count = pictureService.updateRaise(picture);
            if (count > 0) {
                request.setAttribute("msg","点赞成功!");
            } else {
                request.setAttribute("msg","点赞失败!");
            }
            request.setAttribute("url","/picture?method=indexlist&end=32");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void indexlist(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String end = request.getParameter("end");
        List<Picture> list = pictureService.findRaise(0 ,Integer.parseInt(end));
        request.setAttribute("list", list);
        request.setAttribute("is", end.equals("8")?true:false);
        request.getRequestDispatcher("/WEB-INF/index/indexlist.jsp").forward(request, response);
    }

    private void raiselist(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String end = request.getParameter("end");
        List<Picture> list = pictureService.findRaise(0 ,Integer.parseInt(end));
        request.setAttribute("list", list);
        request.getRequestDispatcher("/WEB-INF/index/raiselist.jsp").forward(request, response);
    }

    private void picturelist(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String cid = request.getParameter("cid");
        String search = request.getParameter("search");
        search = search == null ? "" : search;
        int nowpage = Integer.parseInt(request.getParameter("nowpage"));
        PageBean<Picture> pagebean = new PageBean<Picture>();
        pagebean.setNowpage(nowpage);
        List<Category> list = categoryService.findByPid(0);
        request.setAttribute("clist", list);
        request.setAttribute("search", search);
        request.setAttribute("pagebean", pictureService.findIndex(pagebean, search, cid));
        request.getRequestDispatcher("/WEB-INF/index/picturelist.jsp").forward(request, response);
    }

    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uid = request.getParameter("uid");
        if (uid != null && !"".equals(uid.trim())) {
            String search = request.getParameter("search");
            search = search == null ? "" : search;
            int nowpage = Integer.parseInt(request.getParameter("nowpage"));
            PageBean<Picture> pagebean = new PageBean<Picture>();
            pagebean.setNowpage(nowpage);
            request.setAttribute("search", search);
            request.setAttribute("pagebean", pictureService.findAll(pagebean, search, uid));
        } else {

            request.setAttribute("pagebean", null);
        }
        request.getRequestDispatcher("/WEB-INF/admin/picturelist.jsp").forward(request, response);
    }

    private void add(HttpServletRequest request, HttpServletResponse response) {
        Picture picture = new Picture();
        try {
            BeanUtils.populate(picture, request.getParameterMap());
            picture.setPraise(0);
            int count = pictureService.add(picture);
            if (count > 0) {
                request.setAttribute("msg", "成功!");
            } else {
                request.setAttribute("msg", "失败!");
            }
            request.setAttribute("url", "/");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void toadd(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Category> list = categoryService.findByPid(0);
        request.setAttribute("clist", list);
        request.getRequestDispatcher("/WEB-INF/admin/addpicture.jsp").forward(request, response);
    }


}
