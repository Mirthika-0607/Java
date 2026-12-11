package com.springcore.springcore.fieldInjection.XML.byType;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("fieldInjection/XML/byType/config.xml");

        FIBTEmployee obj = context.getBean("FIBTEmployee", FIBTEmployee.class);

        System.out.println(obj);

        context.close();
    }
}
