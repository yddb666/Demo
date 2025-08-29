package cn.demo.service.impl;

import cn.demo.dao.impl.GoodsDao;
import cn.demo.dao.IGoodsDao;
import cn.demo.pojo.Goods;
import cn.demo.service.IGoodsService;

import java.util.List;
import java.util.UUID;

/**
 * @author yindadaibiao
 * @date 2019-11-19
 */
public class GoodsService implements IGoodsService {
    private IGoodsDao goodsDao = new GoodsDao();

    public List<Goods> findAllByIdOrName(String searchId,String searchName) {
            return goodsDao.findAllByIdOrName(searchId,searchName);
    }

    public Goods findById(String id) {
        return goodsDao.findAllByIdOrName(id,null).get(0);
    }

    public void delete(String id) {
        goodsDao.delete(id);
    }

    public void update(Goods goods) {
        goodsDao.update(goods);
    }

    public void save(Goods goods) {
        goods.setId(UUID.randomUUID().toString());
        goodsDao.save(goods);
    }
}
