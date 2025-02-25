package com.sn.platform.module.building.dal.mysql.detachbill;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.detachbill.vo.DetachBillPageReqVO;
import com.sn.platform.module.building.dal.dataobject.detachbill.DetachBillDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 资产安装拆卸管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface DetachBillMapper extends BaseMapperX<DetachBillDO> {

    default PageResult<DetachBillDO> selectPage(DetachBillPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DetachBillDO>()
                .eqIfPresent(DetachBillDO::getInstallNumber, reqVO.getInstallNumber())
                .eqIfPresent(DetachBillDO::getInstallType, reqVO.getInstallType())
                .eqIfPresent(DetachBillDO::getNumbers, reqVO.getNumbers())
                .betweenIfPresent(DetachBillDO::getStoreTime, reqVO.getStoreTime())
                .eqIfPresent(DetachBillDO::getType, reqVO.getType())
                .eqIfPresent(DetachBillDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(DetachBillDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(DetachBillDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DetachBillDO::getId));
    }
    default List<DetachBillDO> selectListByReqVO(DetachBillPageReqVO reqVO) {
        LambdaQueryWrapper<DetachBillDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(StrUtil.isNotBlank(reqVO.getInstallNumber()),DetachBillDO::getInstallNumber,reqVO.getInstallNumber());
        if (ArrayUtil.isNotEmpty(reqVO.getStoreTime())){
            lqw.gt(true,DetachBillDO::getStoreTime,reqVO.getStoreTime()[0]);
            lqw.lt(true,DetachBillDO::getStoreTime,reqVO.getStoreTime()[1]);
        }
        lqw.eq(ObjectUtil.isNotNull(reqVO.getType()),DetachBillDO::getType,reqVO.getType());
        lqw.eq(ObjectUtil.isNotNull(reqVO.getCreator()),DetachBillDO::getCreator,reqVO.getCreator());
        return selectList(lqw);
    }
}