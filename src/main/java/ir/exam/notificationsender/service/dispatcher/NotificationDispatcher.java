package ir.exam.notificationsender.service.dispatcher;

import ir.exam.notificationsender.entity.Notification;
import ir.exam.notificationsender.service.processor.NotificationProcessor;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class NotificationDispatcher {

    private final NotificationProcessor notificationProcessor;

    public void sendNotification(Notification notification) throws Exception {
        notificationProcessor.process(notification);
    }
}
