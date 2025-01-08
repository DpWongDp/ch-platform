package com.sn.platform.module.building.util.excel.listen;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.service.rfidconfig.RfidConfigService;
import com.sn.platform.module.building.util.CheckParametersUtil;
import com.sn.platform.module.building.util.excel.vo.RfidConfigImportVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author lg
 */
@Slf4j
public class RfidImportListener extends AnalysisEventListener<RfidConfigImportVO> {
    private RfidConfigService rfidConfigService;
    private SpaceApi spaceApi;

    private List<String> deviceCodeList;

    private List<String> execlDeviceCodeList = new ArrayList<>();

    private List<RfidConfigDO> list = new ArrayList<>();
    /**
     * 批处理阈值500
     */
    private static final int BATCH_COUNT = 100;

    private static boolean unImport = true;
    private static StringBuffer exceptionStringBuffer = new StringBuffer();

    public RfidImportListener(RfidConfigService rfidConfigService, SpaceApi spaceApi, List<String> rfidConfigCodeList) {
        this.rfidConfigService = rfidConfigService;
        this.spaceApi = spaceApi;
        this.execlDeviceCodeList = rfidConfigCodeList;
    }

    @Override
    public void invoke(RfidConfigImportVO categoryVO, AnalysisContext analysisContext) {
        RcategoryConfigDO rcategoryConfigDO = new RcategoryConfigDO();
        try {
            CheckParametersUtil.getInstance()
                    .put(categoryVO.getRfidCode(), "rfid编号")
                    .put(categoryVO.getSpaceCode(), "区域编码")
                    .put(categoryVO.getRfidName(), "rfid名称")
                    .put(categoryVO.getRemarks(), "详情").checkParameter();
            boolean contains = execlDeviceCodeList.contains(categoryVO.getRfidCode());
            if (contains) {
                exceptionStringBuffer.append(categoryVO.getRfidCode()).append("rfid编号已存在!\n");
                unImport = false;
            }
            if (execlDeviceCodeList.contains(categoryVO.getRfidCode())) {
                exceptionStringBuffer.append(categoryVO.getRfidCode()).append("rfid编号已重复存在文件中!\n");
                unImport = false;
            } else {
                execlDeviceCodeList.add(categoryVO.getRfidCode());
            }
            BeanUtils.copyProperties(categoryVO, rcategoryConfigDO);
            RfidConfigDO importDevice = new RfidConfigDO();
            CommonResult<SpaceRespDTO> spaceByName = spaceApi.getSpaceByCode(categoryVO.getSpaceCode());
            //如果查询出数据,则有
            if (ObjectUtil.isNotEmpty(spaceByName)) {
                importDevice.setSpaceId(spaceByName.getData().getId());
                importDevice.setSpaceName(spaceByName.getData().getSpaceName());
            } else {
                exceptionStringBuffer.append(categoryVO.getSpaceCode()).append("区域编码未找到!\n");
                unImport = false;
            }
            importDevice.setRfidName(categoryVO.getRfidName());
            importDevice.setRfidCode(categoryVO.getRfidCode());
            importDevice.setRemarks(categoryVO.getRemarks());
            importDevice.setStatus(0);
            //将数据添加到List集合
            list.add(importDevice);
        } catch (Exception e) {
            releaseResources();
            e.printStackTrace();
            throw new ServiceException(300, e.getMessage());
        }
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        try {
            log.debug("开始保存数据");
            if (list.size() > 0 && unImport) {
                list = list.stream().filter(Objects::nonNull).collect(Collectors.toList());
                Boolean insert = rfidConfigService.insertBatch(list);
                return;
            }
            exceptionStringBuffer.append("请重新检查文件后再导入");
            throw exception(exceptionStringBuffer.toString());
        } finally {
            releaseResources();
        }
    }

    /**
     *
     */
    private void releaseResources() {
        exceptionStringBuffer.delete(0, exceptionStringBuffer.length());
        unImport = true;
        this.list.clear();
    }
}
