package ir.exam.notificationsender.service.priority;

import ir.exam.notificationsender.config.PriorityStrategyConfig;
import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Notification;
import ir.exam.notificationsender.entity.Priority;
import ir.exam.notificationsender.exception.RetryNotificationSenderNotFoundException;
import ir.exam.notificationsender.service.sender.NotificationContext;
import ir.exam.notificationsender.service.sender.NotificationSender;
import ir.exam.notificationsender.service.sender.RetryDecoratorFactory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class HighPriorityStrategy implements PriorityStrategy {

    private final PriorityStrategyConfig config;
    private final RetryDecoratorFactory retryDecoratorFactory;

    @Override
    public Priority priority() {
        return Priority.HIGH;
    }

    @Override
    public void handle(Notification notification, NotificationContext context) throws RetryNotificationSenderNotFoundException {

        // retry
        // metrics
        // audit log

        for (Channel channel : config.getPriorityChannelMap().get(priority())) {
            NotificationSender notificationSender = context.senders().get(channel);
            if (notificationSender == null)
                continue;
            if (Channel.EMAIL.equals(channel))
                retryDecoratorFactory.wrap(notificationSender).send(notification);
            else
                notificationSender.send(notification);
        }
    }
}
