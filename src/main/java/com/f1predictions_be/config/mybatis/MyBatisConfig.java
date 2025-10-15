package com.f1predictions_be.config.mybatis;

import com.f1predictions_be.AppEntry;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan(basePackageClasses = AppEntry.class)
public class MyBatisConfig {}
