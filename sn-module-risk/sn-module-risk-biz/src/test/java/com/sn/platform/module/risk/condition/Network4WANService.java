package com.sn.platform.module.risk.condition;

import com.sn.platform.module.ferry.enums.ferry.NetworkModeConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * <h1>广域网服务</h1>
 * @author laona
 * @since 2024/1/18
 */
@Slf4j
@ConditionalOnProperty(value = "network.mode", havingValue = NetworkModeConstants.WAN, matchIfMissing = true)
@Component
public class Network4WANService implements NetworkService {
    
    @Override
    public void execute() {
        log.info("执行了广域网服务");
    }
}