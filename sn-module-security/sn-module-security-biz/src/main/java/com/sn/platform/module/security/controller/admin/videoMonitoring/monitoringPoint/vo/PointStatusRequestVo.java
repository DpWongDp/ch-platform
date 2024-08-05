package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo;

import lombok.Data;

/**
 * 海康获取监控点在线状态请求vo
 * @author ZHH
 * @date 2023/9/16
 */

@Data
public class PointStatusRequestVo {

    /**
     * 区域编号
     */
    private String regionId;

    /**
     * 是否包含下级，1包含，0不包含（若regionId为空，则该参数不起作用）
     */
    private String includeSubNode;


    /**
     * 监控点编码集，最大500，查询监控点列表接口获取返回参数cameraIndexCode
     */
    private String[] indexCodes;

    /**
     * 状态，1-在线，0-离线，-1-未检测
     */
    private String status;

    /**
     * 页码
     */
    private Integer pageNo;

    /**
     * 	页大小
     */
    private Integer pageSize;




}
