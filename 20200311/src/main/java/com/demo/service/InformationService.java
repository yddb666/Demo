
package com.demo.service;

import com.demo.pojo.Information;

import java.util.List;
import java.util.Map;
import java.util.Objects;


public interface InformationService {
	/**
	 * 新增
	 * @param information
	 * @return
	 */
	public int save(Information information);

	/**
	 * 修改
	 * @param information
	 * @return
	 */
	public int update(Information information);

	/**
	 * 删除
	 * @param id
	 * @return
	 */
	public int delete(Integer id);

	/**
	 * 查询所有
	 * @return
	 */
	public List<Information> findAll();

	/**
	 * 根据id查询
	 * @param id
	 * @return
	 */
	public Information findById(Integer id);

	/**
	 * 根据title查询
	 * @param title
	 * @return
	 */
	public Information findByTitle(String title);

	/**
	 * 根据type查询
	 * @param type
	 * @return
	 */
    List<Information> findByType(Integer type);

	/**
	 * 查询收藏
	 * @param uId
	 * @param iId
	 * @return
	 */
	Map<String, Objects> findFavorite(Integer uId,Integer iId);

	Integer favorite(Integer id, Integer iId, Boolean status);

	List<Map<String, Object>> findFavoriteByUid(Integer user);

	List<Information> findByLikeTitle(String title);
}
