package com.sn.platform.module.assets.api.driver.event.biz;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
/**
 * 拜访员工
 */
public class    User {
    /**
     * 员工 id
     */
    private String id;
    /**
     * 员工名称
     */
    private String name;
    /**
     * 员工电话
     */
    private String phone;
}
