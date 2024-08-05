package com.sn.platform.module.rules;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * 规则引擎启动类
 *
 * @author laona
 * @since 2023/11/22
 */
@EnableCaching
@SpringBootApplication
public class RulesServerApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(RulesServerApplication.class, args);
    }
}
