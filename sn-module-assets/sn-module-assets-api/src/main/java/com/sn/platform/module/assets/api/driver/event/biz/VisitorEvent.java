package com.sn.platform.module.assets.api.driver.event.biz;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


/**
 * 访客
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitorEvent {
    /**
     * 拜访数据 ID
     */
    private String id;
    /**
     * 拜访时间
     */
    private String time;
    /**
     * 拜访类型
     */
    private String type;
    /**
     * 拜访地址
     */
    private String addr;
    /**
     * 拜访状态
     */
    private String status;
    /**
     * 拜访状态名称
     */
    private String statusName;
    /**
     * 车牌信息
     */
    private String parking;
	/**
	 * 员工名称
	 */
	private String name;
	/**
	 * 员工电话
	 */
	private String phone;
	
    /**
     * 拜访员工
     */
    private User user;
    /**
     *
     */
    private List<Retinues> retinues;
}
