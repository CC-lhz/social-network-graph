package com.example.bigwork3_back.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


// Spring Boot 中的配置类，用于配置跨域资源共享（CORS），允许跨域请求，并配置了一些允许的请求来源、方法、头部等信息
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    // 通过实现 WebMvcConfigurer 接口，可以自定义配置 Spring MVC

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")// 映射所有的请求路径
                .allowedOriginPatterns("*")// 允许的请求来源，* 表示允许所有来源
                .allowedMethods("POST", "GET", "PUT")// 允许的请求方法
                .maxAge(168000)// 预检请求的有效期，单位秒
                .allowedHeaders("*")// 允许的请求头
                .allowCredentials(true);// 是否允许发送 Cookie 等凭证信息
    }
}