package com.example.library_system_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 关闭CSRF（前后端分离场景常用）
                .csrf().disable()
                // 无状态会话（JWT不需要Session）
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                // 接口权限配置
                .authorizeHttpRequests(auth -> auth
                        // 公开接口（无需登录）
                        .requestMatchers("/api/public/**").permitAll()
                        // 借阅接口需登录
                        .requestMatchers("/api/borrow/**").authenticated()
                        // 管理员接口仅管理员角色可访问
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        // 其他接口需登录
                        .anyRequest().authenticated());

        return http.build();
    }

    // 配置BCrypt密码加密器（cost=12）
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }
}