package com.demo.service.impl;

import com.demo.mapper.StudentMapper;
import com.demo.pojo.PageResult;
import com.demo.pojo.Student;
import com.demo.service.StudentService;
import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * StudentServiceImpl 服务接口实现类
 * @date 2019-11-25 16:36:31
 * @version 1.0
 */
@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentMapper studentMapper;

	/** 添加方法 */
	public void save(Student student){
		try {
			studentMapper.insertSelective(student);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(Student student){
		try {
			studentMapper.updateByPrimaryKeySelective(student);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			studentMapper.deleteByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example example = new Example(Student.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			studentMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public Student findOne(Serializable id){
		try {
			return studentMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 查询全部 */
	public List<Student> findAll(){
		try {
			return studentMapper.selectAll();
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageResult findByPage(Student student, int page, int rows){
		try {
			Example example = new Example(Student.class);
            Example.Criteria criteria = example.createCriteria();
            if (student.getId() != null) {
                criteria.andEqualTo("id", student.getId());
            }
            if (!StringUtils.isEmpty(student.getName())) {
                criteria.andEqualTo("name", student.getName());
            }
            if (!StringUtils.isEmpty(student.getSex())) {
                criteria.andEqualTo("sex", student.getSex());
            }
            if (student.getCId() != null) {
                criteria.andEqualTo("cId", student.getCId());
            }
            if (!StringUtils.isEmpty(student.getPoliticalStatus())) {
                criteria.andEqualTo("politicalStatus", student.getPoliticalStatus());
            }
			PageInfo<Student> pageInfo = PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					@Override
					public void doSelect() {
						studentMapper.selectByExample(example);
					}
				});
			return new PageResult(pageInfo.getPages(),pageInfo.getList());
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

    @Override
    public List<Map<String,String>> findStudentList() {
        return studentMapper.findStudentList();
    }

}