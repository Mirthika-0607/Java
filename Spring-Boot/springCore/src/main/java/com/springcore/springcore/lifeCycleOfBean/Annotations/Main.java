package com.springcore.springcore.lifeCycleOfBean.Annotations;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    ClassPathXmlApplicationContext context =
            new ClassPathXmlApplicationContext(
                    "lifeCycleOfBean/Interface/config.xml");

    LCOBAVehicle obj =
            context.getBean("LCOBAVehicle", LCOBAVehicle.class);


}
