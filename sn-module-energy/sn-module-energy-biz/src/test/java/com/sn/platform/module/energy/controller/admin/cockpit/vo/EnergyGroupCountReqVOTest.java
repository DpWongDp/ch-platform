package com.sn.platform.module.energy.controller.admin.cockpit.vo;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.EnergyGroupCountReqVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

/**
 * @author laona
 * @since 2024-10-31
 */
@Slf4j
class EnergyGroupCountReqVOTest {
    
    @Test
    void setInterval() {
        EnergyGroupCountReqVO reqVO = new EnergyGroupCountReqVO();
        reqVO.setInterval(DateIntervalEnum.DAY.getInterval());
        log.info("reqVO: [{}]", JSONUtil.toJsonStr(reqVO));
    }
}