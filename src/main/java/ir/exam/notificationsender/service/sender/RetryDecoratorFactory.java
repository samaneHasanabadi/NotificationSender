package ir.exam.notificationsender.service.sender;

import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.exception.RetryNotificationSenderNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RetryDecoratorFactory {

    private final Map<Channel, RetryNotificationSender> map;

    public RetryDecoratorFactory(List<NotificationSender> senders) {
        map = Map.copyOf(senders.stream().collect(Collectors.toMap(NotificationSender::channel, RetryNotificationSender::new, (a, b) -> {
            throw new IllegalArgumentException();
        })));
    }

    public NotificationSender wrap(NotificationSender sender) throws RetryNotificationSenderNotFoundException {

        RetryNotificationSender retryNotificationSender = map.get(sender.channel());

        if (retryNotificationSender == null)
            throw new RetryNotificationSenderNotFoundException("retry notification sender not found");
        return retryNotificationSender;

    }

}
