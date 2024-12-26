-- root
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845643009575198722, '资产管理', '', 1, 12, 0, '/assets', 'ep:cold-drink', '', '', 0, b'1', b'1', b'1', '1',
        '2024-10-14 09:49:19', '1', '2024-10-14 09:52:55', b'0');

-- 资产管理
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845643451340267521, '资产台账', '', 1, 1, 1845643009575198722, 'account', '', '', '', 0, b'1', b'1', b'1', '1',
        '2024-10-14 09:51:04', '1', '2024-10-17 09:10:39', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845643593430704130, '仓库管理', '', 1, 2, 1845643009575198722, 'warehouse', '', '', '', 0, b'1', b'1', b'1',
        '1', '2024-10-14 09:51:38', '1', '2024-10-14 09:51:38', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845643753401458690, '视频巡更', '', 1, 3, 1845643009575198722, 'assets_patrol', '', '', '', 0, b'1', b'1',
        b'1', '1', '2024-10-14 09:52:16', '1', '2024-10-21 09:11:35', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845644101977481217, '资产盘点', '', 1, 4, 1845643009575198722, 'stocktaking', '', '', '', 0, b'1', b'1', b'1',
        '1', '2024-10-14 09:53:39', '1', '2024-10-21 09:33:32', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845644241127710721, '基础设置', '', 1, 5, 1845643009575198722, 'assets_setting', '', '', '', 0, b'1', b'1',
        b'1', '1', '2024-10-14 09:54:12', '1', '2024-10-14 09:54:12', b'0');

-- 资产管理-资产台账
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845645068059910146, '资产台账', '', 2, 1, 1845643451340267521, 'asset_account', '',
        'assets/account/device/index', 'AssetAccount', 0, b'1', b'1', b'1', '1', '2024-10-14 09:57:29', '1',
        '2024-10-18 16:57:32', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845645739081441281, '电子地图', '', 2, 2, 1845643451340267521, 'asset_map', '', 'assets/account/map/index',
        'AssetMap', 0, b'1', b'1', b'1', '1', '2024-10-14 10:00:09', '1', '2024-10-14 10:00:09', b'0');
-- 资产管理-仓库管理
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845646194347974658, '实时库存', '', 2, 1, 1845643593430704130, 'real_time_inventory', '',
        'assets/warehouse/real-time/index', 'RealTimeInventory', 0, b'1', b'1', b'1', '1', '2024-10-14 10:01:58', '1',
        '2024-10-18 14:55:42', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845646716790480898, '出库入库', '', 2, 2, 1845643593430704130, 'outbound_inbound', '',
        'assets/warehouse/outbound-inbound/index', 'OutboundInbound', 0, b'1', b'1', b'1', '1', '2024-10-14 10:04:02',
        '1', '2024-10-18 14:55:49', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845647269805268994, '安装拆卸', '', 2, 3, 1845643593430704130, 'install_dismantle', '',
        'assets/warehouse/install-dismantle/index', 'InstallDismantle', 0, b'1', b'1', b'1', '1', '2024-10-14 10:06:14',
        '1', '2024-10-18 14:56:02', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845647765936906241, '领用退库', '', 2, 4, 1845643593430704130, 'use_remove', '',
        'assets/warehouse/use-remove/index', 'UseRemove', 0, b'1', b'1', b'1', '1', '2024-10-14 10:08:13', '1',
        '2024-10-18 14:56:30', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1845647999123431426, '报废报丢', '', 2, 5, 1845643593430704130, 'scrap_report', '',
        'assets/warehouse/scrap-report/index', 'ScrapReport', 0, b'1', b'1', b'1', '1', '2024-10-14 10:09:08', '1',
        '2024-10-18 14:56:43', b'0');
INSERT INTO `rcb-system`.`system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`,
                                        `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`,
                                        `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (1847213735105613826, '资产转移', '', 2, 6, 1845643593430704130, 'asset_transfer', '',
        'assets/warehouse/asset-transfer/index', 'AssetTransfer', 0, b'1', b'1', b'1', '1', '2024-10-18 17:50:49', '1',
        '2024-10-21 09:39:58', b'0');
-- 资产管理-仓库管理
