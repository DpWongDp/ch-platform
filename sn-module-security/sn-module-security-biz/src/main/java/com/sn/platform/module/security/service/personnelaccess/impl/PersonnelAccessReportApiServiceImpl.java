package com.sn.platform.module.security.service.personnelaccess.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import com.sn.platform.framework.es.mapper.PersonnelAccessRecordMapper;
import com.sn.platform.module.security.api.personnelaccess.dto.ComeGoStatisticsDTO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessTypeEnum;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessReportApiService;
import jakarta.annotation.Resource;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行报表api Service实现类
 * @date 2025/1/3
 */
@Service
public class PersonnelAccessReportApiServiceImpl implements PersonnelAccessReportApiService {

    @Resource
    private PersonnelAccessRecordMapper personnelAccessRecordMapper;

    @Override
    public ComeGoStatisticsDTO getComeGoStatisticsByDeviceIdList(List<String> deviceIdList) {
        //数据准备
        ComeGoStatisticsDTO result = ComeGoStatisticsDTO.of();
        //分类别查询并统计
        //访客出园人数
        Long visitorGo = getRecordCount(
                deviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.VISITOR.getCode()
        );
        result.setVisitorGo(visitorGo);
        //内部人员出园人数
        Long insiderGo = getRecordCount(
                deviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode()
        );
        result.setInsiderGo(insiderGo);
        //访客入园人数
        Long visitorCome = getRecordCount(
                deviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.VISITOR.getCode()
        );
        result.setVisitorCome(visitorCome);
        //内部人员入园人数
        Long insiderCome = getRecordCount(
                deviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode()
        );
        //总出入人数(前四者相加)
        result.setTotal(visitorGo + insiderGo + visitorCome + insiderCome);
        return result;
    }

    /**
     * 按过滤条件统计人员通信记录数
     * @param deviceIdList 设备id集合
     * @param accessType 通行类型(0:出;1:进)
     * @param personnelType 人员类型(0:园区普通人员;1:外部访客)
     * @return 匹配数量
     */
    private Long getRecordCount(List<String> deviceIdList, Integer accessType, Integer personnelType){
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        //校验索引存在性
        if(personnelAccessRecordMapper.existsIndex(indexName)){
            //过滤条件
            LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper =
                    new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                            .indexName(indexName);
            //设备处理
            if (CollUtil.isNotEmpty(deviceIdList)) {
                queryWrapper.in(PersonnelAccessRecordDocument::getDeviceId, deviceIdList);
            }
            //通行类型处理
            if (ObjectUtil.isNotNull(accessType)) {
                queryWrapper.eq(PersonnelAccessRecordDocument::getAccessType, accessType);
            }
            //人员类型处理
            if (ObjectUtil.isNotNull(personnelType)) {
                queryWrapper.eq(PersonnelAccessRecordDocument::getPersonnelType, personnelType);
            }
            //查询
            return personnelAccessRecordMapper.selectCount(queryWrapper);
        }
        return 0L;
    }
}
