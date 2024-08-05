package com.sn.platform.module.risk.dal.mysql.form;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.form.vo.FormInfoExportReqVO;
import com.sn.platform.module.risk.controller.admin.form.vo.FormInfoPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.form.FormInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 风险-检查 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface FormInfoMapper extends BaseMapperX<FormInfoDO> {

    default PageResult<FormInfoDO> selectPage(FormInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FormInfoDO>()
                .eqIfPresent(FormInfoDO::getCode, reqVO.getCode())
                .likeIfPresent(FormInfoDO::getName, reqVO.getName())
                .eqIfPresent(FormInfoDO::getType, reqVO.getType())
                .eqIfPresent(FormInfoDO::getDeviceType, reqVO.getDeviceType())
                .eqIfPresent(FormInfoDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(FormInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(FormInfoDO::getId));
    }

    default List<FormInfoDO> selectList(FormInfoExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<FormInfoDO>()
                .eqIfPresent(FormInfoDO::getCode, reqVO.getCode())
                .likeIfPresent(FormInfoDO::getName, reqVO.getName())
                .eqIfPresent(FormInfoDO::getType, reqVO.getType())
                .eqIfPresent(FormInfoDO::getDeviceType, reqVO.getDeviceType())
                .eqIfPresent(FormInfoDO::getEnabled, reqVO.getEnabled())
                .eqIfPresent(FormInfoDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(FormInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(FormInfoDO::getId));
    }

}
