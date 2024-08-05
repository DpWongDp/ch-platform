package com.sn.platform.module.assets.service.meteringtool;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolCreateReqVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolExportReqVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolPageReqVO;
import com.sn.platform.module.assets.controller.admin.meteringtool.vo.MeteringToolUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.meteringtool.MeteringToolDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 计量工具 Service 接口
 *
 * @author 广西文船
 */
public interface MeteringToolService {

    /**
     * 创建计量工具
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMeteringTool(@Valid MeteringToolCreateReqVO createReqVO);

    /**
     * 更新计量工具
     *
     * @param updateReqVO 更新信息
     */
    void updateMeteringTool(@Valid MeteringToolUpdateReqVO updateReqVO);

    /**
     * 删除计量工具
     *
     * @param id 编号
     */
    void deleteMeteringTool(Long id);

    /**
    * 批量删除计量工具
    * @param ids ids
    */
    void deleteBatchMeteringTool(Set<Long> ids);

    /**
     * 获得计量工具
     *
     * @param id 编号
     * @return 计量工具
     */
    MeteringToolDO getMeteringTool(Long id);

    /**
     * 获得计量工具列表
     *
     * @param ids 编号
     * @return 计量工具列表
     */
    List<MeteringToolDO> getMeteringToolList(Collection<Long> ids);

    /**
     * 获得计量工具分页
     *
     * @param pageReqVO 分页查询
     * @return 计量工具分页
     */
    PageResult<MeteringToolDO> getMeteringToolPage(MeteringToolPageReqVO pageReqVO);

    /**
     * 获得计量工具列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 计量工具列表
     */
    List<MeteringToolDO> getMeteringToolList(MeteringToolExportReqVO exportReqVO);

}
