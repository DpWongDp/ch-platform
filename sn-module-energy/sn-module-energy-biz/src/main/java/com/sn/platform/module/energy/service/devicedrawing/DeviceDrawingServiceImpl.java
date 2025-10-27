package com.sn.platform.module.energy.service.devicedrawing;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.energy.controller.admin.devicedrawing.vo.*;
import com.sn.platform.module.energy.convert.devicedrawing.DeviceDrawingConvert;
import com.sn.platform.module.energy.dal.dataobject.devicedrawing.DeviceDrawingDO;
import com.sn.platform.module.energy.dal.mysql.devicedrawing.DeviceDrawingMapper;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.DEVICE_DRAWING_NOT_EXISTS;

/**
 * 能源设备图纸关联 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class DeviceDrawingServiceImpl implements DeviceDrawingService {

    @Resource
    private DeviceDrawingMapper deviceDrawingMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private ProductCategoryApi productCategoryApi;

    @Override
    public Long createDeviceDrawing(DeviceDrawingCreateReqVO createReqVO) {
        // 插入
        DeviceDrawingDO deviceDrawing = DeviceDrawingConvert.INSTANCE.convert(createReqVO);
        deviceDrawingMapper.insert(deviceDrawing);
        // 返回
        return deviceDrawing.getId();
    }

    @Override
    public void updateDeviceDrawing(DeviceDrawingUpdateReqVO updateReqVO) {
        // 校验存在
        validateDeviceDrawingExists(updateReqVO.getId());
        // 更新
        DeviceDrawingDO updateObj = DeviceDrawingConvert.INSTANCE.convert(updateReqVO);
        deviceDrawingMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceDrawing(Long id) {
        // 校验存在
        validateDeviceDrawingExists(id);
        // 删除
        deviceDrawingMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private DeviceDrawingDO validateDeviceDrawingExists(Long id) {
        DeviceDrawingDO result = deviceDrawingMapper.selectById(id);
        if (result == null) {
            throw exception(DEVICE_DRAWING_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchDeviceDrawing(Set<Long> ids) {
        // 校验存在
        validateDeviceDrawingExists(ids);
        // 删除
        deviceDrawingMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<DeviceDrawingDO> validateDeviceDrawingExists(Set<Long> ids) {
        List<DeviceDrawingDO> resultList = deviceDrawingMapper
            .selectList(DeviceDrawingDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(DeviceDrawingDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            DEVICE_DRAWING_NOT_EXISTS.getCode(),
            DEVICE_DRAWING_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public DeviceDrawingDO getDeviceDrawing(Long id) {
        return deviceDrawingMapper.selectById(id);
    }

    @Override
    public List<DeviceDrawingDO> getDeviceDrawingList(Collection<Long> ids) {
        return deviceDrawingMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DeviceDrawingRespVO> getDeviceDrawingPage(DeviceDrawingPageReqVO pageReqVO) {
        PageResult<DeviceDrawingDO> devicePageResult = deviceDrawingMapper.selectPage(pageReqVO);
        // 兼容当没有选择指定关联设备时，即代表同一设备类型均可查看到此资料情况
        if (CollUtil.isEmpty(devicePageResult.getList())) {
            LambdaQueryWrapperX<DeviceDrawingDO> wrapper = new LambdaQueryWrapperX<DeviceDrawingDO>()
                    .likeIfPresent(DeviceDrawingDO::getEnergyDrawingName, pageReqVO.getEnergyDrawingName())
                    .eqIfPresent(DeviceDrawingDO::getFile, pageReqVO.getFile())
                    .betweenIfPresent(DeviceDrawingDO::getCreateTime, pageReqVO.getCreateTime())
                    .eqIfPresent(DeviceDrawingDO::getFileType, pageReqVO.getFileType())
                    // 根据产品分类查询
                    .eqIfPresent(DeviceDrawingDO::getProductType, pageReqVO.getProductType())
                    // 添加设备ID等于空的条件
                    .eq(DeviceDrawingDO::getDeviceId, "")
                    .orderByDesc(DeviceDrawingDO::getId);
            devicePageResult = deviceDrawingMapper.selectPage(pageReqVO, wrapper);
        }

        PageResult<DeviceDrawingRespVO> pageResult=DeviceDrawingConvert.INSTANCE.convertPage(devicePageResult);
        if (pageResult.getList().size()>0){
            pageResult.getList().forEach(e->{
                String deviceId = e.getDeviceId();
                //增加设备名字查询
                CommonResult<DeviceRespDTO> device = deviceApi.getDevice(deviceId);
                if (device.isSuccess()){
                    if (ObjectUtil.isNotEmpty(device.getData())){
                        e.setDeviceName(device.getData().getDeviceName());
                    }
                }
                CommonResult<ProductCategoryRespDTO> category = null;
                if (StrUtil.isEmpty(deviceId) && e.getProductType() != null) {
                    // 没有选关联设备，则通过产品分类查询分类名称
                    category = productCategoryApi.getProductCategoryById(String.valueOf(e.getProductType()));
                } else if (StrUtil.isNotEmpty(deviceId)) {
                    category = productCategoryApi.getProductCategoryByDeviceId(deviceId);
                }
                // 增加产品分类名字
                if (category != null && category.getData() != null) {
                    e.setProductTypeName(category.getData().getCategoryName());
                }
                //增加人的名字
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getCreator()));
                if (user.isSuccess()){
                    if (ObjectUtil.isNotEmpty(user.getData())){
                        e.setCreator(user.getData().getNickname());
                    }
                }
            });
        }
        return pageResult;
    }

    @Override
    public List<DeviceDrawingDO> getDeviceDrawingList(DeviceDrawingExportReqVO exportReqVO) {
        return deviceDrawingMapper.selectList(exportReqVO);
    }

    @Override
    public List<DeviceDrawingDO> getAllDeviceDrawingList() {
        return deviceDrawingMapper.selectList(new DeviceDrawingExportReqVO());
    }

    @Override
    public List<DeviceDrawingDO> getFileOnEnergyDeviceList(DeviceDrawingExportReqVO drawingExportReqVO) {
        return deviceDrawingMapper.selectList(drawingExportReqVO);
    }

}
