package com.zhwy.zhongchuang;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com.zhwy"})
public class ZhongChuangAppliaction {
    public static void main(String[] args) {
        try {
            SpringApplication.run(ZhongChuangAppliaction.class, args);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
