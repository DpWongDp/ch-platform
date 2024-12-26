package com.sn.platform.module.system.service.permission;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.sn.platform.framework.common.enums.CommonStatusEnum;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.system.controller.admin.permission.vo.menu.MenuListReqVO;
import com.sn.platform.module.system.controller.admin.permission.vo.menu.MenuSaveVO;
import com.sn.platform.module.system.dal.dataobject.permission.MenuDO;
import com.sn.platform.module.system.dal.mysql.permission.MenuMapper;
import com.sn.platform.module.system.enums.permission.MenuTypeEnum;
import com.sn.platform.module.system.service.tenant.TenantService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.util.collection.SetUtils.asSet;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.*;
import static com.sn.platform.module.system.dal.dataobject.permission.MenuDO.ID_ROOT;
import static com.sn.platform.module.system.enums.ErrorCodeConstants.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;

@Slf4j
@SpringBootTest
//@Import(MenuServiceImpl.class)
public class MenuServiceImplTest {

    @Resource
    private MenuServiceImpl menuService;

    @Resource
    private MenuMapper menuMapper;

    @MockBean
    private PermissionService permissionService;
    @MockBean
    private TenantService tenantService;

    @Test
    void test_injectPropertyMenu() {
//        BufferedReader reader = ResourceUtil.getUtf8Reader("propertyMenu.json");
        String menuListJson = """
                [
                  {
                    "id": 1845643009575198722,
                    "name": "资产管理",
                    "permission": "",
                    "type": 1,
                    "sort": 12,
                    "parentId": 0,
                    "path": "/assets",
                    "icon": "ep:cold-drink",
                    "component": "",
                    "componentName": "",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728870559000,
                    "updateTime": 1728870775000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845643451340267521,
                    "name": "资产台账",
                    "permission": "",
                    "type": 1,
                    "sort": 1,
                    "parentId": 1845643009575198722,
                    "path": "account",
                    "icon": "",
                    "component": "",
                    "componentName": "",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728870664000,
                    "updateTime": 1729127439000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845645068059910146,
                    "name": "资产台账",
                    "permission": "",
                    "type": 2,
                    "sort": 1,
                    "parentId": 1845643451340267521,
                    "path": "asset_account",
                    "icon": "",
                    "component": "assets/account/device/index",
                    "componentName": "AssetAccount",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728871049000,
                    "updateTime": 1729241852000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845645739081441281,
                    "name": "电子地图",
                    "permission": "",
                    "type": 2,
                    "sort": 2,
                    "parentId": 1845643451340267521,
                    "path": "asset_map",
                    "icon": "",
                    "component": "assets/account/map/index",
                    "componentName": "AssetMap",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728871209000,
                    "updateTime": 1728871209000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845643593430704130,
                    "name": "仓库管理",
                    "permission": "",
                    "type": 1,
                    "sort": 2,
                    "parentId": 1845643009575198722,
                    "path": "warehouse",
                    "icon": "",
                    "component": "",
                    "componentName": "",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728870698000,
                    "updateTime": 1728870698000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845646194347974658,
                    "name": "实时库存",
                    "permission": "",
                    "type": 2,
                    "sort": 1,
                    "parentId": 1845643593430704130,
                    "path": "real_time_inventory",
                    "icon": "",
                    "component": "assets/warehouse/real-time/index",
                    "componentName": "RealTimeInventory",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728871318000,
                    "updateTime": 1729234542000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845646716790480898,
                    "name": "出库入库",
                    "permission": "",
                    "type": 2,
                    "sort": 2,
                    "parentId": 1845643593430704130,
                    "path": "outbound_inbound",
                    "icon": "",
                    "component": "assets/warehouse/outbound-inbound/index",
                    "componentName": "OutboundInbound",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728871442000,
                    "updateTime": 1729234549000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845647269805268994,
                    "name": "安装拆卸",
                    "permission": "",
                    "type": 2,
                    "sort": 3,
                    "parentId": 1845643593430704130,
                    "path": "install_dismantle",
                    "icon": "",
                    "component": "assets/warehouse/install-dismantle/index",
                    "componentName": "InstallDismantle",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728871574000,
                    "updateTime": 1729234562000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845647765936906241,
                    "name": "领用退库",
                    "permission": "",
                    "type": 2,
                    "sort": 4,
                    "parentId": 1845643593430704130,
                    "path": "use_remove",
                    "icon": "",
                    "component": "assets/warehouse/use-remove/index",
                    "componentName": "UseRemove",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728871693000,
                    "updateTime": 1729234590000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845647999123431426,
                    "name": "报废报丢",
                    "permission": "",
                    "type": 2,
                    "sort": 5,
                    "parentId": 1845643593430704130,
                    "path": "scrap_report",
                    "icon": "",
                    "component": "assets/warehouse/scrap-report/index",
                    "componentName": "ScrapReport",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728871748000,
                    "updateTime": 1729234603000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1847213735105613826,
                    "name": "资产转移",
                    "permission": "",
                    "type": 2,
                    "sort": 6,
                    "parentId": 1845643593430704130,
                    "path": "asset_transfer",
                    "icon": "",
                    "component": "assets/warehouse/asset-transfer/index",
                    "componentName": "AssetTransfer",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729245049000,
                    "updateTime": 1729474798000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845643753401458690,
                    "name": "视频巡更",
                    "permission": "",
                    "type": 1,
                    "sort": 3,
                    "parentId": 1845643009575198722,
                    "path": "assets_patrol",
                    "icon": "",
                    "component": "",
                    "componentName": "",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728870736000,
                    "updateTime": 1729473095000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1848170757993091073,
                    "name": "巡更计划",
                    "permission": "",
                    "type": 2,
                    "sort": 1,
                    "parentId": 1845643753401458690,
                    "path": "patrol_plan",
                    "icon": "",
                    "component": "assets/patrol/plan/index",
                    "componentName": "PatrolPlan",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729473221000,
                    "updateTime": 1729473221000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1848170979435565058,
                    "name": "巡更任务",
                    "permission": "",
                    "type": 2,
                    "sort": 2,
                    "parentId": 1845643753401458690,
                    "path": "patrol_mission",
                    "icon": "",
                    "component": "assets/patrol/mission/index",
                    "componentName": "PatrolMission",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729473274000,
                    "updateTime": 1729473274000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1848172873788772353,
                    "name": "巡更报告",
                    "permission": "",
                    "type": 2,
                    "sort": 4,
                    "parentId": 1845643753401458690,
                    "path": "patrol_report",
                    "icon": "",
                    "component": "assets/patrol/report/index",
                    "componentName": "PatrolReport",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729473725000,
                    "updateTime": 1729473841000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1848173689115332609,
                    "name": "告警查询",
                    "permission": "",
                    "type": 2,
                    "sort": 5,
                    "parentId": 1845643753401458690,
                    "path": "patrol_alarm",
                    "icon": "",
                    "component": "assets/patrol/alarm/index",
                    "componentName": "PatrolAlarm",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729473920000,
                    "updateTime": 1732012115000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1858819813431197698,
                    "name": "我的巡更",
                    "permission": "",
                    "type": 2,
                    "sort": 3,
                    "parentId": 1845643753401458690,
                    "path": "my_patrol",
                    "icon": "",
                    "component": "assets/patrol/my/index",
                    "componentName": "MyPatrol",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1732012153000,
                    "updateTime": 1732012153000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845644101977481217,
                    "name": "资产盘点",
                    "permission": "",
                    "type": 1,
                    "sort": 4,
                    "parentId": 1845643009575198722,
                    "path": "stocktaking",
                    "icon": "",
                    "component": "",
                    "componentName": "",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728870819000,
                    "updateTime": 1729474412000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1848176365412634626,
                    "name": "盘点任务",
                    "permission": "",
                    "type": 2,
                    "sort": 2,
                    "parentId": 1845644101977481217,
                    "path": "stocktaking_mission",
                    "icon": "",
                    "component": "assets/stocktaking/mission/index",
                    "componentName": "StocktakingMission",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729474558000,
                    "updateTime": 1729474630000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1848176607876960257,
                    "name": "盘点记录",
                    "permission": "",
                    "type": 2,
                    "sort": 4,
                    "parentId": 1845644101977481217,
                    "path": "stocktaking_record",
                    "icon": "",
                    "component": "assets/stocktaking/record/index",
                    "componentName": "StocktakingRecord",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729474615000,
                    "updateTime": 1732012045000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1848176793265197057,
                    "name": "盘点计划",
                    "permission": "",
                    "type": 2,
                    "sort": 1,
                    "parentId": 1845644101977481217,
                    "path": "stocktaking_plan",
                    "icon": "",
                    "component": "assets/stocktaking/plan/index",
                    "componentName": "StocktakingPlan",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729474660000,
                    "updateTime": 1729474660000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1849263888922660865,
                    "name": "盘点告警",
                    "permission": "",
                    "type": 2,
                    "sort": 5,
                    "parentId": 1845644101977481217,
                    "path": "stocktaking_alarm",
                    "icon": "",
                    "component": "assets/stocktaking/alarm/index",
                    "componentName": "StocktakingAlarm",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729733843000,
                    "updateTime": 1732012057000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1858819577346408450,
                    "name": "我的盘点",
                    "permission": "",
                    "type": 2,
                    "sort": 3,
                    "parentId": 1845644101977481217,
                    "path": "my_stocktaking",
                    "icon": "",
                    "component": "assets/stocktaking/my/index",
                    "componentName": "MyStocktaking",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1732012097000,
                    "updateTime": 1732012097000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845644241127710721,
                    "name": "基础设置",
                    "permission": "",
                    "type": 1,
                    "sort": 5,
                    "parentId": 1845643009575198722,
                    "path": "assets_setting",
                    "icon": "",
                    "component": "",
                    "componentName": "",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728870852000,
                    "updateTime": 1728870852000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845650785160503298,
                    "name": "仓库管理",
                    "permission": "",
                    "type": 2,
                    "sort": 1,
                    "parentId": 1845644241127710721,
                    "path": "warehouseMGT",
                    "icon": "",
                    "component": "assets/settings/warehouse/index",
                    "componentName": "WarehouseMGT",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728872412000,
                    "updateTime": 1728872609000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845651036445450241,
                    "name": "资产分类",
                    "permission": "",
                    "type": 2,
                    "sort": 2,
                    "parentId": 1845644241127710721,
                    "path": "asset_classify",
                    "icon": "",
                    "component": "assets/settings/classify/index",
                    "componentName": "AssetClassify",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728872472000,
                    "updateTime": 1728872600000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845651255270678529,
                    "name": "资产品类",
                    "permission": "",
                    "type": 2,
                    "sort": 3,
                    "parentId": 1845644241127710721,
                    "path": "asset_category",
                    "icon": "",
                    "component": "assets/settings/category/index",
                    "componentName": "AssetCategory",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728872524000,
                    "updateTime": 1728872592000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1845651498779385858,
                    "name": "资产标签",
                    "permission": "",
                    "type": 2,
                    "sort": 4,
                    "parentId": 1845644241127710721,
                    "path": "asset_label",
                    "icon": "",
                    "component": "assets/settings/label/index",
                    "componentName": "AssetLabel",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1728872583000,
                    "updateTime": 1728872583000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  },
                  {
                    "id": 1846186106180706305,
                    "name": "RFID信息管理",
                    "permission": "",
                    "type": 2,
                    "sort": 5,
                    "parentId": 1845644241127710721,
                    "path": "RFID_info",
                    "icon": "",
                    "component": "assets/settings/info/index",
                    "componentName": "RFIDInfo",
                    "status": 0,
                    "visible": true,
                    "keepAlive": true,
                    "alwaysShow": true,
                    "createTime": 1729000043000,
                    "updateTime": 1729000043000,
                    "creator": "1",
                    "updater": "1",
                    "deleted": false
                  }
                ]
                """;
        TenantContextHolder.setTenantId(1L);
        JSONArray objects = JSON.parseArray(menuListJson);
        objects.forEach(obj -> {
            MenuDO menuDO = JSON.parseObject(obj.toString(), MenuDO.class);
            menuMapper.insert(menuDO);
        });
//        List<MenuDO> menuDOList = JSONUtil.toList(menuListJson, MenuDO.class);
//        menuDOList.forEach(m -> menuMapper.insert(m));
    }

