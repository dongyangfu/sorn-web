package com.lvdouwanzi;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages={"com.lvdouwanzi.dao.mapper"})
public class SornWebApplication {

	public static void main(String[] args) {
		SpringApplication.run(SornWebApplication.class, args);
	}

}

