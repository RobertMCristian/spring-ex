package org.example.sqch11ex1.configuration;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "org.example.sqch11ex1.clients")
public class ProjectConfig {

}
