package demo.bdd.configuration;

import com.ulisesbocchio.jasyptspringboot.annotation.EnableEncryptableProperties;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties
@EnableEncryptableProperties
@Data
public class TestConfig {
    private String baseUrl;
    private User authenticatedUser;

    @Data
    public static class User{
        private String username;
        private String password;
    }
}
