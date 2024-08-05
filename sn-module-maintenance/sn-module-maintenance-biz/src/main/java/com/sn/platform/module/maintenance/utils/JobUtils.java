package com.sn.platform.module.maintenance.utils;

import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.quartz.util.XxlJobUtil;
import com.sn.platform.framework.quartz.vo.XxlJobInfoVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Arrays;
@Slf4j
@Service
public class JobUtils {
    @Value("${xxl.job.admin.addresses}")
    private String jobUrl;
    @Value("admin")
    private String userName;
    @Value("123456")
    private String passWord;
    @Value("${spring.application.name}")
    private String applicationName;

    public static String CronRemindHours(String cron, int remind_hours) {
        log.info("输入表达式cron:"+cron+" 提前时间:"+remind_hours+"小时");
        StringBuffer cronStr = new StringBuffer(),
                cron_hours = new StringBuffer(),
                cron_week = new StringBuffer(),
                cron_month = new StringBuffer();
        final int
                SECOND = 0, MINUTE = 1, HOUR = 2, DAY_OF_MONTH = 3, MONTH = 4, DAY_OF_WEEK = 5, YEAR = 6;
        final String[]
                dayOfHours = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"},
                monthLFDay = {"1", "L"},
                week = {"1", "2", "3", "4", "5", "6", "7"},
                month = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"};

        String[] crons = cron.split(" ");
        String[] cronHour = crons[HOUR].split(",");

        // if QUARTERLY-2 年/季/月度检{
        if (!"?".equals(crons[MONTH]) && !"*".equals(crons[MONTH])) {
            if ("01".equals(crons[DAY_OF_MONTH])||"1".equals(crons[DAY_OF_MONTH])) {
                String[] cronMonth = crons[MONTH].split(",");
                if (cronMonth.length == 12) {
                    crons[MONTH] = "*";
                }
                Arrays.stream(cronMonth).forEach(s -> {
                    int p = Integer.parseInt(s) - 2;
                    if (p < 0) {
                        p += month.length;
                    }
                    cron_month.append(month[p]).append(',');
                });
                crons[MONTH] = cron_month.substring(0, cron_month.length() - 1);
            }
        }

        if ("0".equals(crons[HOUR])) {
            if ("L".equals(crons[DAY_OF_MONTH])) {
                crons[DAY_OF_MONTH] = "L-1";
            } else if ("1".equals(crons[DAY_OF_MONTH]) || "01".equals(crons[DAY_OF_MONTH])) {
                crons[DAY_OF_MONTH] = "L";
            } else if (!"*".equals(crons[DAY_OF_MONTH]) && !"?".equals(crons[DAY_OF_MONTH])) {
                crons[DAY_OF_MONTH] = String.valueOf(Integer.parseInt(crons[DAY_OF_MONTH]) - 1);
            }
        }

        //}else if 周检
        if (!"?".equals(crons[DAY_OF_WEEK]) && !"*".equals(crons[DAY_OF_WEEK])) {
            String[] cronWeek = crons[DAY_OF_WEEK].split(",");
            if (cronWeek.length == 7) {
                crons[DAY_OF_WEEK] = "?";
            }
            Arrays.stream(cronWeek).forEach(s -> {
                int p = Integer.parseInt(s) - 2;
                if (p < 0) {
                    p += week.length;
                }
                cron_week.append(week[p]).append(',');
            });
            crons[DAY_OF_WEEK] = cron_week.substring(0, cron_week.length() - 1);
        }
        //日检
        if (!"?".equals(crons[HOUR]) && !"*".equals(crons[HOUR])) {
            Arrays.stream(cronHour).forEach(s -> {
                int p = Integer.parseInt(s) - remind_hours;
                if (p < 0) {
                    p += dayOfHours.length;
                }
                cron_hours.append(dayOfHours[p]).append(',');
            });
            crons[HOUR] = cron_hours.substring(0, cron_hours.length() - 1);
        }

        Arrays.stream(crons).forEach(s -> cronStr.append(s).append(" "));
        log.debug("最终表达式:"+cronStr);
        return cronStr.toString();
    }
    public  String insertJob(String name,String cronString,String creator,int status) throws Exception{
        XxlJobInfoVo xxlJobInfo=new XxlJobInfoVo();
        xxlJobInfo.setJobCron(cronString);
        //
        JSONObject jsonObject= XxlJobUtil.getJobGroupByName(jobUrl,applicationName);
        if (jsonObject.containsKey("code") && 200 == (Integer) jsonObject.get("code")) {
            xxlJobInfo.setJobGroup(Integer.valueOf(jsonObject.getJSONObject("content").get("id").toString()));
        }
        xxlJobInfo.setJobDesc(name);
        xxlJobInfo.setAuthor(creator);
        xxlJobInfo.setScheduleType("CRON");
        xxlJobInfo.setScheduleConf(cronString);
        xxlJobInfo.setMisfireStrategy("DO_NOTHING");
        xxlJobInfo.setExecutorRouteStrategy("FIRST");
        xxlJobInfo.setExecutorHandler("maintenanceJob");
        xxlJobInfo.setExecutorBlockStrategy("SERIAL_EXECUTION");
        xxlJobInfo.setGlueType("BEAN");
        xxlJobInfo.setTriggerStatus(status);
        JSONObject test = (JSONObject) JSONObject.toJSON(xxlJobInfo);
        try {
            XxlJobUtil.login(jobUrl, userName, passWord);
            JSONObject response = XxlJobUtil.addJob(jobUrl, test);
            if (response.containsKey("code") && 200 == (Integer) response.get("code")) {
                return response.get("content").toString();
            }
        }catch (Exception e){
            e.printStackTrace();

        }
        return null;
    }
}
