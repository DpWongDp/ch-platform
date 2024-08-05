package com.sn.platform.module.risk.service.casualphoto;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoCreateReqVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoExportReqVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoPageReqVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.casualphoto.CasualPhotoDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 随手拍 Service 接口
 *
 * @author 广西文船
 */
public interface CasualPhotoService {
    
    
    /**
     * 获取 mapper
     * @return {@link BaseMapperX} mapper
     */
    BaseMapperX<CasualPhotoDO> getMapper();
    
    /**
     * 创建随手拍
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCasualPhoto(@Valid CasualPhotoCreateReqVO createReqVO);
    
    /**
     * 更新随手拍
     *
     * @param updateReqVO 更新信息
     */
    void updateCasualPhoto(@Valid CasualPhotoUpdateReqVO updateReqVO);
    
    /**
     * 删除随手拍
     *
     * @param id 编号
     */
    void deleteCasualPhoto(Long id);
    
    /**
     * 获得随手拍
     *
     * @param id 编号
     * @return 随手拍
     */
    CasualPhotoDO getCasualPhoto(Long id);
    
    /**
     * 获得随手拍列表
     *
     * @param ids 编号
     * @return 随手拍列表
     */
    List<CasualPhotoDO> getCasualPhotoList(Collection<Long> ids);
    
    /**
     * 获得随手拍分页
     *
     * @param pageReqVO 分页查询
     * @return 随手拍分页
     */
    PageResult<CasualPhotoDO> getCasualPhotoPage(CasualPhotoPageReqVO pageReqVO);
    
    /**
     * 获得随手拍列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 随手拍列表
     */
    List<CasualPhotoDO> getCasualPhotoList(CasualPhotoExportReqVO exportReqVO);
    
    /**
     * <h2>通过审批，用于通过工作流</h2>
     *
     * @param updateReqVO 通过条件
     */
    Boolean approveCasualPhoto(CasualPhotoUpdateReqVO updateReqVO);
    
    /**
     * <h2>拒绝审批，用于拒绝工作流(拒绝实质上是另外形式的通过)</h2>
     *
     * @param updateReqVO 拒绝条件
     */
    Boolean rejectCasualPhoto(CasualPhotoUpdateReqVO updateReqVO);
    
    /**
     * 分发随手拍接口(第一步)
     *
     * @param updateReqVO 数据实体
     * @return 结果
     */
    Boolean dispatcherCasualPhoto(CasualPhotoUpdateReqVO updateReqVO);
    
    /**
     * 驳回随手拍接口(第一步)
     *
     * @param id 数据ID
     * @return 结果
     */
    Boolean refuteCasualPhoto(Long id);
}
