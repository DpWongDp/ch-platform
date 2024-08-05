package com.sn.platform.module.risk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * @author laona
 * @since 2023/10/20
 */
@EnableAspectJAutoProxy
@SpringBootApplication
public class RiskServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RiskServerApplication.class, args);
    }
    

}