    @Test
    public void testCreateMenu_success() {
        // mock 数据（构造父菜单）
        MenuDO menuDO = buildMenuDO(MenuTypeEnum.MENU,
                "parent", 0L);
        menuMapper.insert(menuDO);
        Long parentId = menuDO.getId();
        // 准备参数
        MenuSaveVO reqVO = randomPojo(MenuSaveVO.class, o -> {
            o.setParentId(parentId);
            o.setName("testSonName");
            o.setType(MenuTypeEnum.MENU.getType());
        }).setId(null); // 防止 id 被赋值
        Long menuId = menuService.createMenu(reqVO);

        // 校验记录的属性是否正确
        MenuDO dbMenu = menuMapper.selectById(menuId);
        assertPojoEquals(reqVO, dbMenu, "id");
    }

    @Test
    public void testUpdateMenu_success() {
        // mock 数据（构造父子菜单）
        MenuDO sonMenuDO = createParentAndSonMenu();
        Long sonId = sonMenuDO.getId();
        // 准备参数
        MenuSaveVO reqVO = randomPojo(MenuSaveVO.class, o -> {
            o.setId(sonId);
            o.setName("testSonName"); // 修改名字
            o.setParentId(sonMenuDO.getParentId());
            o.setType(MenuTypeEnum.MENU.getType());
        });

        // 调用
        menuService.updateMenu(reqVO);
        // 校验记录的属性是否正确
        MenuDO dbMenu = menuMapper.selectById(sonId);
        assertPojoEquals(reqVO, dbMenu);
    }

