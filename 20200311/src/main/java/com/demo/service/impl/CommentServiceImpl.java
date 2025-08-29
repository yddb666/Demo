package com.demo.service.impl;

import com.demo.dao.CommentDao;
import com.demo.pojo.Comment;
import com.demo.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
/* @Transactional */
public class CommentServiceImpl implements CommentService {

	@Autowired
	private CommentDao commentDao;

	@Override
	public List<Comment> findByInformation(Integer information) {
		return commentDao.findByInformation(information);
	}

	@Override
	public int delete(Integer id) {
		return commentDao.delete(id);
	}

	@Override
	public int save(Comment add) {
		return commentDao.save(add);
	}
}
