package com.digitalbooks.digitalbooks.configuration;

import com.digitalbooks.digitalbooks.aspect.LoggerAspect;
import com.digitalbooks.digitalbooks.service.BookBorrowingService;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Import;

@Configuration
@EnableAspectJAutoProxy
@Import({ LoggerAspect.class, BookBorrowingService.class})
public class AspectConfig {

}
