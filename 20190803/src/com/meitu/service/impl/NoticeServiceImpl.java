package com.meitu.service.impl;

import com.meitu.bean.Notice;
import com.meitu.bean.PageBean;
import com.meitu.dao.NoticeDao;
import com.meitu.dao.impl.NoticeDaoImpl;
import com.meitu.service.NoticeService;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-08-06
 */
public class NoticeServiceImpl implements NoticeService {
    private NoticeDao noticeDao = new NoticeDaoImpl();

    @Override
    public PageBean<Notice> findAll(PageBean<Notice> pagebean) {
        int total = noticeDao.findCount();
        pagebean.setTotal(total);
        List<Notice> datas = noticeDao.findAll(pagebean);
        pagebean.setDatas(datas);
        return pagebean;
    }

    @Override
    public Notice findById(int id) {
        return noticeDao.findById(id);
    }

    @Override
    public int delete(int parseInt) {
        return noticeDao.delete(parseInt);
    }

    @Override
    public int add(Notice notice) {
        if(notice.getNid()!=null){
            return noticeDao.update(notice);
        }else{
            notice.setNstate(0);
            return noticeDao.add(notice);
        }
    }

    @Override
    public int updateStatus(Notice notice) {
       return noticeDao.updateStatus(notice);
    }

    @Override
    public List<Notice> find() {
        return noticeDao.find();
    }
}
