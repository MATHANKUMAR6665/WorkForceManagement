package com.workforce.workforce_management.employee.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class BeanLifeCycleDemo {
    public BeanLifeCycleDemo() {
        System.out.println("1. Constructor executed");
    }

    @PostConstruct
    public void init() {
        System.out.println("2. PostConstruct executed");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("3. PreDestroy executed");
    }
}
