package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.keyPerson;

import lombok.Data;

/**
 * 触发重点人员识别事件的报警的抓拍点的信息
 * @author ZHH
 * @date 2023/9/22
 */
@Data
public class ResInfo {

    /**
     * 资源类型
     */
    private String resourceType;

    /**
     * 资源的唯一标识
     */
    private String indexCode;

    /**
     * 资源的名称
     */
    private String cn;
}
