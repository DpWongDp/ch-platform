package com.sn.platform.framework.common.util.echarts;

import cn.hutool.core.map.MapUtil;
import com.sn.platform.framework.common.pojo.echarts.*;
import org.apache.commons.lang3.StringUtils;

import java.util.*;

public class EchartsUtils2 {
	
	/**
	 * <h2>生成多个折线图，并附带图标属性(design for lowcode)</h2>
	 *
	 * @param legendData 图例数据
	 * @param seriesType 图表类型
	 * @param XAxisData  x轴数据
	 * @param yAxisData  y轴数据
	 * @param datas      元数据
	 * @return {@link Echarts} 图表数据
	 */
	public static Object generateMultipleLines(List<String> legendData,
											   String seriesType,
											   List<String> XAxisData,
											   List<String> yAxisData,
											   List<Map<String, Object>>... datas) {
		List<Series> seriesList = new ArrayList<>();
		Arrays.stream(datas).forEachOrdered(listMaps -> {
			List<Double> lineOne = new ArrayList<>();
			listMaps.forEach(map -> {
				String name = map.get("name").toString(), value = map.get("value").toString();
				if (StringUtils.isEmpty(name)) {
					throw new NullPointerException("name 是空");
				} else {
					XAxisData.add(name);
				}
				if (StringUtils.isEmpty(value)) {
					throw new NullPointerException("value 是空");
				} else {
					lineOne.add(Double.valueOf(value));
				}
			});
			seriesList.add(Series.builder().data(lineOne).build());
		});
		
		// 图表类型
		seriesList.forEach(s -> s.setType(seriesType));
		
		MultipleEcharts multipleEcharts = new MultipleEcharts();
		multipleEcharts.setSeries(seriesList);
		
		Grid grid = new Grid();
		grid.setTop("10%");
		grid.setBottom("5%");
		grid.setLeft("8%");
		grid.setRight("5%");
		grid.setContainLabel(true);
		multipleEcharts.setGrid(grid);
		
		Tooltip tooltip = new Tooltip();
		tooltip.setFormatter("{a}:<br/>{b}: {c}");
		tooltip.setTrigger("item");
		multipleEcharts.setTooltip(tooltip);
		
		List<XAxis> xAxisList = new ArrayList<>();
		XAxis xAxis = new XAxis();
		xAxis.setData(XAxisData);
		xAxis.setType("category");
		xAxis.setBoundaryGap(false);
		AxisLabel axisLabel = new AxisLabel();
		axisLabel.setInterval(0);
		axisLabel.setRotate(40);
		axisLabel.setTextStyle(MapUtil.of("color", "#FFFDEF"));
		xAxis.setAxisLabel(axisLabel);
		xAxisList.add(xAxis);
		multipleEcharts.setXAxis(xAxisList);
		
		List<YAxis> yAxisList = new ArrayList<>();
		YAxis yAxis = new YAxis();
		yAxis.setNameTextStyle(MapUtil.of("color", "#fff"));
		yAxis.setName("(单位:KW.H)");
		yAxis.setData(yAxisData);
		yAxis.setType("value");
		yAxis.setAxisLabel(MapUtil.of("textStyle", MapUtil.of("color", "#FFFDEF")));
		yAxis.setBoundaryGap(false);
		yAxisList.add(yAxis);
		multipleEcharts.setYAxis(yAxisList);
		
		
		Legend legend = new Legend();
		legend.setTop("center");
		legend.setRight("0px");
		legend.setTextStyle(MapUtil.of("color", "#fffdef"));
		legend.setData(legendData);
		legend.setOrient("vertical");
		multipleEcharts.setLegend(legend);
		
		return multipleEcharts;
	}
	
