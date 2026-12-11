package com.springcore.springcore.fieldInjection.XML.byName;


public class FIBNEmployee {
    private FIBNAddress fibnAddress;

    public void setFibnAddress(FIBNAddress fibnAddress) {
        this.fibnAddress = fibnAddress;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "Address=" + fibnAddress +
                '}';
    }
}
