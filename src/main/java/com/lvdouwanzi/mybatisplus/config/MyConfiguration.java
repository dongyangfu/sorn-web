//package com.lvdouwanzi.mybatisplus.config;
//
//import com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration;
//import com.baomidou.mybatisplus.autoconfigure.MybatisPlusProperties;
//import com.baomidou.mybatisplus.core.MybatisConfiguration;
//import org.springframework.beans.factory.InitializingBean;
//import org.springframework.boot.autoconfigure.AutoConfigureBefore;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//@AutoConfigureBefore(MybatisPlusAutoConfiguration.class)
//public class MyConfiguration implements InitializingBean {
//
//    private final MybatisPlusProperties properties;
//
//    public MyConfiguration(MybatisPlusProperties properties) {
//        this.properties = properties;
//    }
//
//
//    @Override
//    public void afterPropertiesSet() throws Exception {
//        properties.setConfiguration(new MybatisConfiguration());
//    }
//}
