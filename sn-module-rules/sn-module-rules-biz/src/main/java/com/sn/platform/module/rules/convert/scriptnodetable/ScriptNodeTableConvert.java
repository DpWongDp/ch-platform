package com.sn.platform.module.rules.convert.scriptnodetable;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableCreateReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableExcelVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableRespVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.scriptnodetable.ScriptNodeTableDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 规则引擎脚本节点 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface ScriptNodeTableConvert {

    ScriptNodeTableConvert INSTANCE = Mappers.getMapper(ScriptNodeTableConvert.class);

    ScriptNodeTableDO convert(ScriptNodeTableCreateReqVO bean);

    ScriptNodeTableDO convert(ScriptNodeTableUpdateReqVO bean);

    ScriptNodeTableRespVO convert(ScriptNodeTableDO bean);

    List<ScriptNodeTableRespVO> convertList(List<ScriptNodeTableDO> list);

    PageResult<ScriptNodeTableRespVO> convertPage(PageResult<ScriptNodeTableDO> page);

    List<ScriptNodeTableExcelVO> convertList02(List<ScriptNodeTableDO> list);

}
