package com.sn.platform.module.maintenance.convert.templateitems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsExcelVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateitems.TemplateItemsDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 保养标准关联工具 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateItemsConvert {

    TemplateItemsConvert INSTANCE = Mappers.getMapper(TemplateItemsConvert.class);

    TemplateItemsDO convert(TemplateItemsCreateReqVO bean);

    TemplateItemsDO convert(TemplateItemsUpdateReqVO bean);

    TemplateItemsRespVO convert(TemplateItemsDO bean);

    List<TemplateItemsRespVO> convertList(List<TemplateItemsDO> list);

    PageResult<TemplateItemsRespVO> convertPage(PageResult<TemplateItemsDO> page);

    List<TemplateItemsExcelVO> convertList02(List<TemplateItemsDO> list);

}
