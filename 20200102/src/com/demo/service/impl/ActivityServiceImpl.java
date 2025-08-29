package com.demo.service.impl;

import com.demo.pojo.Activity;
import com.demo.dao.ActivityDao;
import com.demo.dao.impl.ActivityDaoImpl;
import com.demo.pojo.User;
import com.demo.service.ActivityService;
import java.util.List;

public class ActivityServiceImpl implements ActivityService {

    private ActivityDao activityDao = new ActivityDaoImpl();

    public List<Activity> findAll(){
        return activityDao.findAll();
    }

    public List<Activity> findByPage(String data1,String data2,int page,int size){
        return activityDao.findByPage(data1,data2,page,size);
    }

    public int save(Activity activity){
        return activityDao.save(activity);
    }

    public int delete(Integer id){
        return activityDao.delete(id);
    }

    public int update(Activity activity){
        return activityDao.update(activity);
    }

    public Activity findById(Integer id){
        return activityDao.findById(id);
    }

    public int findCount(String data1,String data2){
        return activityDao.findCount(data1,data2);
    }

    public int apply(int aid, int uid) {
        Activity activity = activityDao.findById(aid);
        activity.setNum(activity.getNum()+1);
        activityDao.update(activity);
        return activityDao.apply(aid,uid);
    }

    public List<Integer> findApplyByUserId(Integer id) {
        return activityDao.findApplyByUserId(id);
    }

    public List<User> findApplyUser(int aid) {
        return activityDao.findApplyUser(aid);
    }
}
