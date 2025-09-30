package org.exmaple;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("org.exmaple.mapper")
@SpringBootApplication
public class SpringZhdjApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringZhdjApplication.class, args);
    }

}
