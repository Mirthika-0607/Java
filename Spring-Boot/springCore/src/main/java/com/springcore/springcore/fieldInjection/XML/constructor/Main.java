package com.springcore.springcore.fieldInjection.XML.constructor;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("fieldInjection/XML/constructor/config.xml");

        FICEmployee obj = context.getBean("FICEmployee", FICEmployee.class);

        System.out.println(obj);

        context.close();
    }
}
