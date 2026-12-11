package com.springcore.springcore.constructorInjection.hasARelationship;

public class CIPerson {
    private int id;
    private String name;
    private CIAddress ciAddress;

    CIPerson(){

    }

    public CIPerson(int id, String name, CIAddress ciAddress) {
        super();
        this.id = id;
        this.name = name;
        this.ciAddress = ciAddress;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address=" + ciAddress +
                '}';
    }
}
