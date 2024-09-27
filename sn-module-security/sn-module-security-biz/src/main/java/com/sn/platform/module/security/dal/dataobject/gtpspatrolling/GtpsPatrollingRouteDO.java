package com.sn.platform.module.security.dal.dataobject.gtpspatrolling;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 电子巡更路线
 */
@Data
@TableName("security_gtps_route")
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GtpsPatrollingRouteDO {

    private static final long serialVersionUID = 7004840437869461016L;

    /**
     * 主键 ID，默认使用不含中划线的 UUID
     */
    private String id;

    /**
     * 电子巡更路线名称
     */
    private String routeName;

    /**
     * 巡更方式名称
     */
    private String modeStr;

    /**
     * 巡更时长(分钟)
     */
    private Integer duration;

    /**
     * 巡更点列表
     */
    private String routePoints;

    private String remark;

    /************************************************************************
     * 以下属性不属于 Entity/Bean (即数据库表中没有该字段)
     ************************************************************************/

    /**
     * 电子巡更路线id
     */
    @TableField(exist = false)
    private String routeId;

}
