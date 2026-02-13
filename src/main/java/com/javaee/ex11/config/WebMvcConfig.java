package com.javaee.ex11.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// 实现WebMvcConfigurer接口，自定义Spring MVC配置（资源映射、拦截器、视图解析等）
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    // 重写WebMvcConfigurer的addResourceHandlers方法，自定义静态资源访问路径映射规则
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // 配置/images/**路径映射：前端访问http://域名/images/xxx.png时，
        // 实际读取项目resources/static/images/目录下的xxx.png文件。下面各项类似。
        registry.addResourceHandler("/images/**").addResourceLocations("classpath:/static/images/");

        registry.addResourceHandler("/css/**").addResourceLocations("classpath:/static/css/");
        registry.addResourceHandler("/js/**").addResourceLocations("classpath:/static/js/");
        registry.addResourceHandler("/fonts/**").addResourceLocations("classpath:/static/fonts/");
        registry.addResourceHandler("/includes/**").addResourceLocations("classpath:/templates/includes/");
    }
}

