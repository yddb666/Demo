
package com.demo.service;


import com.demo.pojo.Comment;

import java.util.List;


public interface CommentService {
	/**
	 * 新增
	 * @param comment
	 * @return
	 */
	public int save(Comment comment);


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
	public List<Comment> findByInformation(Integer information);
}
