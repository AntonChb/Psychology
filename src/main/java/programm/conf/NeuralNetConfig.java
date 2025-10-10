package programm.conf;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "neural.net.api")
public class NeuralNetConfig {
    private String url;
    private String key;
}
