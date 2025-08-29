package cn.demo.dao;

import cn.demo.pojo.Goods;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-11-20
 */
public interface IGoodsDao {
    public List<Goods> findAllByIdOrName(String searchId, String searchName);

    public void update(Goods goods);

    public void delete(String id);

    public void save(Goods goods);
}
