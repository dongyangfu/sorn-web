package com.lvdouwanzi.mybatisplus.config;

import com.baomidou.mybatisplus.core.MybatisConfiguration;

public class CdfConfiguration extends MybatisConfiguration {

    @Override
    public <T> void addMapper(Class<T> type) {
        System.out.println("执行到子类的方法");
        super.addMapper(type);
    }
}