    @Test
    public void testUpdateMenu_sonIdNotExist() {
        // 准备参数
        MenuSaveVO reqVO = randomPojo(MenuSaveVO.class);
        // 调用，并断言异常
        assertServiceException(() -> menuService.updateMenu(reqVO), MENU_NOT_EXISTS);
    }

    @Test
    public void testDeleteMenu_success() {
        // mock 数据
        MenuDO menuDO = randomPojo(MenuDO.class);
        menuMapper.insert(menuDO);
        // 准备参数
        Long id = menuDO.getId();

        // 调用
        menuService.deleteMenu(id);
        // 断言
        MenuDO dbMenuDO = menuMapper.selectById(id);
        assertNull(dbMenuDO);
        verify(permissionService).processMenuDeleted(id);
    }

    @Test
    public void testDeleteMenu_menuNotExist() {
        assertServiceException(() -> menuService.deleteMenu(randomLongId()),
                MENU_NOT_EXISTS);
    }

    @Test
    public void testDeleteMenu_existChildren() {
        // mock 数据（构造父子菜单）
        MenuDO sonMenu = createParentAndSonMenu();
        // 准备参数
        Long parentId = sonMenu.getParentId();

        // 调用并断言异常
        assertServiceException(() -> menuService.deleteMenu(parentId), MENU_EXISTS_CHILDREN);
    }

