package ir.exam.notificationsender.service.sender;

import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailSender implements NotificationSender {
    private final Logger logger = LoggerFactory.getLogger("custom");

    @Override
    @CircuitBreaker(name="email")
    public void send(Notification notification) {
        logger.info(notification + " is send via Email");
    }

    @Override
    public Channel channel() {
        return Channel.EMAIL;
    }
}
