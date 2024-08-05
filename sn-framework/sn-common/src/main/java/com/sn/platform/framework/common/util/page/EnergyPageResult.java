package com.sn.platform.framework.common.util.page;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Schema(description = "能源手动分页结果")
@Data
public final class EnergyPageResult<T> implements Serializable {

    @Schema(description = "数据", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<T> list;

    @Schema(description = "总量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long total;

    public EnergyPageResult() {
    }

    public EnergyPageResult(List<T> list, Long total) {
        this.list = list;
        this.total = total;
    }
    // 每页显示多少条记录
    private Long pageSize;

    // 当前第几页数据
    private Long pageNum;

    // 一共多少页
    private Long pages;

    public EnergyPageResult(Long total) {
        this.list = new ArrayList<>();
        this.total = total;
    }

    public static <T> EnergyPageResult<T> empty() {
        return new EnergyPageResult<>(0L);
    }

    public static <T> EnergyPageResult<T> empty(Long total) {
        return new EnergyPageResult<>(total);
    }

    public EnergyPageResult(int pageNum, int pageSize, List<T> sourceList) {
        if (sourceList == null || sourceList.isEmpty())
            return;
        // 总记录条数
        this.total = (long) sourceList.size();
        this.pageSize = (long) pageSize;
        // 获取总页数
        this.pages = this.total / pageSize;
        if (this.total % this.pageSize != 0)
            this.pages = this.pages + 1;

        // 当前第几页数据
        this.pageNum = Math.min(this.pages, pageNum);

        // 起始索引
        Long fromIndex = pageSize * (this.pageNum - 1);

        // 结束索引
        Long toIndex = Math.min(pageSize * this.pageNum, this.total);
        this.list = sourceList.subList(Math.toIntExact(fromIndex), Math.toIntExact(toIndex));
    }

}
