package com.sn.platform.module.building.util.excel.listen;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.dataobject.typeconfig.TypeConfigDO;
import com.sn.platform.module.building.dal.mysql.typeconfig.TypeConfigMapper;
import com.sn.platform.module.building.service.rcategoryconfig.RcategoryConfigService;
import com.sn.platform.module.building.util.CheckParametersUtil;
import com.sn.platform.module.building.util.excel.vo.RcategoryConfigImportVO;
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
public class RcategoryImportListener extends AnalysisEventListener<RcategoryConfigImportVO> {
    private RcategoryConfigService rcategoryConfigService;

    private TypeConfigMapper typeConfigMapper;
    private List<String> deviceCodeList;

    private List<String> rcategoryConfigCodeList = new ArrayList<>();

    private RcategoryConfigDO rcategoryConfigDO;

    private List<RcategoryConfigDO> list = new ArrayList<>();
    /**
     * 批处理阈值500
     */
    private static final int BATCH_COUNT = 100;

    private static boolean unImport = true;
    private static StringBuffer exceptionStringBuffer = new StringBuffer();

    public RcategoryImportListener(RcategoryConfigService rcategoryConfigService, TypeConfigMapper typeConfigMapper, List<String> stringList) {
        this.rcategoryConfigService = rcategoryConfigService;
        this.typeConfigMapper = typeConfigMapper;
        this.rcategoryConfigCodeList = stringList;
    }

    @Override
    public void invoke(RcategoryConfigImportVO categoryVO, AnalysisContext analysisContext) {
        try {
            CheckParametersUtil.getInstance()
                    .put(categoryVO.getRcategoryCode(), "品类编号")
                    .put(categoryVO.getRcategoryName(), "品类名称")
                    .put(categoryVO.getPropertyName(), "资产名称")
                    .put(categoryVO.getTypeCode(), "资产类型编号")
                    .put(categoryVO.getBrand(), "品牌")
                    .put(categoryVO.getSpecificationModel(), "规格型号")
                    .put(categoryVO.getInventoryUpLimit(), "安全库存上限")
                    .put(categoryVO.getInventoryLowerLimit(), "安全库存下限")
                    .put(categoryVO.getUnit(), "计量单位")
                    .put(categoryVO.getRemarks(), "备注").checkParameter();
            RcategoryConfigDO importDevice = new RcategoryConfigDO();
            BeanUtils.copyProperties(categoryVO, importDevice);
            boolean contains = rcategoryConfigCodeList.contains(categoryVO.getRcategoryCode());
            if (contains) {
                exceptionStringBuffer.append(categoryVO.getRcategoryCode()).append("品类编号已存在!\n");
                unImport = false;
            }
            if (rcategoryConfigCodeList.contains(categoryVO.getRcategoryCode())) {
                exceptionStringBuffer.append(categoryVO.getRcategoryCode()).append("品类编号已重复存在文件中!\n");
                unImport = false;
            } else {
                rcategoryConfigCodeList.add(categoryVO.getRcategoryCode());
            }
            //如果查询出数据,则有
            LambdaQueryWrapper<TypeConfigDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true, TypeConfigDO::getTypeCode, categoryVO.getTypeCode());
            TypeConfigDO typeConfigDO = typeConfigMapper.selectOne(lqw);
            if (ObjectUtil.isNotEmpty(typeConfigDO)) {
                importDevice.setTypeId(typeConfigDO.getId());
                importDevice.setTypeName(typeConfigDO.getTypeName());
            } else {
                exceptionStringBuffer.append(categoryVO.getTypeCode()).append("资产类型编号未找到!\n");
                unImport = false;
            }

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
                Boolean insert = rcategoryConfigService.insertBatch(list);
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
