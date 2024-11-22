package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工程项目逾期情况响应对象
 * @date 2024/11/22
 */
@Data
public class ProjectOverdueRespBO extends ProjectManagementTemplateBO {

    /**
     * 逾期情况
     */
    private OverdueData data;

    @Data
    public static class OverdueData{

        private Integer projectNotOverdueNum;

        private Integer projectNum;

        private Integer projectFinishNum;

        private List<Object> projectOverdueRadioList;

        private List<Object> list;

        private String radio;

    }
}
