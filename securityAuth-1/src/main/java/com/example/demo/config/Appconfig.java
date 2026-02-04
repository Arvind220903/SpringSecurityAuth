package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.filter.AppFilter;
import com.example.demo.service.StudentService;

@Configuration
@EnableWebSecurity
public class Appconfig {
	@Autowired
	private StudentService student;
	@Autowired
	private AppFilter filter;
	@Bean
	public BCryptPasswordEncoder bd() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	public AuthenticationProvider authprovider() {
		DaoAuthenticationProvider authpro=new DaoAuthenticationProvider(student);
		authpro.setPasswordEncoder(bd());
		return authpro;
	}
	@Bean
	public AuthenticationManager authman(AuthenticationConfiguration config)throws Exception{
		return config.getAuthenticationManager();
	}
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf().disable()
                .authorizeHttpRequests()
                .requestMatchers("/login","/register").permitAll()
                .and()
                .authorizeHttpRequests().requestMatchers("/**")
                .authenticated()
                .and()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .authenticationProvider(authprovider())
                .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class).build();

    }
}
