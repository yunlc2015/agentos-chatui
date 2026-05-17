package com.yunlc.baas.service;

import com.yunlc.PageList;
import com.yunlc.baas.model.Notification;

public interface NotificationService {
    Notification selectNotificationForUserById(
            String id, int userId);

    int updateNotifierForRead(String notificationId, int userId);

    PageList<Notification> selectNotificationListForUser(
            int userId, String keyword, int pageNo, int pageSize);
}
