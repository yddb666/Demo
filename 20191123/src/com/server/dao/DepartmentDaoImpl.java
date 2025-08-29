package com.server.dao;

import com.server.login.beans.Department;
import com.server.utils.ConnectionUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-11-23
 */
public class DepartmentDaoImpl implements DepartmentDao{
    @Override
    public List<Department> findDepartmentAll() {
        List<Department> depts =  new ArrayList<Department>();
        try {
            Connection conn = ConnectionUtils.getConn();
            String sql="select d.id,d.dept_name from tbl_dept d";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Department dept = new Department();
                dept.setId(rs.getInt("id"));
                dept.setDeptName(rs.getString("dept_name"));
                depts.add(dept);
            }
            return depts;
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
