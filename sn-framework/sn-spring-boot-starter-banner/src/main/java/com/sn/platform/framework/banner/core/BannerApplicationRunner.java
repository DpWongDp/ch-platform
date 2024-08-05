package com.sn.platform.framework.banner.core;

import cn.hutool.core.thread.ThreadUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;

import java.util.concurrent.TimeUnit;

/**
 * 项目启动成功后，提供文档相关的地址
 *
 * @author ""
 */
@Slf4j
public class BannerApplicationRunner implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) {
        ThreadUtil.execute(() -> {
            ThreadUtil.sleep(1, TimeUnit.SECONDS); // 延迟 1 秒，保证输出到结尾
            log.info("\n////////////////////////////////////////////////////////////////////\n" +
                    "//                          _ooOoo_                               //\n" +
                    "//                         o8888888o                              //\n" +
                    "//                         88\" . \"88                              //\n" +
                    "//                         (| ^_^ |)                              //\n" +
                    "//                         O\\  =  /O                              //\n" +
                    "//                      ____/`---'\\____                           //\n" +
                    "//                    .'  \\\\|     |//  `.                         //\n" +
                    "//                   /  \\\\|||  :  |||//  \\                        //\n" +
                    "//                  /  _||||| -:- |||||-  \\                       //\n" +
                    "//                  |   | \\\\\\  -  /// |   |                       //\n" +
                    "//                  | \\_|  ''\\---/''  |   |                       //\n" +
                    "//                  \\  .-\\__  `-`  ___/-. /                       //\n" +
                    "//                ___`. .'  /--.--\\  `. . ___                     //\n" +
                    "//              .\"\" '<  `.___\\_<|>_/___.'  >'\"\".                  //\n" +
                    "//            | | :  `- \\`.;`\\ _ /`;.`/ - ` : | |                 //\n" +
                    "//            \\  \\ `-.   \\_ __\\ /__ _/   .-` /  /                 //\n" +
                    "//      ========`-.____`-.___\\_____/___.-`____.-'========         //\n" +
                    "//                           `=---='                              //\n" +
                    "//      ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^        //\n" +
                    "//             佛祖保佑          永无故障         永不修改            //\n" +
                    "////////////////////////////////////////////////////////////////////");
            log.info("\n----------------------------------------------------------\n\t" +
                            "项目启动成功！\n" +
                            "----------------------------------------------------------");
        });
    }

}
