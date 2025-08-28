package site.viosmash;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import site.viosmash.jwt.JwtProperties;
import site.viosmash.swagger.SwaggerProperties;

@SpringBootApplication
@EnableConfigurationProperties({
        JwtProperties.class,
        SwaggerProperties.class
})
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
