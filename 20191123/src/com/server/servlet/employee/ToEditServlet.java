package com.server.servlet.employee;

import com.server.dao.DepartmentDao;
import com.server.dao.DepartmentDaoImpl;
import com.server.dao.EmployeeDao;
import com.server.dao.EmployeeDaoImpl;
import com.server.login.beans.Department;
import com.server.login.beans.Employee;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ToEditServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        EmployeeDao employeeDao = new EmployeeDaoImpl();
        DepartmentDao departmentDao = new DepartmentDaoImpl();
        //获取提交过来的参数
        String id = request.getParameter("id");
        //判断是否有参数
        if (!"".equals(id)) {
            //如果有根据id查询
            Employee employee = employeeDao.findEmployeeByid(id);
            request.setAttribute("emp", employee);
        }
        List<Department> departmentList = departmentDao.findDepartmentAll();
        request.setAttribute("deptList", departmentList);

        request.getRequestDispatcher("employee_edit.jsp").forward(request, response);

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

}
