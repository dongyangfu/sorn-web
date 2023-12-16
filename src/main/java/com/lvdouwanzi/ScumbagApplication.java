package com.lvdouwanzi;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages={"com.lvdouwanzi.dao.mapper"})
public class ScumbagApplication {

	public static void main(String[] args) {
		SpringApplication.run(ScumbagApplication.class, args);
	}

}
