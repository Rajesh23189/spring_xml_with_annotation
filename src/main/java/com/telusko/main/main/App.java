package com.telusko.main.main;

import com.telusko.main.services.Password;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {


        ApplicationContext container = new ClassPathXmlApplicationContext("applicationconfig.xml");
        Password p = container.getBean(Password.class);
        p.passWordAlgoUsed();
    }
}
