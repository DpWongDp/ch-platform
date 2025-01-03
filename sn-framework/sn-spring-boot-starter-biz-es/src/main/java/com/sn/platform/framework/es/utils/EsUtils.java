package com.sn.platform.framework.es.utils;

import com.sn.platform.framework.es.mapper.ElectricMeterMapper;
import com.sn.platform.framework.es.mapper.GasMeterMapper;
import com.sn.platform.framework.es.mapper.WaterMeterMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Es 常用操作 工具类
 * @author LLD
 * @date 2024/5/27
 */
@Component
public class EsUtils {

    @Resource
    private ElectricMeterMapper electricMeterMapper;
    @Resource
    private WaterMeterMapper waterMeterMapper;
    @Resource
    private GasMeterMapper gasMeterMapper;

    /**
     * 通过产品 ID 列表生成索引名称列表
     *
     * @param productIds 产品 ID 列表
     * @param func 入参指定类型
     * @return 索引名称列表
     */
    public Set<String> indexNames(Set<String> productIds, Function<String , String> func) {
        return productIds.stream()
                .map(func)
                // 校验索引是否存在
                .filter(electricMeterMapper::existsIndex)
                .collect(Collectors.toSet());
    }

    /**
     * 通过产品 ID 列表生成索引名称列表(电)
     *
     * @param productIds 产品 ID 列表
     * @param func 入参指定类型
     * @return 索引名称列表
     */
    public Set<String> indexNamesToElectric(Set<String> productIds, Function<String , String> func) {
        return productIds.stream()
                .map(func)
                // 校验索引是否存在
                .filter(electricMeterMapper::existsIndex)
                .collect(Collectors.toSet());
    }

    /**
     * 通过产品 ID 列表生成索引名称列表(水)
     *
     * @param productIds 产品 ID 列表
     * @param func 入参指定类型
     * @return 索引名称列表
     */
    public Set<String> indexNamesToWater(Set<String> productIds, Function<String , String> func) {
        return productIds.stream()
                .map(func)
                // 校验索引是否存在
                .filter(waterMeterMapper::existsIndex)
                .collect(Collectors.toSet());
    }

    /**
     * 通过产品 ID 列表生成索引名称列表(气)
     *
     * @param productIds 产品 ID 列表
     * @param func 入参指定类型
     * @return 索引名称列表
     */
    public Set<String> indexNamesToGas(Set<String> productIds, Function<String , String> func) {
        return productIds.stream()
                .map(func)
                // 校验索引是否存在
                .filter(gasMeterMapper::existsIndex)
                .collect(Collectors.toSet());
    }

}
