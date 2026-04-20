package org.example.hn_ks24_cntt4_nguyendoanhtuan.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@ComponentScan(basePackages = "org.example.hn_ks24_cntt4_nguyendoanhtuan")
@EnableWebMvc
public class AppConfig {
}
