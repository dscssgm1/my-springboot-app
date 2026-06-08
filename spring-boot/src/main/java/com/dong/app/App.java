package com.dong.app;


import com.dong.app.base.filter.LoginInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.session.data.redis.config.annotation.web.http.EnableRedisHttpSession;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
@MapperScan("com.dong.app.base.repository")
@EnableRedisHttpSession
public class App {
    @Autowired
    private LoginInterceptor loginInterceptor;

    @Bean
    WebMvcConfigurer createWebMvcConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addResourceHandlers(ResourceHandlerRegistry registry) {
                registry.addResourceHandler("/static/**").addResourceLocations("classpath:/static/");
            }

            @Override
            public void addInterceptors(InterceptorRegistry registry) {
                // 注册登录拦截器：除了 login/signup 外，/api/** 都需要登录
                registry.addInterceptor(loginInterceptor)
                        .addPathPatterns("/api/**")
                        .excludePathPatterns("/api/login", "/api/signup", "/api/online/count");
            }
        };
    }


    public static void main(String[] args) throws Exception{
        SpringApplication.run(App.class, args);
    }
}
