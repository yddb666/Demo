package com.server.dao;

import com.server.login.beans.Department;
import com.server.login.beans.Employee;
import com.server.utils.ConnectionUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao{

	@Override
	public List<Employee> findEmployeeAll() {
		List<Employee> emps =  new ArrayList<Employee>();
		try {
			Connection conn = ConnectionUtils.getConn();
			String sql="select e.id eid,e.last_name,e.email,e.gender,d.id did ,d.dept_name "+
			"from tbl_employee e,tbl_dept d where e.d_id =d.id";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Employee employee = new Employee();
				employee.setId(rs.getInt("eid"));
				employee.setEmail(rs.getString("email"));
				employee.setLastName(rs.getString("last_name"));
				employee.setGender(rs.getInt("gender"));

				Department dept = new Department();
				dept.setId(rs.getInt("did"));
				dept.setDeptName(rs.getString("dept_name"));

				employee.setDept(dept);
				emps.add(employee);

			}
			return emps;
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}finally{
			try {
				ConnectionUtils.Closeconn();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		return null;
	}

	@Override
	public Employee findEmployeeByid(String id) {
		try {
			Connection conn = ConnectionUtils.getConn();
			String sql="select e.id eid,e.last_name,e.email,e.gender,d.id did ,d.dept_name from tbl_employee e,tbl_dept d where e.d_id =d.id and e.id = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setObject(1,id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				Employee employee = new Employee();
				employee.setId(rs.getInt("eid"));
				employee.setLastName(rs.getString("last_name"));
				employee.setEmail(rs.getString("email"));

				employee.setGender(rs.getInt("gender"));

				Department dept = new Department();
				dept.setId(rs.getInt("did"));
				dept.setDeptName(rs.getString("dept_name"));

				employee.setDept(dept);
				return employee;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}finally{
			try {
				ConnectionUtils.Closeconn();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return null;
	}

    @Override
    public void update(Employee emp) {
		try {
			Connection conn = ConnectionUtils.getConn();
			String sql=" UPDATE `tbl_employee` SET `last_name` = ?, `email` = ?, `gender` = ?, `d_id` = ? WHERE `id` =?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1,emp.getLastName());
			ps.setString(2,emp.getEmail());
			ps.setInt(3,emp.getGender());
			ps.setInt(4,emp.getDept().getId());
			ps.setInt(5,emp.getId());
			 ps.executeUpdate();


		} catch (Exception e) {
			e.printStackTrace();
		}finally{
			try {
				ConnectionUtils.Closeconn();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
    }

	@Override
	public void save(Employee emp) {
		try {
			Connection conn = ConnectionUtils.getConn();
			String sql="INSERT INTO `tbl_employee`(`id`, `last_name`, `email`, `gender`, `d_id`) VALUES (null, ?, ?, ?, ?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1,emp.getLastName());
			ps.setString(2,emp.getEmail());
			ps.setInt(3,emp.getGender());
			ps.setInt(4,emp.getDept().getId());
			ps.execute();


		} catch (Exception e) {
			e.printStackTrace();
		}finally{
			try {
				ConnectionUtils.Closeconn();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

    @Override
    public List<Employee> findEmployeeByLastName(String search) {

		List<Employee> emps =  new ArrayList<Employee>();
		try {
			Connection conn = ConnectionUtils.getConn();
			String sql="select e.id eid,e.last_name,e.email,e.gender,d.id did ,d.dept_name "+
					"from tbl_employee e,tbl_dept d where e.d_id =d.id and e.last_name like '%"+search+"%'";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Employee employee = new Employee();
				employee.setId(rs.getInt("eid"));
				employee.setEmail(rs.getString("email"));
				employee.setLastName(rs.getString("last_name"));
				employee.setGender(rs.getInt("gender"));

				Department dept = new Department();
				dept.setId(rs.getInt("did"));
				dept.setDeptName(rs.getString("dept_name"));

				employee.setDept(dept);
				emps.add(employee);

			}
			return emps;


		} catch (Exception e) {
			e.printStackTrace();
		}finally{
			try {
				ConnectionUtils.Closeconn();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return null;
    }

}
