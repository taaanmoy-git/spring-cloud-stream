package com.spring.cloud.stream.consumer.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import com.spring.cloud.stream.consumer.model.Book;

@Component
public class MessageConfig {
	
	Logger logger = LoggerFactory.getLogger(MessageConfig.class);
	
	@StreamListener("input")
	public void consumeMessage(@Payload Book book) {
		
		if(book !=null) {
			logger.info("consumed input:"+book.toString());
		}else {
			logger.info("consumed input: null");
		}
		
	}

}
