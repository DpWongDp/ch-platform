package com.sn.platform.module.maintenance.service.template;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplatePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateUpdateReqVO;
import com.sn.platform.module.maintenance.convert.template.TemplateConvert;
import com.sn.platform.module.maintenance.dal.dataobject.template.TemplateDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateitems.TemplateItemsDO;
import com.sn.platform.module.maintenance.dal.mysql.template.TemplateMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateitems.TemplateItemsMapper;
import com.sn.platform.module.maintenance.enums.DataTypeConstants;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.*;

/**
 * 维保标准配置(保养,巡检) Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TemplateServiceImpl implements TemplateService {

    @Resource
    private TemplateMapper templateMapper;
    @Resource
    private TemplateItemsMapper templateItemsMapper;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createTemplate(TemplateCreateReqVO createReqVO) {
        LambdaQueryWrapper<TemplateDO> lqw =Wrappers.lambdaQuery();
        lqw.eq(true,TemplateDO::getTemplateCode,createReqVO.getTemplateCode());
        Long aLong = templateMapper.selectCount(lqw);
         if (aLong>0){
             throw exception(TEMPLATE_CODE_EXISTS);
         }
        LambdaQueryWrapper<TemplateDO> product =Wrappers.lambdaQuery();
        product.eq(true,TemplateDO::getDeviceTypeId,createReqVO.getDeviceTypeId());
        Long productLong = templateMapper.selectCount(product);
        if (productLong>0){
            throw exception(TEMPLATE_DEVICE_TYPE_EXISTS);
        }
        // 插入
        TemplateDO template = TemplateConvert.INSTANCE.convert(createReqVO);
        templateMapper.insert(template);
        // 返回
        //工具表插入
        List<TemplateItemsDO> list=new ArrayList<>();
           list.addAll(createReqVO.getProjectDOList());
           list.addAll(createReqVO.getDrawList());
           list.addAll(createReqVO.getToolList());
           list.addAll(createReqVO.getMaterialList());
           if (list.size()>0){
               list.stream().forEach(e->{
                   e.setTemplateId(template.getId());
               });
           }
           templateItemsMapper.insertBatch(list);
        return template.getId();
    }

    @Override
    public void updateTemplate(TemplateUpdateReqVO updateReqVO) {
        // 校验存在
        validateTemplateExists(updateReqVO.getId());
        // 更新
        TemplateDO updateObj = TemplateConvert.INSTANCE.convert(updateReqVO);
        templateMapper.updateById(updateObj);
        //更新绑定的items
        LambdaQueryWrapper<TemplateItemsDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,TemplateItemsDO::getTemplateId,updateObj.getId());
        templateItemsMapper.delete(lqw);
        //工具表插入
        List<TemplateItemsDO> list=new ArrayList<>();
        list.addAll(updateObj.getProjectDOList());
        list.addAll(updateObj.getDrawList());
        list.addAll(updateObj.getToolList());
        list.addAll(updateObj.getMaterialList());
        if (list.size()>0){
            list.stream().forEach(e->{
                e.setTemplateId(updateObj.getId());
            });
        }
        templateItemsMapper.insertBatch(list);
    }

    @Override
    public void deleteTemplate(Long id) {
        // 校验存在
        validateTemplateExists(id);
        // 删除
        templateMapper.deleteById(id);
        //更新绑定的items
        LambdaQueryWrapper<TemplateItemsDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,TemplateItemsDO::getTemplateId,id);
        templateItemsMapper.delete(lqw);
    }

    private void validateTemplateExists(Long id) {
        if (templateMapper.selectById(id) == null) {
            throw exception(TEMPLATE_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTemplate(Set<Long> ids) {
        // 校验存在
        validateTemplateExists(ids);
        // 删除
        templateMapper.deleteBatchIds(ids);
    }

    private void validateTemplateExists(Set<Long> ids) {
        Set<Long> idResult = templateMapper
            .selectList(TemplateDO::getId, ids)
            .stream()
            .map(TemplateDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TEMPLATE_NOT_EXISTS.getCode(),
            TEMPLATE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TemplateDO getTemplate(Long id) {
        TemplateDO templateDO=templateMapper.selectById(id);
        LambdaQueryWrapper<TemplateItemsDO> tlqw=Wrappers.lambdaQuery();
        tlqw.eq(true,TemplateItemsDO::getTemplateId,id);
        List<TemplateItemsDO> list=templateItemsMapper.selectList(tlqw);
        if (list.size()>0){
            list.stream().collect(Collectors.groupingBy(TemplateItemsDO::getToolType, Collectors.toList()))
                    .forEach((accountId, shopProductVoList) -> {
                        System.out.println(accountId);
                        switch (accountId){
                            case DataTypeConstants.MAINTENANCE_TOOL_DRAW_TYPE:templateDO.setDrawList(shopProductVoList);break;
                            case DataTypeConstants.MAINTENANCE_TOOL_TYPE:templateDO.setToolList(shopProductVoList);break;
                            case DataTypeConstants.MAINTENANCE_TOOL_MATERIAL_TYPE:templateDO.setMaterialList(shopProductVoList);break;
                            case DataTypeConstants.MAINTENANCE_TOOL_PROJECT_TYPE:templateDO.setProjectDOList(shopProductVoList);break;
                            default:break;
                        }
                    });
        }
        return templateDO;
    }
    public TemplateDO getTemplateByProductId(Long id) {
        LambdaQueryWrapper<TemplateDO> lqws=Wrappers.lambdaQuery();
        lqws.eq(true,TemplateDO::getDeviceTypeId,id);
        TemplateDO templateDO=templateMapper.selectOne(lqws);
        if (ObjectUtil.isNotEmpty(templateDO)){
            LambdaQueryWrapper<TemplateItemsDO> tlqw=Wrappers.lambdaQuery();
            tlqw.eq(true,TemplateItemsDO::getTemplateId,templateDO.getId());
            List<TemplateItemsDO> list=templateItemsMapper.selectList(tlqw);
            if (list.size()>0){
                list.stream().collect(Collectors.groupingBy(TemplateItemsDO::getToolType, Collectors.toList()))
                        .forEach((accountId, shopProductVoList) -> {
                            System.out.println(accountId);
                            switch (accountId){
                                case DataTypeConstants.MAINTENANCE_TOOL_DRAW_TYPE:templateDO.setDrawList(shopProductVoList);break;
                                case DataTypeConstants.MAINTENANCE_TOOL_TYPE:templateDO.setToolList(shopProductVoList);break;
                                case DataTypeConstants.MAINTENANCE_TOOL_MATERIAL_TYPE:templateDO.setMaterialList(shopProductVoList);break;
                                case DataTypeConstants.MAINTENANCE_TOOL_PROJECT_TYPE:templateDO.setProjectDOList(shopProductVoList);break;
                                default:break;
                            }
                        });
            }
        }
        return templateDO;
    }
    @Override
    public List<TemplateDO> getTemplateList(Collection<Long> ids) {
        return templateMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TemplateDO> getTemplatePage(TemplatePageReqVO pageReqVO) {
        PageResult<TemplateDO> templateDOPageResult = templateMapper.selectPage(pageReqVO);
        if (templateDOPageResult.getList().size()>0){
            List<TemplateDO> list=templateDOPageResult.getList();
            list.forEach(e->{
                if (StringUtils.isNotEmpty(e.getUpdater())){
                    AdminUserRespDTO adminUser = adminUserApi.getUser(Long.valueOf(e.getUpdater())).getData();
                    e.setUpdater(adminUser != null ? adminUser.getNickname() : null);
                }

            });
            templateDOPageResult.setList(list);
        }
        return templateDOPageResult;
    }

    @Override
    public List<TemplateDO> getTemplateList(TemplateExportReqVO exportReqVO) {
        return templateMapper.selectList(exportReqVO);
    }

    @Override
    public TemplateDO getInfoByDeviceId(String id) {
        CommonResult<DeviceRespDTO> device = deviceApi.getDevice(id);
        return this.getTemplateByProductId(Long.valueOf(device.getData().getProductId()));
    }

}
