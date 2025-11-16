package com.example.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;

// 配置类注解
@Configuration
// 启用Web安全
@EnableWebSecurity
// 启用方法级权限控制（支持prePost注解）
@EnableGlobalMethodSecurity(prePostEnabled = true)
// 注意：继承WebSecurityConfigurerAdapter
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    // 白名单（无需认证的接口）
    private static final String[] URL_WHITELIST = {
            "/login",
            "/logout",
            "/captcha",
            "/favicon.ico",
            "/test",
            "/**/*.js", // 所有JS文件
            "/**/*.css", // 所有CSS文件
            "/**/*.png" // 所有图片（比如验证码、图标）
    };


    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                // 开启跨域 + 禁用CSRF
                .cors().and().csrf().disable()
                // 禁用Session（JWT无状态）
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                // 配置权限规则
                .authorizeRequests()
                // 白名单接口允许所有访问
                .antMatchers(URL_WHITELIST).permitAll()
                // 其他请求必须认证
                .anyRequest().authenticated()
                .and();

        // 后续可补充：异常处理、自定义过滤器等配置
    }
}