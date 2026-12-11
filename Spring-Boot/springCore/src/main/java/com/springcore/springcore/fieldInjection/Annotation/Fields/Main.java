package com.springcore.springcore.fieldInjection.Annotation.Fields;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("fieldInjection/Annotation/Fields/config.xml");

        FAFPerson obj = context.getBean("FAFPerson", FAFPerson.class);

        System.out.println(obj);

    }
}
