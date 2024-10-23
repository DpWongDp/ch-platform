package com.sn.platform.framework.tenant.core.context;

import com.alibaba.ttl.TransmittableThreadLocal;
import com.sn.platform.framework.common.enums.DocumentEnum;

import java.util.List;

/**
 * 多租户上下文 Holder
 *
 * @author 芋道源码
 */
public class TenantContextHolder {

    /**
     * 当前租户编号
     */
    private static final ThreadLocal<Long> TENANT_ID = new TransmittableThreadLocal<>();

    /**
     * 是否忽略租户
     */
    private static final ThreadLocal<Boolean> IGNORE = new TransmittableThreadLocal<>();

    /**
     * 是否是多租户的情况(包含其子租户)
     */
    private static final ThreadLocal<Boolean> MULTIPLE = new TransmittableThreadLocal<>();

    /**
     * 多租户情况下的租户id集合
     */
    private static final ThreadLocal<List<Long>> TENANT_ID_LIST = new TransmittableThreadLocal<>();

    /**
     * 获得租户编号
     *
     * @return 租户编号
     */
    public static Long getTenantId() {
        return TENANT_ID.get();
    }

    /**
     * 获得租户编号。如果不存在，则抛出 NullPointerException 异常
     *
     * @return 租户编号
     */
    public static Long getRequiredTenantId() {
        Long tenantId = getTenantId();
        if (tenantId == null) {
            throw new NullPointerException("TenantContextHolder 不存在租户编号！可参考文档："
                + DocumentEnum.TENANT.getUrl());
        }
        return tenantId;
    }

    /**
     * 获得租户编号集合
     * @return 租户编号集合
     */
    public static List<Long> getTenantIdList(){
        return TENANT_ID_LIST.get();
    }

    public static void setTenantId(Long tenantId) {
        TENANT_ID.set(tenantId);
    }

    public static void setIgnore(Boolean ignore) {
        IGNORE.set(ignore);
    }

    public static void setMultiple(Boolean multiple){
        MULTIPLE.set(multiple);
    }

    public static void setTenantIdList(List<Long> tenantIdList){
        TENANT_ID_LIST.set(tenantIdList);
    }

    /**
     * 当前是否忽略租户
     *
     * @return 是否忽略
     */
    public static boolean isIgnore() {
        return Boolean.TRUE.equals(IGNORE.get());
    }

    /**
     * 当前是否需要多租户
     * @return 是否多租户
     */
    public static boolean isMultiple(){
        return Boolean.TRUE.equals(MULTIPLE.get());
    }

    public static void clear() {
        TENANT_ID.remove();
        IGNORE.remove();
        MULTIPLE.remove();
        TENANT_ID_LIST.remove();
    }

}
