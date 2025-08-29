package com.demo.service.impl;

import com.demo.dao.AdvertisingDao;
import com.demo.pojo.Advertising;
import com.demo.service.AdvertisingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
/* @Transactional */
public class AdvertisingServiceImpl implements AdvertisingService {

	@Autowired
	private AdvertisingDao advertisingDao;

	@Override
	public List<Advertising> findAll() {
		return advertisingDao.findAll();
	}

	@Override
	public int delete(Integer id) {
		return advertisingDao.delete(id);
	}

	@Override
	public int save(Advertising add) {
		return advertisingDao.save(add);
	}

	@Override
	public Advertising findById(Integer id) {
		return advertisingDao.findById(id);
	}

	@Override
	public int update(Advertising advertising) {
		return advertisingDao.update(advertising);
	}

}
