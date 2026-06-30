package ir.exam.notificationsender.config;

import ir.exam.notificationsender.entity.Channel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
@Getter
@Setter
public class NotificationSenderStatusConfig {

    @Value("${app.disableSenders}")
    private Set<Channel> disableSenders;
}
