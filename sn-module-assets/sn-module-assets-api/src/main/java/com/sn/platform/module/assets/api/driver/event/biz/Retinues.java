package com.sn.platform.module.assets.api.driver.event.biz;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 随访
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Retinues {
	
    private String id;
    /**
     * 随访名称
     */
    private String name;
    /**
     * 随访电话
     */
    private String phone;
    /**
     * 随访邮箱
     */
    private String email;
    /**
     * 随访公司
     */
    private String company;
    /**
     * 随访身份证号
     */
    private String identityNumber;
    /**
     * 随访状态
     */
    private String status;
    /**
     * 随访状态名称
     */
    private String statusName;
}
