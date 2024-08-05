package com.sn.platform.module.rules.dal.mysql.eltable;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableExportReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTablePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.eltable.ElTableDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 规格引擎EL表达式 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ElTableMapper extends BaseMapperX<ElTableDO> {

    default PageResult<ElTableDO> selectPage(ElTablePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ElTableDO>()
                .likeIfPresent(ElTableDO::getApplicationName, reqVO.getApplicationName())
                .likeIfPresent(ElTableDO::getChainName, reqVO.getChainName())
                .eqIfPresent(ElTableDO::getElData, reqVO.getElData())
                .orderByDesc(ElTableDO::getId));
    }

    default List<ElTableDO> selectList(ElTableExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ElTableDO>()
                .likeIfPresent(ElTableDO::getApplicationName, reqVO.getApplicationName())
                .likeIfPresent(ElTableDO::getChainName, reqVO.getChainName())
                .eqIfPresent(ElTableDO::getElData, reqVO.getElData())
                .orderByDesc(ElTableDO::getId));
    }

}
