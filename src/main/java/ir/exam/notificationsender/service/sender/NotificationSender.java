package ir.exam.notificationsender.service.sender;

import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Notification;

public interface NotificationSender {

    void send(Notification notification);

    Channel channel();
}
