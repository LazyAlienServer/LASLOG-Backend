package com.las.laslogbackendsso;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class LaslogBackendSsoApplication {

    public static void main(String[] args) {
        SpringApplication.run(LaslogBackendSsoApplication.class, args);
    }

}
