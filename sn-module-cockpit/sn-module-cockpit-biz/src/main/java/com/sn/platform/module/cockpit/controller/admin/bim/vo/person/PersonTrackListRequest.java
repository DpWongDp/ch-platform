package com.sn.platform.module.cockpit.controller.admin.bim.vo.person;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 人员轨迹列表请求
 * @author KahoChan
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PersonTrackListRequest {
    public static final String url = "/v1/api/person/track/query";
    //页码 非必须,默认1
    private Integer pageNum;
    //页数 非必须,默认10
    private Integer pageSize;
    //人员UUID (不能和profileUuid同时出现) 非必须
    private String personUuid;
    //档案ID (不能和personUuid同时出现) 非必须
    private String profileUuid;
    //身份证号码 非必须
    private String number;
    //设备UUID集合 非必须
    private String[] deviceUuids;
    //开始时间/毫秒 必须
    private Long startTime;
    //结束时间/毫秒 必须
    private Long endTime;
}
