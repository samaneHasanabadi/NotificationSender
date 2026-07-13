package ir.exam.notificationsender.service.sender;

import ir.exam.notificationsender.entity.Channel;

import java.util.Map;

public record NotificationContext(Map<Channel, NotificationSender> senders) {
}
