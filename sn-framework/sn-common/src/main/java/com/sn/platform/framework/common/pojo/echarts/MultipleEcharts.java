package com.sn.platform.framework.common.pojo.echarts;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author laona
 * @since 2023/4/20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MultipleEcharts {
	
	/**
	 * 标题组件，包含主标题和副标题。
	 */
	private Title title;
	/**
	 * 工具栏。内置有导出图片，数据视图，动态类型切换，数据区域缩放，重置五个工具。
	 */
	private Tooltip tooltip;
	/**
	 * 直角坐标系 grid 中的 x 轴
	 * 一般情况下单个 grid 组件最多只能放上下两个 x 轴，
	 * 多于两个 x 轴需要通过配置 offset 属性防止同个位置多个 x 轴的重叠。
	 */
	@JsonProperty("xAxis")
	private List<XAxis> xAxis;
	/**
	 * 直角坐标系 grid 中的 y 轴，
	 * 一般情况下单个 grid 组件最多只能放左右两个 y 轴，
	 * 多于两个 y 轴需要通过配置 offset 属性防止同个位置多个 Y 轴的重叠。
	 */
	@JsonProperty("yAxis")
	private List<YAxis> yAxis;
	/**
	 * 图例组件。
	 */
	private Legend legend;
	/**
	 * 直角坐标系内绘图网格，单个 grid 内最多可以放置上下两个 X 轴，左右两个 Y 轴。
	 */
	private Grid grid;
	/**
	 * 系列列表。每个系列通过 type 决定自己的图表类型
	 */
	private List<Series> series;
	/**
	 * 调色盘颜色列表
	 */
	private String color;
	/**
	 * 背景色，默认无背景。
	 */
	private String backgroundColor;
}