    @Test
    public void testGetMenuList_all() {
        // mock 数据
        MenuDO menu100 = randomPojo(MenuDO.class);
        menuMapper.insert(menu100);
        MenuDO menu101 = randomPojo(MenuDO.class);
        menuMapper.insert(menu101);
        // 准备参数

        // 调用
        List<MenuDO> list = menuService.getMenuList();
        // 断言
        assertEquals(2, list.size());
        assertPojoEquals(menu100, list.get(0));
        assertPojoEquals(menu101, list.get(1));
    }

    @Test
    public void testGetMenuList() {
        // mock 数据
        MenuDO menuDO = randomPojo(MenuDO.class, o -> o.setName("芋艿").setStatus(CommonStatusEnum.ENABLE.getStatus()));
        menuMapper.insert(menuDO);
        // 测试 status 不匹配
        menuMapper.insert(cloneIgnoreId(menuDO, o -> o.setStatus(CommonStatusEnum.DISABLE.getStatus())));
        // 测试 name 不匹配
        menuMapper.insert(cloneIgnoreId(menuDO, o -> o.setName("艿")));
        // 准备参数
        MenuListReqVO reqVO = new MenuListReqVO().setName("芋").setStatus(CommonStatusEnum.ENABLE.getStatus());

        // 调用
        List<MenuDO> result = menuService.getMenuList(reqVO);
        // 断言
        assertEquals(1, result.size());
        assertPojoEquals(menuDO, result.get(0));
    }

    @Test
    public void testGetMenuListByTenant() {
        // mock 数据
        MenuDO menu100 = randomPojo(MenuDO.class, o -> o.setId(100L).setStatus(CommonStatusEnum.ENABLE.getStatus()));
        menuMapper.insert(menu100);
        MenuDO menu101 = randomPojo(MenuDO.class, o -> o.setId(101L).setStatus(CommonStatusEnum.DISABLE.getStatus()));
        menuMapper.insert(menu101);
        MenuDO menu102 = randomPojo(MenuDO.class, o -> o.setId(102L).setStatus(CommonStatusEnum.ENABLE.getStatus()));
        menuMapper.insert(menu102);
        // mock 过滤菜单
        Set<Long> menuIds = asSet(100L, 101L);
        doNothing().when(tenantService).handleTenantMenu(argThat(handler -> {
            handler.handle(menuIds);
            return true;
        }));
        // 准备参数
        MenuListReqVO reqVO = new MenuListReqVO().setStatus(CommonStatusEnum.ENABLE.getStatus());

        // 调用
        List<MenuDO> result = menuService.getMenuListByTenant(reqVO);
        // 断言
        assertEquals(1, result.size());
        assertPojoEquals(menu100, result.get(0));
    }

