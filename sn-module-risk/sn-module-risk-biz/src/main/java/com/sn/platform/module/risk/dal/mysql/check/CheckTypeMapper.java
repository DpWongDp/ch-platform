package com.sn.platform.module.risk.dal.mysql.check;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeExportReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypePageReqVO;
import com.sn.platform.module.risk.dal.dataobject.check.CheckTypeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 风险-检查类型 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface CheckTypeMapper extends BaseMapperX<CheckTypeDO> {

    default PageResult<CheckTypeDO> selectPage(CheckTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CheckTypeDO>()
                .eqIfPresent(CheckTypeDO::getCode, reqVO.getCode())
                .likeIfPresent(CheckTypeDO::getName, reqVO.getName())
                .eqIfPresent(CheckTypeDO::getSign, reqVO.getSign())
                .eqIfPresent(CheckTypeDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(CheckTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CheckTypeDO::getId));
    }

    default List<CheckTypeDO> selectList(CheckTypeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CheckTypeDO>()
                .eqIfPresent(CheckTypeDO::getCode, reqVO.getCode())
                .likeIfPresent(CheckTypeDO::getName, reqVO.getName())
                .eqIfPresent(CheckTypeDO::getSign, reqVO.getSign())
                .eqIfPresent(CheckTypeDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(CheckTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CheckTypeDO::getId));
    }

}
