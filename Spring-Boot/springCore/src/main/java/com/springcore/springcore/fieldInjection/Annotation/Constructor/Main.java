package com.springcore.springcore.fieldInjection.Annotation.Constructor;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("fieldInjection/Annotation/Constructor/config.xml");

        FIACPerson obj = context.getBean("FIACPerson", FIACPerson.class);

        System.out.println(obj);

        context.close();
    }
}
