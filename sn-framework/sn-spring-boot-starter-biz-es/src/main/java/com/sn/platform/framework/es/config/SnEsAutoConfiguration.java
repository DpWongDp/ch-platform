package com.sn.platform.framework.es.config;


import org.dromara.easyes.starter.register.EsMapperScan;
import org.springframework.boot.autoconfigure.AutoConfiguration;

/**
 * @author laona
 * @since 2024-05-15
 */
@AutoConfiguration
@EsMapperScan("com.sn.platform.framework.es.mapper")
public class SnEsAutoConfiguration {

}
