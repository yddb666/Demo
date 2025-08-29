package com.meitu.service.impl;

import com.meitu.bean.Category;
import com.meitu.dao.CategoryDao;
import com.meitu.dao.impl.CategoryDaoImpl;
import com.meitu.service.CategoryService;

import java.util.List;

public class CategoryServiceImpl implements CategoryService{

	private CategoryDao categoryDao = new CategoryDaoImpl();


	@Override
    public List<Category> findByPid(int pid) {
		return  categoryDao.findByPid(pid);
    }

    @Override
    public int add(Category category) {
	    if (category.getCid()!=null&&category.getCid()!=0){
            return  categoryDao.update(category);
        }else{
            return  categoryDao.add(category);
        }
    }

    @Override
    public Category findById(int id) {
        return categoryDao.findById(id);
    }

    @Override
    public int delete(int id) {
	    return categoryDao.delete(id);
    }

}
