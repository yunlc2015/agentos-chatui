package com.yunlc.baas.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.yunlc.baas.model.Notification;

import java.util.List;

@Repository
public interface NotificationMapper {

    Notification selectNotificationForUserById(
            @Param("id") String id,
            @Param("userId") int userId);

    int updateNotifierForRead(
            @Param("notificationId") String notificationId,
            @Param("userId") int userId);

    int countNotificationListForUser(
            @Param("userId") int userId,
            @Param("keyword") String keyword);

    List<Notification> selectNotificationListForUser(
            @Param("userId") int userId,
            @Param("keyword") String keyword,
            @Param("offset") int offset,
            @Param("limit") int limit);
}
