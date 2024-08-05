/**
 * maintenance 模块下是maintenance业务，支撑上层的应急业务。
 *
 * 1. Controller URL：以 /maintenance/ 开头，避免和其它 Module 冲突
 * 2. DataObject 表名：以 maintenance_ 开头，方便在数据库中区分
 */
package com.sn.platform.module.maintenance;