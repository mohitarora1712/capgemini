package com.lpu;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@ComponentScan(basePackages = {"com.mvc3"})
@Configuration
public class MyConfig {}
