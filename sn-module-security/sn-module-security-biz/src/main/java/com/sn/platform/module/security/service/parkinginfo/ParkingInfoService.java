package com.sn.platform.module.security.service.parkinginfo;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoSaveReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp.ParkingSpaceRespVO;
import com.sn.platform.module.security.dal.dataobject.parkinginfo.ParkingInfoDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 停车场信息 Service 接口
 *
 * @author 超级管理员
 */
public interface ParkingInfoService extends IService<ParkingInfoDO> {

    /**
     * 创建停车场信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createParkingInfo(@Valid ParkingInfoSaveReqVO createReqVO);

    /**
     * 更新停车场信息
     *
     * @param updateReqVO 更新信息
     */
    void updateParkingInfo(@Valid ParkingInfoSaveReqVO updateReqVO);

    /**
     * 删除停车场信息
     *
     * @param id 编号
     */
    void deleteParkingInfo(String id);

    /**
     * 获得停车场信息
     *
     * @param id 编号
     * @return 停车场信息
     */
    ParkingInfoDO getParkingInfo(String id);

    /**
    * 获得所有停车场信息列表
    *
    * @param pageReqVO 查询参数
    * @return 所有停车场信息列表
    */
    List<ParkingInfoDO> getAllParkingInfoList(ParkingInfoPageReqVO pageReqVO);

    /**
     *  获取停车场车位情况
     * @param pageReqVO 查询参数
     * @return 获取停车场车位情况
     */
    List<ParkingInfoDO> getAllCarportStateList(ParkingInfoPageReqVO pageReqVO);

    /**
     * 获得停车场信息分页
     *
     * @param pageReqVO 分页查询
     * @return 停车场信息分页
     */
    PageResult<ParkingInfoDO> getParkingInfoPage(ParkingInfoPageReqVO pageReqVO);

    /**
     * 根据第三方id获取停车场信息
     * @param thirdId 第三方id
     * @return 停车场信息
     */
    ParkingInfoDO getParkingInfoByThirdId(String thirdId);

    /**
     * 获取所有停车场内车位信息
     * @return 车位统计信息
     */
    ParkingSpaceRespVO getParkingSpace();

}