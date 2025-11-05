package org.example.msblindbox_se181559;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsBlindBoxSe181559Application {

    public static void main(String[] args) {
        SpringApplication.run(MsBlindBoxSe181559Application.class, args);
    }

}
