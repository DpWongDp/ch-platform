package com.sn.platform.module.risk.controller.admin.assessments.vo;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.google.common.collect.Lists;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


@Data
@Schema(description = "风险研判库 - 维度数值 VO")
public class CommonDimensionVO implements Serializable {
    private static final long serialVersionUID = 5086199224596827797L;
    
    @Schema(description = "维度")
    protected String dimension;
    
    @Schema(description = "数值(小数保留两位，百分数保留数值)")
    protected BigDecimal value;
    
    /**
     * 构建有默认值的对象
     */
    public static CommonDimensionVO defaultCommonDimensionVO() {
        return of(StrUtil.EMPTY, java.math.BigDecimal.ZERO);
    }
    
    public static CommonDimensionVO of() {
        return new CommonDimensionVO();
    }
    
    public static CommonDimensionVO of(String dimension, BigDecimal value) {
        CommonDimensionVO result = of();
        result.setDimension(dimension);
        result.setValue(value);
        return result;
    }

    public static List<CommonDimensionVO> convertList(Map<String, ? extends Number> map) {
        LinkedList<CommonDimensionVO> resultList = Lists.newLinkedList();
        map.entrySet()
           .parallelStream()
           .forEach(ks -> {
               if (!NumberUtil.isValidNumber(ks.getValue())) {
                   // 没有数值的，默认取0L
                   resultList.addLast(CommonDimensionVO.of(ks.getKey(), BigDecimal.ZERO));
                   return;
               }
               resultList.addLast(CommonDimensionVO.of(ks.getKey(), new BigDecimal(String.valueOf(ks.getValue()))));
           });
        return resultList;
    }

    /**
     * 从列表中统计总数，初始值为 0
     * @param list {@link CommonDimensionVO} 维度列表
     * @return {@link BigDecimal} 数值
     */
    public static BigDecimal getTotalByList(List<CommonDimensionVO> list) {
        return list.parallelStream()
                   .map(CommonDimensionVO::getValue)
                   .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
