package com.springcore.springcore.constructorInjection.hasARelationship;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("constructorInjection/hasARelationship/config.xml");

        CIPerson obj = context.getBean("CIPerson", CIPerson.class);

        System.out.println(obj);

        context.close();
    }
}
