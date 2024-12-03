package com.sn.platform.module.cockpit.controller.admin.bim.utils;

import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.echarts.*;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.EchartsComeGoVO;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

public class EchartsUtils {
	private static SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	public static Echarts createMonth(List<Map<String,Object>> list){
		try{
			String[] month = new String[]{"01","02","03","04","05","06","07","08","09","10","11","12"};
			Echarts echarts = new Echarts();
			XAxis xAxis = new XAxis();
			xAxis.setType("category");
			xAxis.setData(Arrays.asList(month));
			Double[] data = new Double[12];
			for(int i = 0 ; i < 12 ; i++){
				data[i] = 0.0;
			}
			for(int i = 0 ; i < list.size() ; i++){
				Map<String,Object> row = list.get(i);
				Double total = Double.valueOf(String.valueOf(row.get("total")));
				Integer num = Integer.valueOf(String.valueOf(row.get("data")));
				BigDecimal bignum = new BigDecimal(total);
				bignum = bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
				total = bignum.doubleValue();
				data[num-1] = total;
			}
			List<Series> series = Lists.newArrayList();
			Series serie = new Series();
			serie.setType("bar");
			serie.setData(Arrays.asList(data));
			series.add(serie);
			YAxis yAxis = new YAxis();
			yAxis.setType("value");
			echarts.setyAxis(yAxis);
			echarts.setxAxis(xAxis);
			echarts.setSeries(series);
			return echarts;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
	
	public static Echarts createDay(Map<String,Object> param,List<Map<String,Object>> list){
		try{
			Calendar instand = Calendar.getInstance();
			if (param.containsKey("startTime")){
				instand.setTime(sf.parse(String.valueOf(param.get("startTime"))));
			}else{
				instand.setTime(new Date());
			}
			int maxDay = instand.getMaximum(Calendar.DAY_OF_MONTH);
			String[] month = new String[maxDay];
			for(int i = 1; i <= maxDay ; i++){
				if(i < 10){
					month[i-1] = "0"+i;
				}else{
					month[i-1] = i+"";
				}
			}
			Echarts echarts = new Echarts();
			XAxis xAxis = new XAxis();
			xAxis.setType("category");
			xAxis.setData(Arrays.asList(month));
			Double[] data = new Double[maxDay];
			for(int i = 0 ; i < maxDay ; i++){
				data[i] = 0.0;
			}
			for(int i = 0 ; i < list.size() ; i++){
				Map<String,Object> row = list.get(i);
				Double total = Double.valueOf(String.valueOf(row.get("total")));
				Integer num = Integer.valueOf(String.valueOf(row.get("data")));
				data[num-1] = total;
			}
			List<Series> series = Lists.newArrayList();
			Series serie = new Series();
			serie.setType("bar");
			serie.setData(Arrays.asList(data));
			series.add(serie);
			YAxis yAxis = new YAxis();
			yAxis.setType("value");
			echarts.setyAxis(yAxis);
			echarts.setxAxis(xAxis);
			echarts.setSeries(series);
			return echarts;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
	
	public static Echarts createHour(List<Map<String,Object>> list){
		try{
			String[] month = new String[]{"00","01","02","03","04","05","06","07","08","09","10","11",
					"12","13","14","15","16","17","18","19","20","21","22","23"};
			Echarts echarts = new Echarts();
			XAxis xAxis = new XAxis();
			xAxis.setType("category");
			xAxis.setData(Arrays.asList(month));
			Double[] data = new Double[24];
			for(int i = 0 ; i < 24 ; i++){
				data[i] = 0.0;
			}
			for(int i = 0 ; i < list.size() ; i++){
				Map<String,Object> row = list.get(i);
				Double total = Double.valueOf(String.valueOf(row.get("total")));
				Integer num = Integer.valueOf(String.valueOf(row.get("data")));
				BigDecimal bignum = new BigDecimal(total);
				bignum = bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
				data[num] = bignum.doubleValue();
			}
			List<Series> series = Lists.newArrayList();
			Series serie = new Series();
			serie.setType("bar");
			serie.setData(Arrays.asList(data));
			series.add(serie);
			YAxis yAxis = new YAxis();
			yAxis.setType("value");
			echarts.setyAxis(yAxis);
			echarts.setxAxis(xAxis);
			echarts.setSeries(series);
			return echarts;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}

	public static Echarts createDynamicHour(List<Map<String,Object>> list){
		try{
			Calendar now = Calendar.getInstance();
			int hour = now.get(Calendar.HOUR_OF_DAY);
			String[] hourPrototype = new String[]{"00","01","02","03","04","05","06","07","08","09","10","11",
					"12","13","14","15","16","17","18","19","20","21","22","23"};
			String[] hourResult = Arrays.copyOfRange(hourPrototype, 0, hour+1);
			Echarts echarts = new Echarts();
			XAxis xAxis = new XAxis();
			xAxis.setType("category");
			xAxis.setData(Arrays.asList(hourResult));
			Double[] data = new Double[24];
			for(int i = 0 ; i < 24 ; i++){
				data[i] = 0.0;
			}
			for(int i = 0 ; i < list.size() ; i++){
				Map<String,Object> row = list.get(i);
				Double total = Double.valueOf(String.valueOf(row.get("total")));
				Integer num = Integer.valueOf(String.valueOf(row.get("data")));
				BigDecimal bignum = new BigDecimal(total);
				bignum = bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
				data[num] = bignum.doubleValue();
			}
			List<Series> series = Lists.newArrayList();
			Series serie = new Series();
			serie.setType("bar");
			serie.setData(Arrays.asList(data));
			series.add(serie);
			YAxis yAxis = new YAxis();
			yAxis.setType("value");
			echarts.setyAxis(yAxis);
			echarts.setxAxis(xAxis);
			echarts.setSeries(series);
			return echarts;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}

	public static EchartsComeGoVO createHourComeGo(List<Map<String,Object>> list){
		try{
			String[] month = new String[]{"00","01","02","03","04","05","06","07","08","09","10","11",
					"12","13","14","15","16","17","18","19","20","21","22","23"};
			EchartsComeGoVO echarts = new EchartsComeGoVO();
			XAxis xAxis = new XAxis();
			xAxis.setType("category");
			xAxis.setData(Arrays.asList(month));
			Double[] data = new Double[24];
			Double doubleEcharts = 0.0;
			for(int i = 0 ; i < 24 ; i++){
				data[i] = 0.0;
			}
			for(int i = 0 ; i < list.size() ; i++){
				Map<String,Object> row = list.get(i);
				Double total = Double.valueOf(String.valueOf(row.get("total")));
				Integer num = Integer.valueOf(String.valueOf(row.get("data")));
				BigDecimal bignum = new BigDecimal(total);
				bignum = bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
				data[num] = bignum.doubleValue();
				doubleEcharts += total;
			}
			echarts.setTotal(doubleEcharts);
			List<Series> series = Lists.newArrayList();
			Series serie = new Series();
			serie.setType("bar");
			serie.setData(Arrays.asList(data));
			series.add(serie);
			YAxis yAxis = new YAxis();
			yAxis.setType("value");
			echarts.setYAxis(yAxis);
			echarts.setxAxis(xAxis);
			echarts.setSeries(series);
			return echarts;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}

	public static Object createHxDay(Map<String,Object> param,List<Map<String, Object>> list) {
		try{
			int max = 31;
			String[] months = new String[max];
			for(int i = 1; i <= max ; i++){
				if(i < 10){
					months[i-1] = "0"+i;
				}else{
					months[i-1] = i+"";
				}
			}
			String last = String.valueOf(param.get("last"));
			String current = String.valueOf(param.get("current"));
			Echarts echarts = new Echarts();
			Legend legend = new Legend();
			List<String> legendDataList = Lists.newArrayList();
			legendDataList.add(last);
			legendDataList.add(current);
			legend.setData(legendDataList);
			XAxis xAxis = new XAxis();
			xAxis.setType("category");
			xAxis.setData(Arrays.asList(months));
			Double[] lastData = new Double[max];
			Double[] currentData = new Double[max];
			for(int i = 0 ; i < max ; i++){
				lastData[i] = 0.0;
				currentData[i] = 0.0;
			}
			for(int i = 0 ; i < list.size() ; i++){
				Map<String,Object> row = list.get(i);
				Double value = Double.valueOf(String.valueOf(row.get("value")));
				Integer month = Integer.valueOf(String.valueOf(row.get("month")));
				Integer day = Integer.valueOf(String.valueOf(row.get("day")));
				BigDecimal bignum = new BigDecimal(value);
				bignum = bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
				value = bignum.doubleValue();
				if(String.valueOf(month).equals(last)){
					lastData[day-1] = value;
				}else{
					currentData[day-1] = value;
				}
				
			}
			List<Series> series = Lists.newArrayList();
			Series lastSerie = new Series();
			lastSerie.setName(last);
			lastSerie.setType("bar");
			lastSerie.setData(Arrays.asList(lastData));
			Series currentSerie = new Series();
			currentSerie.setName(current);
			currentSerie.setType("bar");
			currentSerie.setData(Arrays.asList(currentData));
			series.add(lastSerie);
			series.add(currentSerie);
			YAxis yAxis = new YAxis();
			yAxis.setType("value");
			echarts.setyAxis(yAxis);
			echarts.setxAxis(xAxis);
			echarts.setSeries(series);
			echarts.setLegend(legend);
			return echarts;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
	
	public static Object createHxMonth(Map<String,Object> param,List<Map<String, Object>> list) {
		try{
			int max = 12;
			String[] months = new String[max];
			for(int i = 1; i <= max ; i++){
				if(i < 10){
					months[i-1] = "0"+i;
				}else{
					months[i-1] = i+"";
				}
			}
			String last = String.valueOf(param.get("last"));
			String current = String.valueOf(param.get("current"));
			Echarts echarts = new Echarts();
			Legend legend = new Legend();
			List<String> legendDataList = Lists.newArrayList();
			legendDataList.add(last);
			legendDataList.add(current);
			legend.setData(legendDataList);
			XAxis xAxis = new XAxis();
			xAxis.setType("category");
			xAxis.setData(Arrays.asList(months));
			Double[] lastData = new Double[max];
			Double[] currentData = new Double[max];
			for(int i = 0 ; i < max ; i++){
				lastData[i] = 0.0;
				currentData[i] = 0.0;
			}
			for(int i = 0 ; i < list.size() ; i++){
				Map<String,Object> row = list.get(i);
				Double value = Double.valueOf(String.valueOf(row.get("value")));
				Integer month = Integer.valueOf(String.valueOf(row.get("month")));
				Integer year = Integer.valueOf(String.valueOf(row.get("year")));
				BigDecimal bignum = new BigDecimal(value);
				bignum = bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
				value = bignum.doubleValue();
				if(String.valueOf(year).equals(last)){
					lastData[month-1] = value;
				}else{
					currentData[month-1] = value;
				}
				
			}
			List<Series> series = Lists.newArrayList();
			Series lastSerie = new Series();
			lastSerie.setName(last);
			lastSerie.setType("bar");
			lastSerie.setData(Arrays.asList(lastData));
			Series currentSerie = new Series();
			currentSerie.setName(current);
			currentSerie.setType("bar");
			currentSerie.setData(Arrays.asList(currentData));
			series.add(lastSerie);
			series.add(currentSerie);
			YAxis yAxis = new YAxis();
			yAxis.setType("value");
			echarts.setyAxis(yAxis);
			echarts.setxAxis(xAxis);
			echarts.setSeries(series);
			echarts.setLegend(legend);
			return echarts;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}

	public static Object createHBHour(Map<String, Object> param, List<Map<String, Object>> list) {
		try{
			int max = 24;
			String[] months = new String[max];
			for(int i = 0; i < max ; i++){
				if(i < 10){
					months[i] = "0"+i;
				}else{
					months[i] = i+"";
				}
			}
			String last = String.valueOf(param.get("last"));
			String current = String.valueOf(param.get("current"));
			Echarts echarts = new Echarts();
			Legend legend = new Legend();
			List<String> legendDataList = Lists.newArrayList();
			legendDataList.add(last);
			legendDataList.add(current);
			legend.setData(legendDataList);
			XAxis xAxis = new XAxis();
			xAxis.setType("category");
			xAxis.setData(Arrays.asList(months));
			Double[] lastData = new Double[max];
			Double[] currentData = new Double[max];
			for(int i = 0 ; i < max ; i++){
				lastData[i] = 0.0;
				currentData[i] = 0.0;
			}
			for(int i = 0 ; i < list.size() ; i++){
				Map<String,Object> row = list.get(i);
				Double value = Double.valueOf(String.valueOf(row.get("value")));
				Integer day = Integer.valueOf(String.valueOf(row.get("day")));
				Integer hour = Integer.valueOf(String.valueOf(row.get("hour")));
				BigDecimal bignum = new BigDecimal(value);
				bignum = bignum.setScale(2, BigDecimal.ROUND_HALF_UP);
				value = bignum.doubleValue();
				if(String.valueOf(day).equals(last)){
					lastData[hour] = value;
				}else{
					currentData[hour] = value;
				}
				
			}
			List<Series> series = Lists.newArrayList();
			Series lastSerie = new Series();
			lastSerie.setName(last);
			lastSerie.setType("bar");
			lastSerie.setData(Arrays.asList(lastData));
			Series currentSerie = new Series();
			currentSerie.setName(current);
			currentSerie.setType("bar");
			currentSerie.setData(Arrays.asList(currentData));
			series.add(lastSerie);
			series.add(currentSerie);
			YAxis yAxis = new YAxis();
			yAxis.setType("value");
			echarts.setyAxis(yAxis);
			echarts.setxAxis(xAxis);
			echarts.setSeries(series);
			echarts.setLegend(legend);
			return echarts;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
}
