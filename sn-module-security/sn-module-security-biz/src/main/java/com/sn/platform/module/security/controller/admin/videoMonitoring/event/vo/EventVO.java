package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 推送过来的事件VO
 * @author ZHH
 * @date 2023/8/4
 */


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventVO {

    /**
     * 方法名，用于标识报文用途
     */
    private String method;
    /**
     * 事件参数信息
     */
    private Params params;

}
