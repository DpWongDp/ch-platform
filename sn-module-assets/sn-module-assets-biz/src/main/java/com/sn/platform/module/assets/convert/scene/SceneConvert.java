package com.sn.platform.module.assets.convert.scene;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.scene.vo.SceneCreateReqVO;
import com.sn.platform.module.assets.controller.admin.scene.vo.SceneExcelVO;
import com.sn.platform.module.assets.controller.admin.scene.vo.SceneRespVO;
import com.sn.platform.module.assets.controller.admin.scene.vo.SceneUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.scene.SceneDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产设备场景管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface SceneConvert {

    SceneConvert INSTANCE = Mappers.getMapper(SceneConvert.class);

    SceneDO convert(SceneCreateReqVO bean);

    SceneDO convert(SceneUpdateReqVO bean);

    SceneRespVO convert(SceneDO bean);

    List<SceneRespVO> convertList(List<SceneDO> list);

    PageResult<SceneRespVO> convertPage(PageResult<SceneDO> page);

    List<SceneExcelVO> convertList02(List<SceneDO> list);

}
