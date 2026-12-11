package com.springcore.springcore.fieldInjection.XML.byName;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("fieldInjection/XML/byName/config.xml");

        FIBNEmployee obj = context.getBean("FIBNEmployee", FIBNEmployee.class);

        System.out.println(obj);

        context.close();
    }
}
