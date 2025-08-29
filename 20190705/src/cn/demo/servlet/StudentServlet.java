package cn.demo.servlet;

import cn.demo.pojo.Student;
import cn.demo.service.StudentService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class StudentServlet extends HttpServlet {
    private StudentService studentService = new StudentService();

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
        } else if (action.equals("delete")) {
            delete(request, response);
        } else if (action.equals("saveOrUpdate")) {
            saveOrUpdate(request, response);
        }
    }

    private void saveOrUpdate(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取学员id
        String stId = request.getParameter("stId");
        //获取学员名称
        String stName = request.getParameter("stName");
        //获取学员性别
        String stSex = request.getParameter("stSex");
        //获取学员年龄
        String stAge = request.getParameter("stAge");
        //获取学员状态
        String stState = request.getParameter("stState");
        //获取学员电话
        String stTel = request.getParameter("stTel");
        //封装成对象
        Student student = new Student(stName, stSex, stAge, stTel, stState);
        //判断学员id是否为null&&判断学员id是否为""
        if (stId != null && !stId.trim().equals("")) {
            //封装学员id
            student.setStId(Integer.parseInt(stId));
            //修改
            studentService.update(student);
        } else {
            //保存
            studentService.save(student);
        }
        //重定向至列表
        response.sendRedirect("student?action=list");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取学员id
        String id = request.getParameter("id");
        //删除
        studentService.delete(id);
        //重定向至列表
        response.sendRedirect("student?action=list");
    }

    private void toEdit(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //获取学员id
        String id = request.getParameter("id");
        //查询学员
        Student student = studentService.findById(Integer.parseInt(id));
        //将学员对象放至请求域中
        request.setAttribute("student", student);
        //转发到edit.jsp
        request.getRequestDispatcher("edit.jsp").forward(request, response);
    }

    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取学员id
        String searchId = request.getParameter("searchId");
        //查询数据
        List<Student> studentList = studentService.findAllByStId(searchId);
        //将数据对象放至请求域中
        request.setAttribute("list", studentList);
        //转发到list.jsp
        request.getRequestDispatcher("list.jsp").forward(request, response);
    }
}
