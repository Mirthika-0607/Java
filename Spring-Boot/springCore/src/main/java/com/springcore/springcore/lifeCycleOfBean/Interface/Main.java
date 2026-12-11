package com.springcore.springcore.lifeCycleOfBean.Interface;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("lifeCycleOfBean/Interface/config.xml");

        LCOBIPerson obj = context.getBean("LCOBIPerson", LCOBIPerson.class);

        System.out.println(obj);

        context.close();
    }
}
