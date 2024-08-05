package com.sn.platform.module.risk.dal.mysql.bind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FromProjectBindExportReqVO;
import com.sn.platform.module.risk.dal.dataobject.bind.FormProjectBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 风险-项目检查表&检查项目关系 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface FormProjectBindMapper extends BaseMapperX<FormProjectBindDO> {

    default PageResult<FormProjectBindDO> selectPage(FormProjectBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FormProjectBindDO>()
                .eqIfPresent(FormProjectBindDO::getInfoId, reqVO.getInfoId())
                .eqIfPresent(FormProjectBindDO::getItemId, reqVO.getItemId())
                .orderByDesc(FormProjectBindDO::getId));
    }

    default List<FormProjectBindDO> selectList(FromProjectBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<FormProjectBindDO>()
                .eqIfPresent(FormProjectBindDO::getInfoId, reqVO.getInfoId())
                .eqIfPresent(FormProjectBindDO::getItemId, reqVO.getItemId())
                .orderByDesc(FormProjectBindDO::getId));
    }

}
