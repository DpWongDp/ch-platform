package com.sn.platform.module.emergency.service.supplies;

import com.alibaba.nacos.common.utils.StringUtils;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesExportReqVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesPageReqVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesUpdateReqVO;
import com.sn.platform.module.emergency.convert.supplies.SuppliesConvert;
import com.sn.platform.module.emergency.dal.dataobject.supplies.SuppliesDO;
import com.sn.platform.module.emergency.dal.mysql.supplies.SuppliesMapper;
import com.sn.platform.module.emergency.utils.RpcUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.emergency.enums.ErrorCodeConstants.SUPPLIES_NOT_EXISTS;

/**
 * 应急物资 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class SuppliesServiceImpl implements SuppliesService {

    @Resource
    private SuppliesMapper suppliesMapper;

  @Resource
  private RpcUtils rpcUtils;
    @Override
    public Long createSupplies(SuppliesCreateReqVO createReqVO) {
        // 插入
        SuppliesDO supplies = SuppliesConvert.INSTANCE.convert(createReqVO);
        suppliesMapper.insert(supplies);
        // 返回
        return supplies.getId();
    }

    @Override
    public void updateSupplies(SuppliesUpdateReqVO updateReqVO) {
        // 校验存在
        validateSuppliesExists(updateReqVO.getId());
        // 更新
        SuppliesDO updateObj = SuppliesConvert.INSTANCE.convert(updateReqVO);
        suppliesMapper.updateById(updateObj);
    }

    @Override
    public void deleteSupplies(Long id) {
        // 校验存在
        validateSuppliesExists(id);
        // 删除
        suppliesMapper.deleteById(id);
    }

    @Override
    public void deleteByBatchIds(String ids) {
        try {
            if (StringUtils.isNotEmpty(ids)) {
                String[] idArray = ids.split(",");
                for (String id : idArray) {
                    this.deleteSupplies(Long.valueOf(id));
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    private void validateSuppliesExists(Long id) {
        if (suppliesMapper.selectById(id) == null) {
            throw exception(SUPPLIES_NOT_EXISTS);
        }
    }

    @Override
    public SuppliesDO getSupplies(Long id) {
      SuppliesDO suppliesDO= suppliesMapper.selectById(id);
        return suppliesDO;
    }

    @Override
    public List<SuppliesDO> getSuppliesList(Collection<Long> ids) {
        return suppliesMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<SuppliesDO> getSuppliesPage(SuppliesPageReqVO pageReqVO) {
        PageResult<SuppliesDO> list=suppliesMapper.selectPage(pageReqVO);
        list.setList(rpcUtils.suppliesRefactorList(list.getList()));
            return list;
    }

    @Override
    public List<SuppliesDO> getSuppliesList(SuppliesExportReqVO exportReqVO) {
        return suppliesMapper.selectList(exportReqVO);
    }

}
