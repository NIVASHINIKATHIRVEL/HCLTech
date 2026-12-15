package com.hcl.notification;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class ScopeDemo {

    private final ApplicationContext context;

    public ScopeDemo(ApplicationContext context) {
        this.context = context;
    }

    public void demonstrateScopes() {

        System.out.println("\n--- SINGLETON SCOPE ---");

        SingletonBean singleton1 =
                context.getBean(SingletonBean.class);

        SingletonBean singleton2 =
                context.getBean(SingletonBean.class);

        System.out.println("Singleton 1: "
                + System.identityHashCode(singleton1));

        System.out.println("Singleton 2: "
                + System.identityHashCode(singleton2));

        System.out.println("Same object: "
                + (singleton1 == singleton2));


        System.out.println("\n--- PROTOTYPE SCOPE ---");

        PrototypeBean prototype1 =
                context.getBean(PrototypeBean.class);

        PrototypeBean prototype2 =
                context.getBean(PrototypeBean.class);

        System.out.println("Prototype 1: "
                + System.identityHashCode(prototype1));

        System.out.println("Prototype 2: "
                + System.identityHashCode(prototype2));

        System.out.println("Same object: "
                + (prototype1 == prototype2));
    }
}