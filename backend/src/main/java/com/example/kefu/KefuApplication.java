package com.example.kefu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//组合注解，包含@SpringBootConfiguration:标记配置类
//@EnableAutoConfiguration:自动装配(根据依赖自动装配数据源、Web 等)
//@ComponentScan:默认扫描启动类所在包及子包的所有 @Component、@Service、@Controller 等
public class KefuApplication {

    public static void main(String[] args) {
        SpringApplication.run(KefuApplication.class, args);
    }

}
