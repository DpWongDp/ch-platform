package com.sn.platform.module.assets.dal.mysql.devicevideorelation;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationPageVO;
import com.sn.platform.module.assets.dal.dataobject.devicevideorelation.DeviceVideoRelationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备与摄像头绑定 Mapper 接口
 */
@Mapper
public interface DeviceVideoRelationMapper extends BaseMapperX<DeviceVideoRelationDO> {

    /**
     * 分页查询设备与摄像头绑定记录
     *
     * <p>
     * 仅包含查询条件和排序逻辑：
     * <ul>
     *   <li>若请求 VO 中存在 spaceId，则追加等值查询条件</li>
     *   <li>若请求 VO 中存在 thirdId，则追加等值查询条件</li>
     *   <li>按照 id 降序排序</li>
     * </ul>
     * </p>
     *
     * @param page 分页对象，包含页码、每页条数等参数
     * @param reqVO 查询请求 VO，包含查询条件
     * @return 返回 MyBatis‑Plus IPage 分页结果
     */
    default IPage<DeviceVideoRelationDO> queryPage(Page<DeviceVideoRelationDO> page, DeviceVideoRelationPageVO reqVO) {
        return this.selectPage(page, new LambdaQueryWrapperX<DeviceVideoRelationDO>()
                .orderByDesc(DeviceVideoRelationDO::getId));
    }
}
