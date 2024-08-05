package com.sn.platform.module.security.service.carrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.es.doc.CarRecordDocument;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordCreateReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordExportReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import jakarta.validation.Valid;
import org.dromara.easyes.core.biz.EsPageInfo;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 车辆通行记录 Service 接口
 *
 * @author ZHH
 */
public interface CarRecordService {

    /**
     * 创建车辆通行记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarRecord(@Valid CarRecordCreateReqVO createReqVO);

    /**
     * 更新车辆通行记录
     *
     * @param updateReqVO 更新信息
     */
    void updateCarRecord(@Valid CarRecordUpdateReqVO updateReqVO);

    /**
     * 删除车辆通行记录
     *
     * @param id 编号
     */
    void deleteCarRecord(Long id);

    /**
    * 批量删除车辆通行记录
    * @param ids ids
    */
    void deleteBatchCarRecord(Set<Long> ids);

    /**
     * 获得车辆通行记录
     *
     * @param id 编号
     * @return 车辆通行记录
     */
    CarRecordDO getCarRecord(Long id);

    /**
     * 获得车辆通行记录列表
     *
     * @param ids 编号
     * @return 车辆通行记录列表
     */
    List<CarRecordDO> getCarRecordList(Collection<Long> ids);

    /**
     * 获得车辆通行记录分页
     *
     * @param pageReqVO 分页查询
     * @return 车辆通行记录分页
     */
    PageResult<CarRecordDO> getCarRecordPage(CarRecordPageReqVO pageReqVO);

    /**
     * 获得车辆通行记录列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 车辆通行记录列表
     */
    List<CarRecordDO> getCarRecordList(CarRecordExportReqVO exportReqVO);


    /**
    * 获得所有车辆通行记录列表
    *
    * @return 车辆通行记录列表
    */
    List<CarRecordDO> getAllCarRecordList();

    void createCarRecordBatch(List<CarRecordCreateReqVO> insert);

    List<CarRecordDocument> carTrafficRecordList(CarRecordPageReqVO pageReqVO, String beginTime, String endTime);

    EsPageInfo<CarRecordDocument> carTrafficRecordPageList(CarRecordPageReqVO pageReqVO, String beginTime, String endTime);

    CarRecordDO getTheLatestData();
}
