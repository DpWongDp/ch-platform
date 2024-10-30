package com.sn.platform.framework.tenant.core.db;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.baomidou.mybatisplus.extension.plugins.inner.BaseMultiTableInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.TenantLineInnerInterceptor;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.framework.tenant.core.service.TenantFrameworkService;
import lombok.*;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.LongValue;
import net.sf.jsqlparser.expression.Parenthesis;
import net.sf.jsqlparser.expression.operators.relational.EqualsTo;
import net.sf.jsqlparser.expression.operators.relational.ExpressionList;
import net.sf.jsqlparser.expression.operators.relational.InExpression;
import net.sf.jsqlparser.schema.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * @author laona
 * @since 2024-10-21
 * @description: 多租户数据权限拦截器
 */
@EqualsAndHashCode(callSuper = true)
@SuppressWarnings({"rawtypes"})
public class MultiTenantLineInnerInterceptor extends TenantLineInnerInterceptor {

    private final TenantLineHandler tenantLineHandler;

    private final TenantFrameworkService tenantFrameworkService;


    public MultiTenantLineInnerInterceptor(TenantLineHandler tenantLineHandler, TenantFrameworkService tenantFrameworkService) {
        this.tenantLineHandler = tenantLineHandler;
        super.setTenantLineHandler(tenantLineHandler);
        this.tenantFrameworkService = tenantFrameworkService;
    }

    /**
     * 构建租户条件表达式
     * 优先级:
     * 1、如果设置了忽略逻辑，直接返回，不做拼接
     * 2、如果设置了多租户
     *   2.1 租户list为空，走原有拼接单一租户逻辑
     *   2.2 租户list不为空，用in拼接租户list
     * 3、未忽略且不是多租户情况，走原有拼接单一租户逻辑
     * @param table        表对象
     * @param where        当前where条件
     * @param whereSegment 所属Mapper对象全路径（在原租户拦截器功能中，这个参数并不需要参与相关判断）
     * @return 租户条件表达式
     * @see BaseMultiTableInnerInterceptor#buildTableExpression(Table, Expression, String)
     */
    @Override
    public Expression buildTableExpression(final Table table, final Expression where, final String whereSegment) {
        if (tenantLineHandler.ignoreTable(table.getName())) {
            return null;
        }
        if (!tenantLineHandler.ignoreTable(table.getName()) && TenantContextHolder.isMultiple()){
            //多租户情况(包含子租户)
            List<Long> idList = TenantContextHolder.getTenantIdList();
            if (CollUtil.isEmpty(idList)) {
                return new EqualsTo(getAliasColumn(table),tenantLineHandler.getTenantId());
            }
            // 创建 IN 表达式
            InExpression inExpression = new InExpression();
            inExpression.setLeftExpression(getAliasColumn(table));
            ExpressionList<Expression> expressions = new ExpressionList<>();
            for (Long tenantId : idList) {
                expressions.addExpression(new LongValue(tenantId));
            }
            Parenthesis parenthesis = new Parenthesis(expressions);
            inExpression.setRightExpression(parenthesis);
            // 直接返回租户条件表达式即可，调用端会做and拼接
            return inExpression;
        }
        return new EqualsTo(getAliasColumn(table),tenantLineHandler.getTenantId());
    }

}