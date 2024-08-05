package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.door;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author book
 * @date 2023/8/5
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExtEventIdentityCardInfo {
    /**
     * 住址
     *
     */
    private String Address;
    /**
     * 出生日期
     * 例： “1999-6-30”
     *
     */
    private String Birth;
    /**
     * 有效日期结束时间
     * 例： “2028-10-12”
     *
     */
    private String EndDate;
    /**
     * 身份证id
     *
     */
    private String IdNum;
    /**
     * 签发机关
     *
     */
    private String IssuingAuthority;
    /**
     * 姓名
     *
     */
    private String Name;
    /**
     * 民族
     *
     */
    private Integer Nation;
    /**
     * 性别 0-未知 1-男 2-女
     *
     */
    private Integer Sex;
    /**
     * 有效日期开始时间
     * 例： “2018-10-12”
     *
     */
    private String StartDate;
    /**
     * 是否长期有效
     * 	0-否（有效截止日期有效）
     * 1-是（有效截止日期无效）
     */
    private Integer TermOfValidity;
}
