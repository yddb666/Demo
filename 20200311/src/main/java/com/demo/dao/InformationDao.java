package com.demo.dao;

import com.demo.pojo.Information;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;
import java.util.Objects;


public interface InformationDao {

    /**
     * 新增
     *
     * @param information
     * @return
     */
    public int save(Information information);

    /**
     * 修改
     *
     * @param information
     * @return
     */
    public int update(Information information);

    /**
     * 删除
     *
     * @param id
     * @return
     */
    public int delete(Integer id);

    /**
     * 查询所有
     *
     * @return
     */
    public List<Information> findAll();

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    public Information findById(Integer id);

    /**
     * 根据title查询
     *
     * @param title
     * @return
     */
    public Information findByTitle(String title);

    /**
     * 根据type查询
     *
     * @param type
     * @return
     */
    List<Information> findByType(Integer type);

    /**
     * 查询收藏
     *
     * @param uId
     * @param iId
     * @return
     */
    Map<String, Objects> findFavorite(@Param("uId") Integer uId, @Param("iId") Integer iId);

    Integer addFavorite(@Param("uId") Integer id, @Param("iId") Integer iId);

    Integer deleteFavorite(@Param("uId") Integer id, @Param("iId") Integer iId);

    Integer deleteFavoriteByIid( @Param("iId") Integer iId);

    List<Map<String, Object>> findFavoriteByUid(Integer uid);

    List<Information> findByLikeTitle(String title);
}
