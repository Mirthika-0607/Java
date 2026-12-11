package com.springcore.springcore;

import com.springcore.springcore.SterioType.Basic.STPerson;
import com.springcore.springcore.constructorInjection.basic.Teacher;
import com.springcore.springcore.fieldInjection.Annotation.Constructor.FIACPerson;
import com.springcore.springcore.fieldInjection.Annotation.Fields.FAFPerson;
import com.springcore.springcore.fieldInjection.Annotation.Setter.FIASPerson;
import com.springcore.springcore.fieldInjection.XML.byName.FIBNEmployee;
import com.springcore.springcore.fieldInjection.XML.byType.FIBTEmployee;
import com.springcore.springcore.fieldInjection.XML.constructor.FICEmployee;
import com.springcore.springcore.lifeCycleOfBean.Interface.LCOBIPerson;
import com.springcore.springcore.lifeCycleOfBean.XML.LCOBXMLCricketer;
import com.springcore.springcore.setterInjection.basic.Student;
import com.springcore.springcore.setterInjection.hasARelationship.SIPerson;
import com.springcore.springcore.constructorInjection.hasARelationship.CIPerson;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringCoreApplication {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        Student student = (Student) context.getBean("student");
        System.out.println(student.toString());

        SIPerson person = (SIPerson) context.getBean("SIPerson");
        System.out.println(person.toString());

        CIPerson ciPerson = (CIPerson) context.getBean("CIPerson");
        System.out.println(ciPerson);

        Teacher teacher = (Teacher) context.getBean("teacher");
        System.out.println(teacher);

        LCOBIPerson lcobiPerson = (LCOBIPerson) context.getBean("LCOBIPerson");
        context.registerShutdownHook();

        LCOBXMLCricketer lcobxmlCricketer = (LCOBXMLCricketer) context.getBean("LCOBXMLCricketer");
        context.registerShutdownHook();

        FICEmployee fiEmployee = (FICEmployee) context.getBean("FIEmployee");
        System.out.println(fiEmployee);

        FIBNEmployee fibnEmployee = (FIBNEmployee) context.getBean("FIBNEmployee");
        System.out.println(fibnEmployee);

        FIBTEmployee fibtEmployee = (FIBTEmployee) context.getBean("FIBTEmployee");
        System.out.println(fibtEmployee);

        FIACPerson fiacPerson = context.getBean("FIACPerson", FIACPerson.class);
        System.out.println(fiacPerson);

        FIASPerson fiasPerson= context.getBean("FIASPerson", FIASPerson.class);
        System.out.println(fiasPerson);

        FAFPerson fafPerson= context.getBean("FAFPerson", FAFPerson.class);
        System.out.println(fafPerson);

        STPerson stPerson = context.getBean("stPers",STPerson.class);
        System.out.println(stPerson);

    }
}
