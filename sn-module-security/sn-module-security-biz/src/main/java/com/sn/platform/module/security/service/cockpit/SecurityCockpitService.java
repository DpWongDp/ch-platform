package com.sn.platform.module.security.service.cockpit;

import com.sn.platform.module.security.controller.admin.cockpit.vo.BaseCountVO;
import com.sn.platform.module.security.controller.admin.cockpit.vo.VisitorAppointmentTendencyCountVO;

/**
 * @author LLD
 * @date 2024/10/31
 */
public interface SecurityCockpitService {

    /**
     * 获取访客预约统计
     * @param vo 查询参数
     * @return 统计结果
     */
    VisitorAppointmentTendencyCountVO getVisitorAppointmentCount(BaseCountVO vo);
}
