package com.sn.platform.module.risk.dal.mysql.accident;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeExportReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypePageReqVO;
import com.sn.platform.module.risk.dal.dataobject.accident.AccidentTypeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全风险管理-事故类型 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface AccidentTypeMapper extends BaseMapperX<AccidentTypeDO> {

    default PageResult<AccidentTypeDO> selectPage(AccidentTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AccidentTypeDO>()
                .eqIfPresent(AccidentTypeDO::getCode, reqVO.getCode())
                .likeIfPresent(AccidentTypeDO::getName, reqVO.getName())
                .eqIfPresent(AccidentTypeDO::getMeasure, reqVO.getMeasure())
                .orderByDesc(AccidentTypeDO::getId));
    }

    default List<AccidentTypeDO> selectList(AccidentTypeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AccidentTypeDO>()
                .eqIfPresent(AccidentTypeDO::getCode, reqVO.getCode())
                .likeIfPresent(AccidentTypeDO::getName, reqVO.getName())
                .eqIfPresent(AccidentTypeDO::getMeasure, reqVO.getMeasure())
                .orderByDesc(AccidentTypeDO::getId));
    }

}
