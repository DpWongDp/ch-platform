package com.sn.platform.module.cockpit.controller.admin.bim.vo.person;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 根据图片URI进行1:N人脸识别查询请求
 * @author KahoChan
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PhotoSearchRequest {
    public static final String url = "/v1/api/photo/search";
    //页码 非必须,默认1
    private Integer pageNum;
    //页数 非必须,默认0
    private Integer pageSize;
    //图片寻址uri 必须
    private String uri;
    //底库来源 1-员工; 2-访客; 3-重点认员; 4-陌生人 必须
    private Integer[] groupTypes;
    //阈值大小，数值为正整数，阈值区间(0,100) 必须
    private Integer threshold;
}
