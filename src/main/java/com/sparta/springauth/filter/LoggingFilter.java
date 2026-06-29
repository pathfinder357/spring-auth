package com.sparta.springauth.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j(topic = "LoggingFilter")
// @Component
@Order(1) // 인증 및 인가를 실행한는 필터보다 먼저 실행하고 싶게 우선순위를 1(첫) 설정
public class LoggingFilter implements Filter {
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		// 전처리
		HttpServletRequest httpServletRequest = (HttpServletRequest) request;
		String url = httpServletRequest.getRequestURI();
		log.info(url); //@Slf4j(topic = "LoggingFilter")를 쓰는 이유는 로그에 LoggingFilter를 찍히게 하기 위함

		chain.doFilter(request, response); // 다음 Filter 로 이동

		// 후처리
		log.info("비즈니스 로직 완료");
	}
}