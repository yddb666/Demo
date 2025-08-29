package com.demo.service.impl;

import com.demo.dao.TypeDao;
import com.demo.pojo.Type;
import com.demo.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
/* @Transactional */
public class TypeServiceImpl implements TypeService {

	@Autowired
	private TypeDao typeDao;

	@Override
	public List<Type> findAll() {
		return typeDao.findAll();
	}

	@Override
	public int delete(Integer id) {
		return typeDao.delete(id);
	}

	@Override
	public int save(Type add) {
		return typeDao.save(add);
	}

	@Override
	public Type findById(Integer id) {
		return typeDao.findById(id);
	}

	@Override
	public int update(Type type) {
		return typeDao.update(type);
	}

	@Override
	public Type findByName(String name) {
		return typeDao.findByName(name);
	}

}
