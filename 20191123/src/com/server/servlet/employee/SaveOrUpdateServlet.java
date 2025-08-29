package com.server.servlet.employee;

import com.server.dao.EmployeeDao;
import com.server.dao.EmployeeDaoImpl;
import com.server.login.beans.Department;
import com.server.login.beans.Employee;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class SaveOrUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		EmployeeDao employeeDao = new EmployeeDaoImpl();
		String id = request.getParameter("id");
		String lastName = request.getParameter("lastName");
		String email = request.getParameter("email");
		String gender = request.getParameter("gender");
		String deptId = request.getParameter("deptId");
		Employee emp = new Employee();
		emp.setEmail(email);
		emp.setGender(Integer.parseInt(gender));
		emp.setLastName(lastName);
		Department dept = new Department();
		dept.setId(Integer.parseInt(deptId));
		emp.setDept(dept);
		if(!"".equals(id)){
			emp.setId(Integer.parseInt(id));
			employeeDao.update(emp);
		}else{
			employeeDao.save(emp);
		}
		response.sendRedirect("empFindServlet");

	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
