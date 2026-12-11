package com.springcore.springcore.fieldInjection.Annotation.Constructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class FIACPerson {

    private FIACAddress fiacAddress;

    @Autowired
    public FIACPerson(@Qualifier("FIACAddress2") FIACAddress fiacAddress) {
        this.fiacAddress = fiacAddress;
    }

    @Override
    public String toString() {
        return "FIACPerson{" +
                "fiacAddress=" + fiacAddress +
                '}';
    }
}
