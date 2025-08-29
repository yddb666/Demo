package com.meitu.service;

import com.meitu.bean.Category;

import java.util.List;

public interface CategoryService {

    List<Category> findByPid(int pid);

    int add(Category category);

    Category findById(int id);

    int delete(int id);

}
