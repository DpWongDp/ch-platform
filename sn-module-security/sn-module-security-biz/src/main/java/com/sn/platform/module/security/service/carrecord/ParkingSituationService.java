package com.sn.platform.module.security.service.carrecord;


import java.util.List;
import java.util.Map;

public interface ParkingSituationService  {
    List<Map<String, Object>> getCarTypeTrafficByDateType(String dateType);
    List<Map<String, Object>> getCarTrafficByDateType(String dateType);
	List<Map<String, Object>> countCar();
}
