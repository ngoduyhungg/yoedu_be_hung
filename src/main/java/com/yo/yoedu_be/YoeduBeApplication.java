package com.yo.yoedu_be;

import com.yo.yoedu_be.config.AppJwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(AppJwtProperties.class)
public class YoeduBeApplication {

    public static void main(String[] args) {
        SpringApplication.run(YoeduBeApplication.class, args);
    }

}
