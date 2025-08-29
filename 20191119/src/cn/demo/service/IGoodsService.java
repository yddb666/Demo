package cn.demo.service;

import cn.demo.pojo.Goods;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-11-20
 */
public interface IGoodsService {
    public List<Goods> findAllByIdOrName(String searchId, String searchName);

    public Goods findById(String id);

    public void delete(String id);

    public void update(Goods goods);

    public void save(Goods goods);
}
