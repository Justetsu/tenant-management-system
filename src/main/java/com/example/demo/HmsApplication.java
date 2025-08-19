package com.example.demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.demo.mapper")   // ← 扫描 mapper 及其所有子包：buken/karinushi/...
public class HmsApplication {
  public static void main(String[] args) {
    SpringApplication.run(HmsApplication.class, args);
  }
}
