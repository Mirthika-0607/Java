package com.springcore.springcore.fieldInjection.Annotation.Setter;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class FIASPerson {
    private FIASAddress fiasAddress;

    @Override
    public String toString() {
        return "FIASPerson{" +
                "fiasAddress=" + fiasAddress +
                '}';
    }

    public FIASAddress getFiasAddress() {
        return fiasAddress;
    }

    @Autowired
    @Qualifier("FIASAddress2")
    public void setFiasAddress(FIASAddress fiasAddress) {
        this.fiasAddress = fiasAddress;
    }
}
