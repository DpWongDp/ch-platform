package com.sn.platform.module.building.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author laona
 * @since 2025/1/3
 */
@Getter
@Setter
public class DepreciationDetailCreateEvent<T> extends ApplicationEvent implements Serializable {
    @Serial
    private static final long serialVersionUID = 1615223478570607749L;

    public DepreciationDetailCreateEvent(T payload, List<Long> accounts, Boolean async) {
        super(serialVersionUID);
        this.payload = payload;
        this.accounts = accounts;
        this.async = async;
    }

    /**
     * 荷载
     */
    private T payload;
    /**
     * 资产 ID
     */
    private List<Long> accounts;
    /**
     * 是否异步
     */
    private Boolean async;

    public static <T> DepreciationDetailCreateEvent<T> of(T payload, List<Long> accounts, Boolean async) {
        return new DepreciationDetailCreateEvent<>(payload, accounts, async);
    }

    public static <T> DepreciationDetailCreateEvent<T> of(T payload, List<Long> accounts) {
        return of(payload, accounts, false);
    }

    public static <T> DepreciationDetailCreateEvent<T> of(T payload) {
        return of(payload, null, false);
    }

}
