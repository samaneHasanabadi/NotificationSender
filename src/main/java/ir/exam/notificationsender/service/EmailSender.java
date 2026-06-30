package ir.exam.notificationsender.service;

import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Notification;
import org.springframework.stereotype.Service;

@Service
public class EmailSender implements NotificationSender {
    @Override
    public void send(Notification notification) {
        System.out.println(notification + "i send via Email");
    }

    @Override
    public Channel channel() {
        return Channel.EMAIL;
    }
}
