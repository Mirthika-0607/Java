package com.springcore.springcore.setterInjection.hasARelationship;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("setterInjection/hasARelationship/config.xml");

        SIPerson obj = context.getBean("SIPerson", SIPerson.class);

        System.out.println(obj);

        context.close();
    }
}
