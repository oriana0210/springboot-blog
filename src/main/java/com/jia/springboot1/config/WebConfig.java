package com.jia.springboot1.config;

import com.jia.springboot1.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    //上传文件保存目录，来自 application.properties 的 app.upload.path
    @Value("${app.upload.path}")
    private String uploadPath;

    //注册登录拦截器：未登录时拦截除登录页、登录接口、静态资源和图片之外的全部请求
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns("/user/toLogin", "/user/login", "/static/**", "/pic/**");
    }

    //配置虚拟路径：/pic/** 映射到上传目录，目录来自配置项，不再写死本机路径
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/pic/**")
                .addResourceLocations("file:" + normalizeDir(uploadPath));
        WebMvcConfigurer.super.addResourceHandlers(registry);
    }

    private String normalizeDir(String path) {
        return path.endsWith("/") ? path : path + "/";
    }
}
