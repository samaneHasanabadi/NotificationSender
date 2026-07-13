package ir.exam.notificationsender.service.processor;

import ir.exam.notificationsender.config.NotificationSenderConfig;
import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Notification;
import ir.exam.notificationsender.entity.Priority;
import ir.exam.notificationsender.exception.NotificationException;
import ir.exam.notificationsender.exception.PriorityStrategyNotFoundException;
import ir.exam.notificationsender.service.priority.PriorityStrategy;
import ir.exam.notificationsender.service.sender.NotificationContext;
import ir.exam.notificationsender.service.sender.NotificationSender;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class NotificationProcessor {

    private final Map<Channel, NotificationSender> senderMap;
    private final Map<Priority, PriorityStrategy> strategyMap;

    public NotificationProcessor(List<NotificationSender> senders, List<PriorityStrategy> priorityStrategies, NotificationSenderConfig config) {
        senderMap = Map.copyOf(senders.stream().filter(n -> !config.getDisableSenders().contains(n.channel()))
                .collect(Collectors.toMap(NotificationSender::channel, Function.identity(), (a, b) -> {
                    throw new IllegalArgumentException();
                })));

        strategyMap = Map.copyOf(priorityStrategies.stream()
                .collect(Collectors.toMap(PriorityStrategy::priority, Function.identity(), (a, b) -> {
                    throw new IllegalArgumentException();
                })));
    }

    public void process(Notification notification) throws NotificationException {
        PriorityStrategy strategy =
                strategyMap.get(notification.priority());
        if (strategy == null)
            throw new PriorityStrategyNotFoundException("priority strategy not found");
        strategy.handle(notification, new NotificationContext(senderMap));
    }
}
