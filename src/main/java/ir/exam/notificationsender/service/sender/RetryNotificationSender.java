package ir.exam.notificationsender.service.sender;

import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Notification;
import ir.exam.notificationsender.exception.SenderUnavailableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RetryNotificationSender implements NotificationSender {

    private final NotificationSender delegate;

    public RetryNotificationSender(NotificationSender delegate) {
        this.delegate = delegate;
    }

    private final Logger logger = LoggerFactory.getLogger("custom");

    @Override
    public void send(Notification notification) {

        for (int i = 0; i < 3; i++) {

            try {

                delegate.send(notification);

                return;

            } catch (Exception e) {

                logger.warn(e.getMessage());
            }

        }

        throw new SenderUnavailableException();

    }

    @Override
    public Channel channel() {
        return delegate.channel();
    }

}
