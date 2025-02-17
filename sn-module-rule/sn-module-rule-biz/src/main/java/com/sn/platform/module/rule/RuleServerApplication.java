package com.sn.platform.module.rule;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 规则引擎启动类
 *
 * @author laona
 * @since 2024/10/16
 */
@EnableCaching
@EnableScheduling
@SpringBootApplication
public class RuleServerApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(RuleServerApplication.class, args);
    }
}
