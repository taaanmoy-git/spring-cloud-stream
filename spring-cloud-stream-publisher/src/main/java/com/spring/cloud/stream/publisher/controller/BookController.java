package com.spring.cloud.stream.publisher.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.spring.cloud.stream.publisher.model.Book;

@RestController
@RequestMapping("/api")
public class BookController {
	
	Logger logger = LoggerFactory.getLogger(BookController.class);
	
	@Autowired
    private MessageChannel output;
	
	@RequestMapping(value="/ok",method = RequestMethod.GET)
	public String test() {
		return "ok";
	}

    @PostMapping("/publish")
    public Object publishEvent(@RequestBody Book book) {
    	logger.info("Inside BookController /publisher: book data:"+ book.toString());
    	
    	if(book.getId()==0 || book.getName().isEmpty()) {
    		return "null Data";
    	}
    	
        output.send(MessageBuilder.withPayload(book).build());
        return book;
    }

}