	/**
	 * 基础折线图
	 * https://echarts.apache.org/examples/zh/editor.html?c=line-simple
	 */
//    public static Echarts BaseLine(List<List> seriesDataList, List<String> xAxisData) {
//        return BaseALLSeriesType(seriesDataList, xAxisData, "line", "category", "value");
//    }
	public static Echarts ALLSeriesType(List<String> legendData, String seriesType, List<Map<String, Object>>... datas) {
		List<String> YAxisData = new ArrayList<>();
		List<String> XAxisData = new ArrayList<>();
		switch (seriesType) {
			case "line": {
				List<Series> seriesList = new ArrayList<>();
				Arrays.stream(datas).forEachOrdered(listMaps -> {
					List<Double> lineOne = new ArrayList<>();
					listMaps.forEach(map -> {
						String name = map.get("name").toString(), value = map.get("value").toString();
						if (StringUtils.isEmpty(name)) {
							throw new NullPointerException("name 是空");
						} else {
							XAxisData.add(name);
						}
						if (StringUtils.isEmpty(value)) {
							throw new NullPointerException("value 是空");
						} else {
							lineOne.add(Double.valueOf(value));
						}
					});
					seriesList.add(Series.builder().data(lineOne).build());
				});
				return EchartsBuild(
						XAxisData,
						null,
						legendData,
						seriesType,
						"category",
						"value",
						seriesList.toArray(new Series[0]));
			}
			case "pie": {
				Series seriesOne = new Series();
				List<Map<String, Object>> pieSeriesData = new ArrayList<>(datas[0]);
				seriesOne.setData(pieSeriesData);
				return EchartsBuild(
						null,
						null,
						legendData,
						seriesType,
						null,
						null,
						seriesOne);
			}
			case "bar": {
				Series seriesOne = new Series();
				List<Double> barOne = new ArrayList<>();
				Optional<List<Map<String, Object>>> optionalMapList = Arrays.stream(datas).findFirst();
				optionalMapList.ifPresent(maps -> maps.forEach(map -> {
					String name = map.get("name").toString(), value = map.get("value").toString();
					if (StringUtils.isEmpty(name)) {
						throw new NullPointerException("name 是空");
					} else {
						XAxisData.add(name);
					}
					if (StringUtils.isEmpty(value)) {
						throw new NullPointerException("value 是空");
					} else {
						barOne.add(Double.valueOf(value));
					}
				}));
				seriesOne.setData(barOne);
				return EchartsBuild(
						XAxisData,
						null,
						legendData,
						seriesType,
						null,
						null,
						seriesOne);
			}
			case "bar-Y": {
				Series seriesOne = new Series();
				List<Double> barOne = new ArrayList<>();
				Optional<List<Map<String, Object>>> optionalMapList = Arrays.stream(datas).findFirst();
				optionalMapList.ifPresent(maps -> maps.forEach(map -> {
					String name = map.get("name").toString(), value = map.get("value").toString();
					if (StringUtils.isEmpty(name)) {
						throw new NullPointerException("name 是空");
					} else {
						YAxisData.add(name);
					}
					if (StringUtils.isEmpty(value)) {
						throw new NullPointerException("value 是空");
					} else {
						barOne.add(Double.valueOf(value));
					}
				}));
				seriesOne.setData(barOne);
				return EchartsBuild(
						null,
						YAxisData,
						legendData,
						seriesType,
						null,
						null,
						seriesOne);
			}
		}
		throw new RuntimeException("build seriesType: " + seriesType + " ERROR !!!");
	}
	
	/**
	 *
	 */
	public static Echarts EchartsBuild(List<String> xAxisData, List<String> yAxisData, List<String> legendData, String seriesType, String xAxisType, String yAxisType, Series... seriesList) {
		
		Arrays.stream(seriesList).forEach(series -> series.setType(seriesType));
		
		return Echarts.builder()
					   .xAxis(XAxis.builder()
									  .type(xAxisType)
									  .data(xAxisData).build())
					   .yAxis(YAxis.builder()
									  .type(yAxisType)
									  .data(yAxisData).build())
					   .legend(Legend.builder().
									   data(legendData).build())
					   .series(Arrays.asList(seriesList)).build();
	}
}
