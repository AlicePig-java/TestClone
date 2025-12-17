package com.ytzhu.flybird;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class FlyBirdApplication {

    public static void main(String[] args) {
        log.info("=========SpringApplication正在启动==========");

        SpringApplication.run(FlyBirdApplication.class, args);

        log.info("=========SpringApplication启动成功==========");
    }

}
