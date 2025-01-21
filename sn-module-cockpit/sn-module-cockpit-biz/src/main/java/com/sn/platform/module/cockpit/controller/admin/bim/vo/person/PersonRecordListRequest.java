package com.sn.platform.module.cockpit.controller.admin.bim.vo.person;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 人员识别列表请求
 * @author KahoChan
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PersonRecordListRequest {
    public static final String url = "/v1/api/person/record/list";
    //页码 非必须,默认1
    private Integer pageNum;
    //页数 非必须,默认10
    private Integer pageSize;
    //人员类型 1:员工 2:访客 3:重点人员 4:全局陌生人 5:通道陌生人 必须
    private Integer personTag;
    //人员姓名最长40位 非必须
    private String personName;
    //设备UUID集合 非必须
    private String[] deviceUuids;
    //开始时间/毫秒 必须
    private Long startTime;
    //结束时间/毫秒 必须
    private Long endTime;
}
