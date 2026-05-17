package com.yunlc.baas.service.impl;

import com.yunlc.PageList;
import com.yunlc.baas.dao.NotificationMapper;
import com.yunlc.baas.model.Notification;
import com.yunlc.baas.service.NotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService  {

    @Autowired
    private NotificationMapper mapper;

    @Override
    public Notification selectNotificationForUserById(String id, int userId) {
        return mapper.selectNotificationForUserById(id, userId);
    }

    @Override
    public int updateNotifierForRead(String notificationId, int userId) {
        return mapper.updateNotifierForRead(notificationId, userId);
    }

    @Override
    public PageList<Notification> selectNotificationListForUser(int userId, String keyword, int pageNo, int pageSize) {
        PageList<Notification> pglist = new PageList<>(pageNo, pageSize);
        pglist.setTotal(mapper.countNotificationListForUser(userId, keyword));
        if (pglist.getTotal() > 0) {
            pglist.setList(mapper.selectNotificationListForUser(userId, keyword, pglist.getOffset(), pageSize));
        }
        return pglist;
    }
}
