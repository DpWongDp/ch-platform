package com.sn.platform.module.security.api.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.dromara.easyes.core.biz.SAPageInfo;

@Schema(description = "分页结果")
@Data
public final class ESScrollPageResult<T> extends SAPageInfo {

    @Schema(description = "滚动id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String scrollId;

}
