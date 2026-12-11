package com.springcore.springcore.lifeCycleOfBean.XML;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("lifeCycleOfBean/XML/config.xml");

        LCOBXMLCricketer obj = context.getBean("LCOBXMLCricketer", LCOBXMLCricketer.class);

        System.out.println(obj);

        context.close();
    }
}
