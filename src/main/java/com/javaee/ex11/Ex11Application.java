package com.javaee.ex11;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 扫描指定包下所有MyBatis Mapper接口，批量创建代理Bean
//@MapperScan("com.javaee.ex11.mapper")

@SpringBootApplication
public class Ex11Application {

    public static void main(String[] args) {
        SpringApplication.run(Ex11Application.class, args);
    }

}