    @Test
    public void testGetMenuIdListByPermissionFromCache() {
        // mock 数据
        MenuDO menu100 = randomPojo(MenuDO.class);
        menuMapper.insert(menu100);
        MenuDO menu101 = randomPojo(MenuDO.class);
        menuMapper.insert(menu101);
        // 准备参数
        String permission = menu100.getPermission();

        // 调用
        List<Long> ids = menuService.getMenuIdListByPermissionFromCache(permission);
        // 断言
        assertEquals(1, ids.size());
        assertEquals(menu100.getId(), ids.get(0));
    }

    @Test
    public void testGetMenuList_ids() {
        // mock 数据
        MenuDO menu100 = randomPojo(MenuDO.class);
        menuMapper.insert(menu100);
        MenuDO menu101 = randomPojo(MenuDO.class);
        menuMapper.insert(menu101);
        // 准备参数
        Collection<Long> ids = Collections.singleton(menu100.getId());

        // 调用
        List<MenuDO> list = menuService.getMenuList(ids);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(menu100, list.get(0));
    }

    @Test
    public void testGetMenu() {
        // mock 数据
        MenuDO menu = randomPojo(MenuDO.class);
        menuMapper.insert(menu);
        // 准备参数
        Long id = menu.getId();

        // 调用
        MenuDO dbMenu = menuService.getMenu(id);
        // 断言
        assertPojoEquals(menu, dbMenu);
    }

    @Test
    public void testValidateParentMenu_success() {
        // mock 数据
        MenuDO menuDO = buildMenuDO(MenuTypeEnum.MENU, "parent", 0L);
        menuMapper.insert(menuDO);
        // 准备参数
        Long parentId = menuDO.getId();

        // 调用，无需断言
        menuService.validateParentMenu(parentId, null);
    }

    @Test
    public void testValidateParentMenu_canNotSetSelfToBeParent() {
        // 调用，并断言异常
        assertServiceException(() -> menuService.validateParentMenu(1L, 1L),
                MENU_PARENT_ERROR);
    }

    @Test
    public void testValidateParentMenu_parentNotExist() {
        // 调用，并断言异常
        assertServiceException(() -> menuService.validateParentMenu(randomLongId(), null),
                MENU_PARENT_NOT_EXISTS);
    }

    @Test
    public void testValidateParentMenu_parentTypeError() {
        // mock 数据
        MenuDO menuDO = buildMenuDO(MenuTypeEnum.BUTTON, "parent", 0L);
        menuMapper.insert(menuDO);
        // 准备参数
        Long parentId = menuDO.getId();

        // 调用，并断言异常
        assertServiceException(() -> menuService.validateParentMenu(parentId, null),
                MENU_PARENT_NOT_DIR_OR_MENU);
    }

    @Test
    public void testValidateMenu_success() {
        // mock 父子菜单
        MenuDO sonMenu = createParentAndSonMenu();
        // 准备参数
        Long parentId = sonMenu.getParentId();
        Long otherSonMenuId = randomLongId();
        String otherSonMenuName = randomString();

        // 调用，无需断言
        menuService.validateMenu(parentId, otherSonMenuName, otherSonMenuId);
    }

    @Test
    public void testValidateMenu_sonMenuNameDuplicate() {
        // mock 父子菜单
        MenuDO sonMenu = createParentAndSonMenu();
        // 准备参数
        Long parentId = sonMenu.getParentId();
        Long otherSonMenuId = randomLongId();
        String otherSonMenuName = sonMenu.getName(); //相同名称

        // 调用，并断言异常
        assertServiceException(() -> menuService.validateMenu(parentId, otherSonMenuName, otherSonMenuId),
                MENU_NAME_DUPLICATE);
    }

    // ====================== 初始化方法 ======================

    /**
     * 插入父子菜单，返回子菜单
     *
     * @return 子菜单
     */
    private MenuDO createParentAndSonMenu() {
        // 构造父子菜单
        MenuDO parentMenuDO = buildMenuDO(MenuTypeEnum.MENU, "parent", ID_ROOT);
        menuMapper.insert(parentMenuDO);
        // 构建子菜单
        MenuDO sonMenuDO = buildMenuDO(MenuTypeEnum.MENU, "testSonName",
                parentMenuDO.getParentId());
        menuMapper.insert(sonMenuDO);
        return sonMenuDO;
    }

    private MenuDO buildMenuDO(MenuTypeEnum type, String name, Long parentId) {
        return buildMenuDO(type, name, parentId, randomCommonStatus());
    }

    private MenuDO buildMenuDO(MenuTypeEnum type, String name, Long parentId, Integer status) {
        return randomPojo(MenuDO.class, o -> o.setId(null).setName(name).setParentId(parentId)
                .setType(type.getType()).setStatus(status));
    }

}
