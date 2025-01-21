package com.sn.platform.module.cockpit.controller.admin.bim.vo.person;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 人员列表查询请求
 * @author KahoChan
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PersonListRequest {
    public static final String url = "/v1/api/person/list";
    //页码 非必须,默认1
    private Integer pageNum;
    //页数 非必须,默认20
    private Integer pageSize;
    //用户类别,1员工 2访客 3重点人员 非必须
    private Integer type;
    //用户姓名 非必须
    private String name;
    //身份证号 非必须
    private String identifyNum;
    //邮箱 非必须
    private String email;
    //员工编号 非必须
    private String code;
    //卡号 非必须
    private String cardNum;
    //唯一标识 非必须
    private String uniqueIdentify;
    //员工入职日期最小值(时间戳,毫秒) 非必须
    private Long staffEntryMinStamp;
    //员工入职日期最大值(时间戳,毫秒) 非必须
    private Long staffEntryMaxStamp;
    //访客创建日期最小值(时间戳,毫秒) 非必须
    private Long visitorCreateMinStamp;
    //访客创建日期最大值(时间戳,毫秒) 非必须
    private Long visitorCreateMaxStamp;
    //筛选访客状态类型,0不筛选,1有效,2无效 非必须
    private Integer filterVisitedType;
    //是否仅返回简单信息(id+name),默认false 非必须
    private Boolean simpleInfo;
    //是否按拼音排序,默认true 非必须
    private Boolean isPinyinOrder;
    //访客类型(1普通访客,2VIP访客) 非必须
    private Integer visitType;
}
