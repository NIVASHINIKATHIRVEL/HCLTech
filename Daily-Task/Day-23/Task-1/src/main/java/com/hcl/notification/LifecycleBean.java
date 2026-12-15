package com.hcl.notification;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class LifecycleBean implements InitializingBean, DisposableBean {

    public LifecycleBean() {
        System.out.println("1. LifecycleBean: Constructor called");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("2. LifecycleBean: Initialization completed");
    }

    @Override
    public void destroy() {
        System.out.println("3. LifecycleBean: Destroy method called");
    }
}