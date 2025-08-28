package site.viosmash.swagger;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "web.swagger")
@Data
public class SwaggerProperties {
    private String openapi;
    private String server;
    private Author author;
    private Info info;
    @Data
    public  static class Info {
        private String title;
        private String description;
        private String version;
    }

    @Data
    public static class Author {
        private String firstName;
        private String lastName;
    }
}
