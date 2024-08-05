package com.sn.platform.module.event.controller.admin.centerorder.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author ZHH
 * @description 统计事件趋势
 * @date 2023/11/13 15:46
 */
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class CenterOrderTrendVO implements Serializable {
	private static final long serialVersionUID = 5882683164352259911L;

	/**
	 * 去年/月/周新增
	 */
	private List<Map<String, Object>> nowList;
	/**
	 * 今年/月/周新增
	 */
	private List<Map<String, Object>> passList;
}
