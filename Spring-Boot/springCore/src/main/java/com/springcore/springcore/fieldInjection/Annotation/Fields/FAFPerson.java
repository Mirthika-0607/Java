package com.springcore.springcore.fieldInjection.Annotation.Fields;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class FAFPerson {
    @Autowired
    @Qualifier("FAFAddress1")
    private FAFAddress fafAddress;

    public FAFAddress getFafAddress() {
        return fafAddress;
    }

    public void setFafAddress(FAFAddress fafAddress) {
        this.fafAddress = fafAddress;
    }

    @Override
    public String toString() {
        return "FAFPersion{" +
                "fafAddress=" + fafAddress +
                '}';
    }
}
