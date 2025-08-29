package com.demo.servlet;

import com.demo.pojo.Activity;
import com.demo.pojo.User;
import com.demo.service.impl.ActivityServiceImpl;
import com.demo.service.ActivityService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = "/activity")
public class ActivityServlet extends HttpServlet {
    private ActivityService activityService = new ActivityServiceImpl();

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
        } else if (action.equals("apply")) {
            apply(request, response);
        } else if (action.equals("findApplyUser")) {
            findApplyUser(request, response);
        }
    }

    private void findApplyUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String aid = request.getParameter("id");
        List<User> userList = activityService.findApplyUser(Integer.parseInt(aid));
        request.setAttribute("list",userList);
        request.getRequestDispatcher("applyUserList.jsp").forward(request, response);
    }

    private void apply(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String aid = request.getParameter("aid");
        String uid = request.getParameter("uid");
        activityService.apply(Integer.parseInt(aid), Integer.parseInt(uid));
        response.sendRedirect("activity?action=list&page=1&size=5");
    }

    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String page = request.getParameter("page");
        String size = request.getParameter("size");
        String date1 = request.getParameter("date1");
        String date2 = request.getParameter("date2");
        List<Activity> activityList = activityService.findByPage(date1, date2, Integer.parseInt(page), Integer.parseInt(size));
        int count = activityService.findCount(date1, date2);
        User loginUser = (User) request.getSession().getAttribute("LoginUser");
        List<Integer> ids = activityService.findApplyByUserId(loginUser.getId());
        if (activityList != null) {
            for (Activity activity1 : activityList) {
                boolean contains = ids.contains(activity1.getId());
                activity1.setIsApply(contains);
            }
        }
        request.setAttribute("list", activityList);
        int pages = count / Integer.parseInt(size);
        if (count % Integer.parseInt(size) != 0) {
            pages++;
        }
        request.setAttribute("pages", pages);
        request.setAttribute("page", page);
        request.setAttribute("date1", date1);
        request.setAttribute("date2", date2);

        request.getRequestDispatcher("activityList.jsp").forward(request, response);
    }


    private void saveOrUpdate(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Activity activity = new Activity();
        String id = request.getParameter("id");
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        String date = request.getParameter("date");
        String num = request.getParameter("num");
        String total = request.getParameter("total");

        activity.setTitle(title);
        activity.setContent(content);
        activity.setDate(date);
        activity.setNum(Integer.parseInt(num));
        activity.setTotal(Integer.parseInt(total));

        if (id != null && !id.trim().equals("")) {
            activity.setId(Integer.parseInt(id));
            activityService.update(activity);
        } else {
            activityService.save(activity);
        }
        response.sendRedirect("activity?action=list&page=1&size=5");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String id = request.getParameter("id");
        activityService.delete(Integer.parseInt(id));
        response.sendRedirect("activity?action=list&page=1&size=5");
    }

    private void toEdit(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String id = request.getParameter("id");
        if (id != null && !"".equals(id.trim())) {
            Activity activity = activityService.findById(Integer.parseInt(id));
            request.setAttribute("activity", activity);
        }
        request.getRequestDispatcher("activityEdit.jsp").forward(request, response);
    }

    private void toAdd(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.getRequestDispatcher("activityAdd.jsp").forward(request, response);
    }

}
