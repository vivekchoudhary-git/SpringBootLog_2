package com.vivekSpringBoot.serviceimpl;

import org.springframework.stereotype.Component;

import com.vivekSpringBoot.service.CalculateService;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class CalculateServiceImpl implements CalculateService {

	@Override
	public int division(int a, int b) {
		
		log.info("division method has started");
		
		if(a==0 && b==0) {
			throw new ArithmeticException("both variables must not be zero");
		}
		
		if(b==0) {
			throw new ArithmeticException("denominator must not be zero");
		}
		
		int result = a/b;
		
		return result;
		
	}

}
