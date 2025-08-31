package learn.springproj.restapi.sampleapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "learn.springproj.restapi")
@EntityScan("learn.springproj.restapi.entity")
@EnableJpaRepositories("learn.springproj.restapi.repository")
public class SampleapiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SampleapiApplication.class, args);
    }
}