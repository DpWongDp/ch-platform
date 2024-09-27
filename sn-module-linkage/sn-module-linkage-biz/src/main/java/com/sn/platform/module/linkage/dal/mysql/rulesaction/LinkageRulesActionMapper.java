package com.sn.platform.module.linkage.dal.mysql.rulesaction;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionPageReqVO;
import com.sn.platform.module.linkage.dal.dataobject.rulesaction.LinkageRulesActionDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备联动动作执行 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface LinkageRulesActionMapper extends BaseMapperX<LinkageRulesActionDO> {

    default PageResult<LinkageRulesActionDO> selectPage(LinkageRulesActionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LinkageRulesActionDO>()
                .eqIfPresent(LinkageRulesActionDO::getRefId, reqVO.getRefId())
                .eqIfPresent(LinkageRulesActionDO::getActionDetail, reqVO.getActionDetail())
                .eqIfPresent(LinkageRulesActionDO::getAttributeActionCompare, reqVO.getAttributeActionCompare())
                .eqIfPresent(LinkageRulesActionDO::getAttributeActionValue, reqVO.getAttributeActionValue())
                .eqIfPresent(LinkageRulesActionDO::getAttributeCode, reqVO.getAttributeCode())
                .likeIfPresent(LinkageRulesActionDO::getAttributeName, reqVO.getAttributeName())
                .eqIfPresent(LinkageRulesActionDO::getAttributeType, reqVO.getAttributeType())
                .eqIfPresent(LinkageRulesActionDO::getAttributeTypeDescribe, reqVO.getAttributeTypeDescribe())
                .eqIfPresent(LinkageRulesActionDO::getDeviceCategory, reqVO.getDeviceCategory())
                .eqIfPresent(LinkageRulesActionDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(LinkageRulesActionDO::getDeviceIdentification, reqVO.getDeviceIdentification())
                .eqIfPresent(LinkageRulesActionDO::getDeviceLocation, reqVO.getDeviceLocation())
                .eqIfPresent(LinkageRulesActionDO::getEventActionCompare, reqVO.getEventActionCompare())
                .eqIfPresent(LinkageRulesActionDO::getEventActionValue, reqVO.getEventActionValue())
                .eqIfPresent(LinkageRulesActionDO::getEventCode, reqVO.getEventCode())
                .eqIfPresent(LinkageRulesActionDO::getEventDescribe, reqVO.getEventDescribe())
                .likeIfPresent(LinkageRulesActionDO::getEventName, reqVO.getEventName())
                .eqIfPresent(LinkageRulesActionDO::getEventParamType, reqVO.getEventParamType())
                .eqIfPresent(LinkageRulesActionDO::getServiceActionCompare, reqVO.getServiceActionCompare())
                .eqIfPresent(LinkageRulesActionDO::getServiceActionValue, reqVO.getServiceActionValue())
                .eqIfPresent(LinkageRulesActionDO::getServiceCode, reqVO.getServiceCode())
                .eqIfPresent(LinkageRulesActionDO::getServiceDescribe, reqVO.getServiceDescribe())
                .likeIfPresent(LinkageRulesActionDO::getServiceName, reqVO.getServiceName())
                .eqIfPresent(LinkageRulesActionDO::getServiceParamType, reqVO.getServiceParamType())
                .likeIfPresent(LinkageRulesActionDO::getSubSystemName, reqVO.getSubSystemName())
                .betweenIfPresent(LinkageRulesActionDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(LinkageRulesActionDO::getId));
    }

}