package com.springcore.springcore.fieldInjection.Annotation.Setter;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("fieldInjection/Annotation/Setter/config.xml");

        FIASPerson obj = context.getBean("FIASPerson", FIASPerson.class);

        System.out.println(obj);

        context.close();
    }
}
