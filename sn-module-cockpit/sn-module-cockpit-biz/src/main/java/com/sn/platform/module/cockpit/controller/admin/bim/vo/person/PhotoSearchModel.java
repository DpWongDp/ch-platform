package com.sn.platform.module.cockpit.controller.admin.bim.vo.person;

import java.io.Serializable;

/**
 * @author KahoChan
 * @date 2023/2/8
 * 根据图片URI进行1:N人脸识别查询
 */
public class PhotoSearchModel implements Serializable {

    private static final long serialVersionUID = -2643976717478509737L;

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

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public Integer[] getGroupTypes() {
        return groupTypes;
    }

    public void setGroupTypes(Integer[] groupTypes) {
        this.groupTypes = groupTypes;
    }

    public Integer getThreshold() {
        return threshold;
    }

    public void setThreshold(Integer threshold) {
        this.threshold = threshold;
    }
}
