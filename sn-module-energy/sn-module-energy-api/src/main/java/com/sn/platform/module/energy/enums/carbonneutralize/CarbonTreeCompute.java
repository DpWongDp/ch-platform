package com.sn.platform.module.energy.enums.carbonneutralize;

import java.math.BigDecimal;

/**
 * 碳折等效树计算因子
 * 产品目前确定是固定的，统一写死在这里
 * @author LLD
 * @date 2024/5/22
 */
public class CarbonTreeCompute {

    /**
     * 等效树换算公式
     */
    final static BigDecimal TREE_CONVERSION = BigDecimal.valueOf(18.3).multiply(BigDecimal.valueOf(40));

    /**
     * 年等效植树
     * @return 结果
     */
    public static BigDecimal yearTree(){
        return TREE_CONVERSION;
    }

    /**
     * 月等效植树
     * @return 结果
     */
    public static BigDecimal monthTree(){
        return TREE_CONVERSION.multiply(BigDecimal.valueOf(12));
    }

    /**
     * 周等效植树
     * @return 结果
     */
    public static BigDecimal weekTree(){
        return TREE_CONVERSION.multiply(BigDecimal.valueOf(52));
    }

    /**
     * 天等效植树
     * @param divisor 因子
     * @return 结果
     */
    public static BigDecimal dayTree(BigDecimal divisor){
        return TREE_CONVERSION.multiply(BigDecimal.valueOf(365));
    }

}
