package ir.exam.notificationsender.config;

import ir.exam.notificationsender.entity.Channel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

@Configuration
@ConfigurationProperties(prefix = "app")
@Getter
@Setter
public class NotificationSenderConfig {

//    @Value("${app.disableSenders}")

    private Set<Channel> disableSenders;

    public Set<Channel> getDisableSenders() {
        return disableSenders;
    }

    public void setDisableSenders(Set<Channel> disableSenders) {
        this.disableSenders = disableSenders;
    }
}
