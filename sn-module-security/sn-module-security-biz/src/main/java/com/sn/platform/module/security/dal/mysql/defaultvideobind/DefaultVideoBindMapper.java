package com.sn.platform.module.security.dal.mysql.defaultvideobind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.defaultvideobind.vo.DefaultVideoBindExportReqVO;
import com.sn.platform.module.security.controller.admin.defaultvideobind.vo.DefaultVideoBindPageReqVO;
import com.sn.platform.module.security.dal.dataobject.defaultvideobind.DefaultVideoBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全管理默认摄像选择 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface DefaultVideoBindMapper extends BaseMapperX<DefaultVideoBindDO> {

    default PageResult<DefaultVideoBindDO> selectPage(DefaultVideoBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DefaultVideoBindDO>()
                .eqIfPresent(DefaultVideoBindDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(DefaultVideoBindDO::getDefaultShowIds, reqVO.getDefaultShowIds())
                .betweenIfPresent(DefaultVideoBindDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DefaultVideoBindDO::getId));
    }

    default List<DefaultVideoBindDO> selectList(DefaultVideoBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DefaultVideoBindDO>()
                .eqIfPresent(DefaultVideoBindDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(DefaultVideoBindDO::getDefaultShowIds, reqVO.getDefaultShowIds())
                .betweenIfPresent(DefaultVideoBindDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DefaultVideoBindDO::getId));
    }

}
