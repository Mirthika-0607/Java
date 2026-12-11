package com.springcore.springcore.fieldInjection.XML.constructor;


public class FICEmployee {
    private FICAddress ficAddress;

    FICEmployee(FICAddress ficAddress){
        this.ficAddress = ficAddress;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "Address=" + ficAddress +
                '}';
    }
}
