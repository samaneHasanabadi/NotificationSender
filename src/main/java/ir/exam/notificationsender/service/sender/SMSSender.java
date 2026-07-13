package ir.exam.notificationsender.service.sender;

import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Notification;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SMSSender implements NotificationSender {
    private final Logger logger = LoggerFactory.getLogger("custom");
    @Override
    public void send(@NonNull Notification notification) {
        logger.info(notification + " is send via sms");
    }

    @Override
    public Channel channel() {
        return Channel.SMS;
    }
}
