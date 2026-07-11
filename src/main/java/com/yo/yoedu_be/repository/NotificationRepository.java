package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.Notification;
import com.yo.yoedu_be.domain.enums.NotificationRecipientType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {
    java.util.List<Notification> findByRecipientTypeAndRecipientRefIdOrderByCreatedAtDesc(NotificationRecipientType recipientType, Long recipientRefId);
}
