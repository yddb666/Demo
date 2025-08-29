package com.server.servlet.employee;

import com.server.dao.EmployeeDao;
import com.server.dao.EmployeeDaoImpl;
import com.server.login.beans.Employee;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class FindServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		EmployeeDao employeeDao = new EmployeeDaoImpl();
		String search = request.getParameter("search");
		//如果没有查询所有
		List<Employee> list;
		if (search!=null&&!"".equals(search)){
			list =  employeeDao.findEmployeeByLastName(search);
		}else {
			list=employeeDao.findEmployeeAll();
		}

			request.setAttribute("list",list);
			request.getRequestDispatcher("employee_list.jsp").forward(request, response);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
