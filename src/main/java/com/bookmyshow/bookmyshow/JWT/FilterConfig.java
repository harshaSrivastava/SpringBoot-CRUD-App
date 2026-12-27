
package com.bookmyshow.bookmyshow.JWT;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig 
{
	@Bean
    public FilterRegistrationBean<JwtFilter> jwtFilter(
            JwtService jwtService) {

        JwtFilter jwtFilter = new JwtFilter(jwtService);

        FilterRegistrationBean<JwtFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(jwtFilter);

        registration.addUrlPatterns("/api/*");


        return registration;
    }
}
