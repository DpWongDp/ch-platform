package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工程项目完成情况响应对象
 * @date 2024/11/22
 */
@Data
public class ProjectCompleteRespBO extends ProjectManagementTemplateBO {

    /**
     * 完成情况
     */
    private CompleteData data;

    @Data
    public static class CompleteData {

        private Integer radioListTotal;

        private Integer completed;

        private List<Integer> projectPlanList;

        private Integer immature;

        private List<Object> radioList;

        private String radio;

    }
}
