package com.sn.platform.module.security.dal.dataobject.gtpspatrolling;

import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;

/**
 * @author ZHH
 * @description 电子巡更计划人员
 * @date 2024/9/26 10:41
 */
@Data
public class GtpsPatrollingPersonDO extends BaseDO {

    /**
     * 人员ID
     */
    private String personId;

    /**
     * 人员姓名
     */
    private String personName;
}
