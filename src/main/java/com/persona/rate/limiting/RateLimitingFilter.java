package com.persona.rate.limiting;


import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Component;



import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RateLimitingFilter implements Filter {
	
	private  final Map<String, AtomicInteger> requestCount =new ConcurrentHashMap<>();
	private final int MAX_REQUEST= 5;
	private final long TIME_WINDOW =60000;
	private long windowStart =System.currentTimeMillis();
	
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
			throws IOException, ServletException {
			
		String clienteIP = ((HttpServletRequest)request).getRemoteAddr();
			long currentTime =System.currentTimeMillis();
			if(currentTime - windowStart > TIME_WINDOW ) {
				windowStart=currentTime;
				requestCount.clear();
			}
			requestCount.putIfAbsent(clienteIP,new AtomicInteger(0));
			int currentCount = requestCount.get(clienteIP).incrementAndGet();
			if(currentCount > MAX_REQUEST) {
				((HttpServletResponse)response).setStatus(429);
				response
				.getWriter()
				.write("X DEMASIADAS SALISITUDES INTENTA DENUEVOEN UN MINUTO");
				return ;
				
			}
			chain.doFilter(request, response);
		}
		
		
		
	}
