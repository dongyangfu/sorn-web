package com.lvdouwanzi.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GM：程序管理员，用户动态刷新 运行时数据
 */
@RestController
@RequestMapping("/gm")
public class GMController {


    @RequestMapping("/sensitive/refresh")
    public String refreshSensitive(){
        // todo 读库数据 从新刷新缓存
        return "succeed: refresh sensitive jvm cache is ok!";
    }
}
