package ir.exam.notificationsender.service.priority;

import ir.exam.notificationsender.entity.Notification;
import ir.exam.notificationsender.entity.Priority;
import ir.exam.notificationsender.exception.RetryNotificationSenderNotFoundException;
import ir.exam.notificationsender.service.sender.NotificationContext;

public interface PriorityStrategy {
    Priority priority();

    void handle(Notification notification, NotificationContext context) throws RetryNotificationSenderNotFoundException;
}
