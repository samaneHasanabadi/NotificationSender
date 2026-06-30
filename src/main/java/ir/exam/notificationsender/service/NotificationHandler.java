package ir.exam.notificationsender.service;

import ir.exam.notificationsender.config.NotificationSenderStatusConfig;
import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Notification;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NotificationHandler {
    private final Map<Channel, NotificationSender> notificationSenderMap;
    private final List<NotificationSender> notificationSenderList;
    private final NotificationSenderStatusConfig config;

    public NotificationHandler(List<NotificationSender> notificationSenderList, NotificationSenderStatusConfig config) {
        this.notificationSenderList = notificationSenderList;
        this.config = config;
        notificationSenderMap = new HashMap<>();
        for (NotificationSender notificationSender : notificationSenderList) {
            if (!config.getDisableSenders().contains(notificationSender.channel()))
                notificationSenderMap.put(notificationSender.channel(), notificationSender);
        }
    }

    public void sendNotification(Channel channel, Notification notification) {
        NotificationSender notificationSender = notificationSenderMap.get(channel);
        if (notificationSender == null)
            throw new RuntimeException("notification sender not found");
        notificationSender.send(notification);
    }
}
