package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * <h1>BIM 多维度 VO</h1>
 * <code>
 *             {
 *             "xData":["1月","2月","3月","4月","5月","6月","8月","9月","10月","11月","12月"],
 *             "chartdata":{
 *                 "随手拍":[154,15,20,45,14,21,51,30,15,21,41,10],
 *                 "安全检查":[54,50,160,50,54,24,20,54,67,64,51,170]
 *             }
 *         }
 * </code>
 * @author laona
 * @since 2024/1/16
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BimMultiDimensionVO implements Serializable {
    
    /**
     * 维度
     */
    private List<String> xData;
    
    /**
     * 数据
     */
    private Map<String, List<BigDecimal>> chartdata;
}
