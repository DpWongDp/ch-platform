package com.sn.platform.module.energy.dal.mysql.subitemlevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelExportReqVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelPageReqVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelTreeRepVO;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 分项层级配置 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface SubitemLevelMapper extends BaseMapperX<SubitemLevelDO> {

    /**
     * 获取所有树数据
     * @return 所有树
     */
    List<SubitemLevelTreeRepVO> getAllTree();

    default PageResult<SubitemLevelDO> selectPage(SubitemLevelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SubitemLevelDO>()
                .likeIfPresent(SubitemLevelDO::getName, reqVO.getName())
                .eqIfPresent(SubitemLevelDO::getCode, reqVO.getCode())
                .likeIfPresent(SubitemLevelDO::getParentName, reqVO.getParentName())
                .eqIfPresent(SubitemLevelDO::getParentCode, reqVO.getParentCode())
                .eqIfPresent(SubitemLevelDO::getRemarks, reqVO.getRemarks())
                .orderByDesc(SubitemLevelDO::getId));
    }

    default List<SubitemLevelDO> selectList(SubitemLevelExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SubitemLevelDO>()
                .likeIfPresent(SubitemLevelDO::getName, reqVO.getName())
                .eqIfPresent(SubitemLevelDO::getCode, reqVO.getCode())
                .likeIfPresent(SubitemLevelDO::getParentName, reqVO.getParentName())
                .eqIfPresent(SubitemLevelDO::getParentCode, reqVO.getParentCode())
                .eqIfPresent(SubitemLevelDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(SubitemLevelDO::getParentId, reqVO.getParentId())
                .orderByDesc(SubitemLevelDO::getId));
    }

    /**
     * 获取父级为0的记录，并获取其子级记录
     * @return 所有子级记录
     */
    default List<SubitemLevelDO> selectDirectChildren() {
        List<SubitemLevelDO> rootItems = selectList(new LambdaQueryWrapperX<SubitemLevelDO>()
                .eq(SubitemLevelDO::getParentId, 0));

        List<Long> rootIds = rootItems.stream()
                .map(SubitemLevelDO::getId)
                .toList();

        return selectList(new LambdaQueryWrapperX<SubitemLevelDO>()
                .inIfPresent(SubitemLevelDO::getParentId, rootIds));
    }

}
