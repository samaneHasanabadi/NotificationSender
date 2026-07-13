package ir.exam.notificationsender.entity;

import lombok.NonNull;

public record Notification(@NonNull String message, @NonNull String receiver, @NonNull Priority priority) {

}
