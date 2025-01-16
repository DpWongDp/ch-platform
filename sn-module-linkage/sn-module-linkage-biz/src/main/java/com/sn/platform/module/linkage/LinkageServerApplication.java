package com.sn.platform.module.linkage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.bus.jackson.RemoteApplicationEventScan;

/**
 * 项目的启动类
 */
@SpringBootApplication
@RemoteApplicationEventScan
public class LinkageServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(LinkageServerApplication.class, args);
    }

}
