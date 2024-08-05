package com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo;

import lombok.Data;

import java.util.List;

/**
 * @author ZHH
 * @date 2023/10/14
 */

@Data
public class CaptureEventResponseVo {

    /**
     * 结果总数
     */
    private int total;
    /**
     * 当前页
     */
    private int pageNo;
    /**
     * 每页记录数
     */
    private int pageSize;
    /**
     * 查询结果集
     */
    private List<CaptureEventData> list;
}
