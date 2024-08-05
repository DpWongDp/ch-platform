package com.sn.platform.framework.file.config;

import com.sn.platform.framework.file.core.client.FileClientFactory;
import com.sn.platform.framework.file.core.client.FileClientFactoryImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * 文件配置类
 *
 * @author ""
 */
@AutoConfiguration
public class SnFileAutoConfiguration {

    @Bean
    public FileClientFactory fileClientFactory() {
        return new FileClientFactoryImpl();
    }

}
