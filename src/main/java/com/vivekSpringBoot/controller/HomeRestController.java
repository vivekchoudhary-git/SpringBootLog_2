package com.vivekSpringBoot.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vivekSpringBoot.service.CalculateService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/cal-log")
@Slf4j
public class HomeRestController {

	@Autowired
	private CalculateService calculateService;
	
	@GetMapping("/div")
	public ResponseEntity<Object> doDivision(@RequestParam(name = "n1") int n1,@RequestParam(name = "n2") int n2) {
		
		log.info("HomeRestController doDivision method is called");
		
		int sum=0;
		try {
			sum = calculateService.division(n1, n2);	
		} catch (Exception e) {
//		    log.error("this error occured  "+e);
			log.error("this error occured {}",e.getMessage());           // another way to write without concatenation
			e.printStackTrace();
		}
		
		return new ResponseEntity<Object>(sum,HttpStatus.OK);
	}
	
}


//  =========================  NOTES ==============================


// private static final Logger logger = LoggerFactory.getLogger(HomeRestController.class);

// instead of writing above we can simply use this lombok annotation @Slf4j 

// to call methods we will have to use "log" which is default


