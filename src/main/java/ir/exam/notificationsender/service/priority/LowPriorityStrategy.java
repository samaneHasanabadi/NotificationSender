package ir.exam.notificationsender.service.priority;

import ir.exam.notificationsender.entity.Notification;
import ir.exam.notificationsender.entity.Priority;
import ir.exam.notificationsender.service.QueueService;
import ir.exam.notificationsender.service.sender.NotificationContext;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class LowPriorityStrategy implements PriorityStrategy {

    private final QueueService queueService;

    @Override
    public Priority priority() {
        return Priority.LOW;
    }

    @Override
    public void handle(Notification notification, NotificationContext context) {
        queueService.enqueue(notification);
    }
}
