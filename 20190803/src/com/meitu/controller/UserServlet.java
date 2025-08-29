package com.meitu.controller;

import com.meitu.bean.PageBean;
import com.meitu.bean.User;
import com.meitu.service.UserService;
import com.meitu.service.impl.UserServiceImpl;
import org.apache.commons.beanutils.BeanUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet implementation class UserServlet
 */
@WebServlet("/userservlet")
public class UserServlet extends HttpServlet {
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String method = request.getParameter("method");
        if ("login".equals(method)) {
            this.login(request, response);
        } else if ("logout".equals(method)) {
            this.logout(request, response);
        } else if ("register".equals(method)) {
            //	this.register(request,response);
        } else if ("userlist".equals(method)) {
            this.userlist(request, response);
        } else if ("updatestatus".equals(method)) {
            this.updatestatus(request, response);
        } else if ("toavatar".equals(method)) {
            this.toavatar(request, response);
        } else if ("toedit".equals(method)) {
            this.toedit(request, response);
        } else if ("update".equals(method)) {
            this.update(request, response);
        }
        else if ("updateAvatar".equals(method)) {
            this.updateAvatar(request, response);
        }

    }

    private void updateAvatar(HttpServletRequest request, HttpServletResponse response) {
        User user = new User();
        try {
            BeanUtils.populate(user, request.getParameterMap());
            int count = userService.updateAvatar(user);
            if (count > 0) {
                request.setAttribute("msg","保存成功!");
            } else {
                request.setAttribute("msg","保存失败!");
            }
            request.setAttribute("url","/picture?method=indexlist&end=8");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void update(HttpServletRequest request, HttpServletResponse response) {
        User user = new User();
        try {
            BeanUtils.populate(user, request.getParameterMap());
            int count = userService.update(user);
            if (count > 0) {
                request.setAttribute("msg","保存成功!");
            } else {
                request.setAttribute("msg","保存失败!");
            }
            request.setAttribute("url","/picture?method=indexlist&end=8");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void toedit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String id = request.getParameter("uid");
        request.setAttribute("user", userService.findById(Integer.parseInt(id)));
        request.getRequestDispatcher("/WEB-INF/admin/adduser.jsp").forward(request, response);
    }

    private void toavatar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/index/avatar.jsp").forward(request, response);
    }

    private void updatestatus(HttpServletRequest request, HttpServletResponse response) {
        User user = new User();
        try {
            BeanUtils.populate(user, request.getParameterMap());
            int count = userService.updateStatus(user);
            if (count > 0) {
                request.setAttribute("msg","保存成功!");
            } else {
                request.setAttribute("msg","保存失败!");
            }
            request.setAttribute("url","/userservlet?method=userlist&nowpage=1");
            request.getRequestDispatcher("/WEB-INF/admin/msg.jsp").forward(request,response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void userlist(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int nowpage = Integer.parseInt(request.getParameter("nowpage"));
        PageBean<User> pagebean = new PageBean<User>();
        pagebean.setNowpage(nowpage);
        request.setAttribute("pagebean", userService.findAll(pagebean));
        request.getRequestDispatcher("/WEB-INF/admin/userlist.jsp").forward(request, response);
    }

    private void logout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.getSession().removeAttribute("user");
        response.sendRedirect("/");
    }

    private void login(HttpServletRequest request, HttpServletResponse response) {
        User user = new User();
        try {
            BeanUtils.populate(user, request.getParameterMap());
            User dbUset = userService.findByUnameAndUpassword(user);
            if (dbUset != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", dbUset);
                response.sendRedirect("/index.jsp");
            } else {
                request.setAttribute("msg", "用户登录失败!");
                request.getRequestDispatcher("/userlogin.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    //	private static final long serialVersionUID = 1L;
//
//	/**
//	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		String method = request.getParameter("method");
//		 if("userlist".equals(method)){
//			this.userlist(request,response);
//		}else if("findname".equals(method)){
//			this.findname(request,response);
//		}else if("register".equals(method)){
//			this.register(request,response);
//		}else if("login".equals(method)){
//			this.login(request,response);
//		}
//		 else if("toadd".equals(method)){
//			 this.toadd(request,response);
//		 }
//	}
//
//	private void toadd(HttpServletRequest request, HttpServletResponse response) {
//	}
//
//	private void login(HttpServletRequest request, HttpServletResponse response) {
//		User login = new User();
//		try {
//			//将请求中的参数的map 设置到 admin对象里 . 符合的设置不符合的不设置
//			BeanUtils.populate(login, request.getParameterMap());
//			//调用 service层 登录的方法 拿到 关于 数据库中tadmin表和 role表的数据,并设置到session里
//			UserService us = new UserServiceImpl();// 三阶段 我们层次之间的耦合度非常高,框架来解决.
//			//从前向后编写代码的过程
//			AdminRole adminrole = us.login(login);
//			if (adminrole != null) {
//				HttpSession session = request.getSession();
//				session.setAttribute("adminrole", adminrole);
//				request.getRequestDispatcher("/WEB-INF/admin/main.jsp").forward(request, response);
//			} else {
//				request.setAttribute("msg", "管理员登录失败!");
//				request.getRequestDispatcher("/adminlogin.jsp").forward(request, response);
//			}
//		} catch (IllegalAccessException e) {
//			e.printStackTrace();
//		} catch (InvocationTargetException e) {
//			e.printStackTrace();
//		}
//	}
//
//	protected void register(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		//获取 用户的注册数据 并封装为 model User
//		User user = new User();
//		try {
//			BeanUtils.populate(user, request.getParameterMap());
////			System.out.println(123);
//			UserService us = new UserServiceImpl();
//			us.register(user);
//			request.setAttribute("msg", "注册成功!可以登录");
//			request.getRequestDispatcher("/userlogin.jsp").forward(request, response);
//		} catch (IllegalAccessException e) {
//			e.printStackTrace();
//		} catch (InvocationTargetException e) {
//			e.printStackTrace();
//		}
//	}
//
//	/**
//	 * 查找指定用户名是否在数据库存在
//	 */
//	protected void findname(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		String uname = request.getParameter("uname");
//		System.out.println(uname);
//		//线程睡眠5s. 演示.
//		try {
//			Thread.sleep(5000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		//调用service层去查数据库 ...
//		if ("lss".equals(uname)) {
//			//ajax 需要响应 一个字符串. ajax异步请求局部刷新!!!
//			response.getWriter().write("no");
//		}else{
//			response.getWriter().write("yes");
//		}
//
//	}
//	/**
//	 * 用户列表
//	 */
//	protected void userlist(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		//拿到查询的页码 .
//		int nowpage = Integer.parseInt(request.getParameter("nowpage"));
//		PageBean<User> pagebean = new PageBean<User>();
//		pagebean.setNowpage(nowpage);//封装当前查询页
//		//如果你有需要 : 每页显示4条 ,如果没需要 就采用 bean里默认的3条
//		//pagebean.setPagesize(4);
//		//调用 sevice 方法 得到 pagebean
//		UserService us = new UserServiceImpl();
//		PageBean<User> sexyPagebean = us.userlistpage(pagebean);
//		//暂停 等后面层次的返回数据
//		request.setAttribute("pagebean", sexyPagebean);
//		//请求域中设置数据 ,转发页面.
//		request.getRequestDispatcher("/WEB-INF/admin/userlist.jsp").forward(request, response);
//	}
//
//	/**
//	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		doGet(request, response);
//	}

}
