package ir.exam.notificationsender.config;

import ir.exam.notificationsender.entity.Channel;
import ir.exam.notificationsender.entity.Priority;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "apps")
public class PriorityStrategyConfig {

    private Map<Priority, List<Channel>> priorityChannelMap;

    public Map<Priority, List<Channel>> getPriorityChannelMap() {
        return priorityChannelMap;
    }
    public void setPriorityChannelMap(Map<Priority, List<Channel>> priorityChannelMap) {
        this.priorityChannelMap = priorityChannelMap;
    }
}
