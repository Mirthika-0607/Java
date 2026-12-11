
package com.springcore.springcore.fieldInjection.XML.byType;

public class FIBTEmployee {
    private FIBTAddress fibtAddress;

    public FIBTEmployee() {
        System.out.println("FIBTEmployee object created");
    }

    public void setFibtAddress(FIBTAddress fibtAddress) {
        this.fibtAddress = fibtAddress;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "Address=" + fibtAddress +
                '}';
    }
}
