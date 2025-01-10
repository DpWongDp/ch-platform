package com.sn.platform.module.building.service.typeconfig;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.framework.tenant.core.job.TenantJob;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigTreeRespVO;
import com.sn.platform.module.building.convert.TypeConvert;
import com.sn.platform.module.building.dal.dataobject.typeconfig.TypeConfigDO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class TypeConfigServiceImplTest {

    @Autowired
    private TypeConfigService typeConfigService;

    @Test
    @TenantJob
    void getTypeConfigList() {
        TenantContextHolder.setTenantId(1862435255707201537L);
        long id = 0L;
        List<TypeConfigDO> typeConfigList = typeConfigService.getTypeConfigList(String.valueOf(id));
        // System.out.println("typeConfigList = " + JSONUtil.toJsonStr(typeConfigList));
        List<TypeConfigTreeRespVO> treeList = TypeConvert.INSTANCE.buildTypeTree(String.valueOf(id), typeConfigList);
        System.out.println("typeConfigList = " + JSONUtil.toJsonStr(treeList));
    }

    @Test
    void testGetTypeConfigList() {
        TenantContextHolder.setTenantId(1862435255707201537L);
        List<TypeConfigTreeRespVO> typeConfigTree = typeConfigService.getTypeConfigTree(4L);
        System.out.println("typeConfigTree = " + JSONUtil.toJsonStr(typeConfigTree));

        // TypeConfigTreeRespVO root = typeConfigTree.get(0);
        // Long id = root.getChildren().get(2).getId();
        // List<TypeConfigTreeRespVO> typeConfigTree1 = typeConfigService.getTypeConfigTree(id);
        // System.out.println("typeConfigTree1 = " + JSONUtil.toJsonStr(typeConfigTree1));
    }
}