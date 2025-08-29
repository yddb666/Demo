package com.demo.dao;

import com.demo.pojo.Activity;
import com.demo.pojo.User;

import java.util.List;

public interface ActivityDao {

    public List<Activity> findAll();

    public List<Activity> findByPage(String data1,String data2, int page, int size);

    public int save(Activity activity);

    public int delete(Integer id);

    public int update(Activity activity);

    public Activity findById(Integer id);

    public int findCount(String data1,String data2);

    public int apply(int aid, int uid);

    List<Integer> findApplyByUserId(Integer id);

    List<User> findApplyUser(int aid);
}
