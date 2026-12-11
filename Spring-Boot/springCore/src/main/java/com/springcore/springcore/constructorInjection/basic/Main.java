package com.springcore.springcore.constructorInjection.basic;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("constructorInjection/basic/config.xml");

        Teacher obj = context.getBean("teacher", Teacher.class);

        System.out.println(obj);

        context.close();
    }
}
