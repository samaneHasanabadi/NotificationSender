package ir.exam.notificationsender.service;

import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Notification;
import org.springframework.stereotype.Service;

@Service
public class SMSSender implements NotificationSender {
    @Override
    public void send(Notification notification) {
        System.out.println(notification + " is send via sms");
    }

    @Override
    public Channel channel() {
        return Channel.SMS;
    }
}
