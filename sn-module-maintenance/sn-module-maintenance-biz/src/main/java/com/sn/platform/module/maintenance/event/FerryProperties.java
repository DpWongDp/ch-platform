package com.sn.platform.module.maintenance.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Set;

/**
 * <h1>摆渡数据表配置</h1>
 * @author laona
 * @since 2024-07-08
 */
@Getter
@Setter
@Configuration
@ConfigurationProperties("ferry")
public class FerryProperties {
    /**
     * 需要摆渡的数据表
     */
    Set<String> includeTables;
    
    /**
     * 不需要摆渡的数据表
     */
    Set<String> excludedTables;
}
