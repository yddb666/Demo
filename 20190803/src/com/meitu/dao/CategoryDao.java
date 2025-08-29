package com.meitu.dao;

import com.meitu.bean.Category;

import java.util.List;

public interface CategoryDao {


    Category findById(int pid);

    int add(Category category);

    List<Category> findByPid(int pid);

    int delete(int id);

    int update(Category category);
}
