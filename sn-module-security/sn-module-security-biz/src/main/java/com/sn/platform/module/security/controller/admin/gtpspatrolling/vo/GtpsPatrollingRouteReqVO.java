package com.sn.platform.module.security.controller.admin.gtpspatrolling.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.common.pojo.PageParam;
import lombok.*;

/**
 * 电子巡更路线
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GtpsPatrollingRouteReqVO extends PageParam {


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
