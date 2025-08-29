package com.server.dao;

import com.server.login.beans.Department;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-11-23
 */
public interface DepartmentDao {
    List<Department> findDepartmentAll();
}
