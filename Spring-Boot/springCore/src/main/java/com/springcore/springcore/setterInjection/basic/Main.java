package com.springcore.springcore.setterInjection.basic;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("setterInjection/basic/config.xml");

        Student obj = context.getBean("student", Student.class);

        System.out.println(obj);

        context.close();
    }
}
