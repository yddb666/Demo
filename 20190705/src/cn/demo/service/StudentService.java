package cn.demo.service;

import cn.demo.dao.StudentDao;
import cn.demo.pojo.Student;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-07-06
 */
public class StudentService {
    private StudentDao studentDao = new StudentDao();

    public List<Student> findAllByStId(String searchId) {
        if (searchId != null && !searchId.trim().equals("")) {
            return studentDao.findAllByStId(Integer.parseInt(searchId));
        } else {
            return studentDao.findAll();
        }
    }

    public Student findById(Integer id) {
        List<Student> studentList = studentDao.findAllByStId(id);
        return studentList.size() > 0 ? studentList.get(0) : null;
    }

    public void delete(String id) {
        studentDao.delete(id);
    }

    public void update(Student student) {
        studentDao.update(student);
    }

    public void save(Student student) {
        studentDao.save(student);
    }
}
