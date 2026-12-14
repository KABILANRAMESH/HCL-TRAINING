package com.hcl;

import com.hcl.config.NotificationConfig;
import com.hcl.scope.PrototypeBean;
import com.hcl.scope.SingletonBean;
import com.hcl.service.NotificationService;
import com.hcl.sender.NotificationSender;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class NotificationRunner implements CommandLineRunner {

    private final NotificationService service;
    private final NotificationSender primarySender;
    private final SingletonBean singleton;
    private final ObjectProvider<PrototypeBean> prototypeProvider;
    private final String applicationName;

    public NotificationRunner(
            NotificationService service,
            NotificationSender primarySender,
            SingletonBean singleton,
            ObjectProvider<PrototypeBean> prototypeProvider,
            NotificationConfig config,
            String applicationName) {

        this.service = service;
        this.primarySender = primarySender;
        this.singleton = singleton;
        this.prototypeProvider = prototypeProvider;
        this.applicationName = applicationName;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n--- " + applicationName + " ---");

        System.out.println("\n--- Qualifier Demo ---");
        service.notifyUser("Welcome to HCL Training!");

        System.out.println("\n--- Primary Demo ---");
        primarySender.sendNotification("This uses the Primary SMS sender");

        System.out.println("\n--- Scope Demo ---");

        SingletonBean s1 = singleton;
        SingletonBean s2 = singleton;

        System.out.println("Singleton 1: " + System.identityHashCode(s1));
        System.out.println("Singleton 2: " + System.identityHashCode(s2));

        PrototypeBean p1 = prototypeProvider.getObject();
        PrototypeBean p2 = prototypeProvider.getObject();

        System.out.println("Prototype 1: " + System.identityHashCode(p1));
        System.out.println("Prototype 2: " + System.identityHashCode(p2));
    }
}