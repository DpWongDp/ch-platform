package com.sn.platform.framework.common.pojo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * BIM分页结果数据传输对象（DTO）。
 * 用于表示分页信息，包括当前页、每页显示的数据、总记录数等。
 *
 * @param <T> 数据类型
 */
@Data
@Schema(description = "BIM分页结果数据传输对象")
public class BimPageResult<T> {

    /**
     * 当前页数。
     */
    @Schema(description = "当前页数")
    private int pageNum;

    /**
     * 每页大小。
     */
    @Schema(description = "每页大小")
    private int pageSize;

    /**
     * 总记录数。
     */
    @Schema(description = "总记录数")
    private long recordsTotal;

    /**
     * 当前页过滤后的记录数。
     */
    @Schema(description = "当前页过滤后的记录数")
    private long recordsFiltered;

    /**
     * 当前页的数据。
     */
    @Schema(description = "当前页的数据")
    private List<T> data;

}

