package com.demo.service.impl;

import com.demo.dao.InformationDao;
import com.demo.pojo.Information;
import com.demo.service.InformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;


@Service
/* @Transactional */
public class InformationServiceImpl implements InformationService {

    @Autowired
    private InformationDao informationDao;

    @Override
    public List<Information> findAll() {
        return informationDao.findAll();
    }

    @Override
    public int delete(Integer id) {

        return informationDao.delete(id);
    }

    @Override
    public int save(Information add) {
        return informationDao.save(add);
    }

    @Override
    public Information findById(Integer id) {
        return informationDao.findById(id);
    }

    @Override
    public int update(Information information) {
        return informationDao.update(information);
    }

    @Override
    public Information findByTitle(String title) {
        return informationDao.findByTitle(title);
    }

    @Override
    public List<Information> findByType(Integer type) {
        return informationDao.findByType(type);
    }

    @Override
    public Map<String, Objects> findFavorite(Integer uId, Integer iId) {
        return informationDao.findFavorite(uId, iId);
    }

    @Override
    public Integer favorite(Integer id, Integer iId, Boolean status) {
        if (status) {
            return informationDao.addFavorite(id, iId);
        } else {
            return informationDao.deleteFavorite(id, iId);
        }

    }

    @Override
    public List<Map<String, Object>> findFavoriteByUid(Integer user) {
        return informationDao.findFavoriteByUid(user);
    }

    @Override
    public List<Information> findByLikeTitle(String title) {
        return informationDao.findByLikeTitle(title);
    }

}
