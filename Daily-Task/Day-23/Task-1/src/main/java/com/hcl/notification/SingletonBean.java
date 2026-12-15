package com.hcl.notification;

import org.springframework.stereotype.Component;

@Component
public class SingletonBean {

    public SingletonBean() {
        System.out.println("SingletonBean object created");
    }
}