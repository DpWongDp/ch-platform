package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.hk;

import lombok.Data;

import java.util.List;

/**
 * 监控点在线状态响应vo
 * @author ZHH
 * @date 2023/9/26
 */

@Data
public class PointStatusResponseVo {

    /**
     * 页码
     */
    private String pageNo;
    /**
     * 每页记录数
     */
    private String pageSize;
    /**
     * 总页数
     */
    private String totalPage;
    /**
     * 总记录数
     */
    private String total;
    /**
     * 资源信息集
     */
    private List<ResourceInfo> list;
}
