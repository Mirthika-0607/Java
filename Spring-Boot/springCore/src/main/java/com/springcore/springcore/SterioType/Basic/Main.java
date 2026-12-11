package com.springcore.springcore.SterioType.Basic;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("SterioType/Basic/config.xml");

        STPerson person = context.getBean(STPerson.class);

        System.out.println(person);

        context.close();
    }
}