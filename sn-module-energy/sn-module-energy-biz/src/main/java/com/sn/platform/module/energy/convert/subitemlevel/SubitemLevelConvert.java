package com.sn.platform.module.energy.convert.subitemlevel;

import cn.hutool.core.util.ObjectUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelCreateReqVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelExcelVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelRespVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 分项层级配置 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface SubitemLevelConvert {
    
    SubitemLevelConvert INSTANCE = Mappers.getMapper(SubitemLevelConvert.class);
    
    SubitemLevelDO convert(SubitemLevelCreateReqVO bean);
    
    SubitemLevelDO convert(SubitemLevelUpdateReqVO bean);
    
    SubitemLevelRespVO convert(SubitemLevelDO bean);
    
    List<SubitemLevelRespVO> convertList(List<SubitemLevelDO> list);
    
    PageResult<SubitemLevelRespVO> convertPage(PageResult<SubitemLevelDO> page);
    
    List<SubitemLevelExcelVO> convertList02(List<SubitemLevelDO> list);
    
    /**
     * list转换成树结构
     */
    default List<SubitemLevelRespVO> convertTree(List<SubitemLevelRespVO> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Collections.emptyList();
        }
        Map<Long, SubitemLevelRespVO> levelItemMap = list.stream()
                .collect(Collectors.toMap(SubitemLevelRespVO::getId, Function.identity()));
        List<SubitemLevelRespVO> levelTreeList = new ArrayList<>();
        for (SubitemLevelRespVO item : list) {
            if (item.getParentId() == null || !levelItemMap.containsKey(item.getParentId())) {
                levelTreeList.add(item);
            } else {
                SubitemLevelRespVO parent = levelItemMap.get(item.getParentId());
                if (ObjectUtil.isNull(parent.getChildren())) {
                    parent.setChildren(Lists.newArrayList());
                }
                parent.getChildren().add(item);
            }
        }
        return levelTreeList;
    }
}
