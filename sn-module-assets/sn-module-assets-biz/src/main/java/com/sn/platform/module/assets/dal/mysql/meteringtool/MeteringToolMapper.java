package com.sn.platform.module.assets.dal.mysql.meteringtool;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolExportReqVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolPageReqVO;
import com.sn.platform.module.assets.dal.dataobject.meteringtool.MeteringToolDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 计量工具 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface MeteringToolMapper extends BaseMapperX<MeteringToolDO> {

    default PageResult<MeteringToolDO> selectPage(MeteringToolPageReqVO reqVO) {
        LambdaQueryWrapperX<MeteringToolDO> list = new LambdaQueryWrapperX<MeteringToolDO>()
                .likeIfPresent(MeteringToolDO::getName, reqVO.getName())
                .eqIfPresent(MeteringToolDO::getManageCode, reqVO.getManageCode())
                .eqIfPresent(MeteringToolDO::getRobotCode, reqVO.getRobotCode())
                .eqIfPresent(MeteringToolDO::getSpec, reqVO.getSpec())
                .likeIfPresent(MeteringToolDO::getMakeName, reqVO.getMakeName())
                .eqIfPresent(MeteringToolDO::getSpaceId, reqVO.getSpaceId())
                .orderByDesc(MeteringToolDO::getId);

        if(ObjectUtil.isNotEmpty(reqVO.getValid()) && 0 == reqVO.getValid()){
            list.leIfPresent(MeteringToolDO::getValidTime, LocalDateTime.now());
        }else if(ObjectUtil.isNotEmpty(reqVO.getValid()) && 1 == reqVO.getValid()){
            list.geIfPresent(MeteringToolDO::getValidTime, LocalDateTime.now());
        }

        return selectPage(reqVO, list);
    }

    default List<MeteringToolDO> selectList(MeteringToolExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<MeteringToolDO>()
                .likeIfPresent(MeteringToolDO::getName, reqVO.getName())
                .eqIfPresent(MeteringToolDO::getManageCode, reqVO.getManageCode())
                .eqIfPresent(MeteringToolDO::getRobotCode, reqVO.getRobotCode())
                .eqIfPresent(MeteringToolDO::getSpec, reqVO.getSpec())
                .likeIfPresent(MeteringToolDO::getMakeName, reqVO.getMakeName())
                .betweenIfPresent(MeteringToolDO::getValidTime, reqVO.getVaildTime())
                .eqIfPresent(MeteringToolDO::getSpaceId, reqVO.getSpaceId())
                .betweenIfPresent(MeteringToolDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MeteringToolDO::getId));
    }

}
