package com.server.dao;

import com.server.login.beans.Employee;

import java.util.List;

public interface EmployeeDao {
    List<Employee> findEmployeeAll();

    Employee findEmployeeByid(String id);

    void update(Employee emp);

    void save(Employee emp);

    List<Employee> findEmployeeByLastName(String search);
}
