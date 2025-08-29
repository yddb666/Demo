package com.meitu.controller;

import com.meitu.bean.Notice;
import com.meitu.bean.PageBean;
import com.meitu.service.NoticeService;
import com.meitu.service.impl.NoticeServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/notice")
public class NoticeServlet extends HttpServlet {
    private NoticeService noticeService = new NoticeServiceImpl();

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
        }else if ("updateStatus".equals(method)) {
            this.updateStatus(request, response);
        }else if ("find".equals(method)) {
            this.find(request, response);
        }

    }

    private void find(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Notice> list = noticeService.find();
        request.setAttribute("list",list);
        request.getRequestDispatcher("/WEB-INF/index/notice.jsp").forward(request, response);

    }

    private void updateStatus(HttpServletRequest request, HttpServletResponse response) {
        Notice notice = new Notice();
        try {
            BeanUtils.populate(notice, request.getParameterMap());
            int count = noticeService.updateStatus(notice);
            if (count > 0) {
                request.setAttribute("msg","修改成功!");
            } else {
                request.setAttribute("msg","修改失败!");
            }
            request.setAttribute("url","/notice?method=list&nowpage=1");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nid = request.getParameter("nid");
        int count = noticeService.delete(Integer.parseInt(nid));
        if (count > 0) {
            request.setAttribute("msg","删除成功!");
        } else {
            request.setAttribute("msg","删除失败!");
        }
        request.setAttribute("url","/notice?method=list&nowpage=1");
        request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
    }

    private void add(HttpServletRequest request, HttpServletResponse response) {
        Notice notice = new Notice();
        try {
            BeanUtils.populate(notice, request.getParameterMap());
            notice.setNtime(request.getParameter("time"));
            int count = noticeService.add(notice);
            if (count > 0) {
                request.setAttribute("msg","保存成功!");
            } else {
                request.setAttribute("msg","保存失败!");
            }
            request.setAttribute("url","/notice?method=list&nowpage=1");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void toedit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Notice notice = null;
        String id = request.getParameter("nid");
        if (id != null && !id.trim().equals("")) {
            notice = noticeService.findById(Integer.parseInt(id));
        }
        request.setAttribute("notice", notice);
        request.getRequestDispatcher("/WEB-INF/admin/addnotice.jsp").forward(request, response);
    }

    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int nowpage = Integer.parseInt(request.getParameter("nowpage"));
        PageBean<Notice> pagebean = new PageBean<Notice>();
        pagebean.setNowpage(nowpage);
        request.setAttribute("pagebean", noticeService.findAll(pagebean));
        request.getRequestDispatcher("/WEB-INF/admin/noticelist.jsp").forward(request, response);
    }
}
