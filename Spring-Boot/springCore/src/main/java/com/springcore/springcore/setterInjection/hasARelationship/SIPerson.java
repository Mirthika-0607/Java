package com.springcore.springcore.setterInjection.hasARelationship;

public class SIPerson {
    private int id;
    private String name;
    private SIAddress siAddress;

    public SIPerson() {
        System.out.println("SIPerson object created");
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SIAddress getAddress() {
        return siAddress;
    }

    public void setAddress(SIAddress siAddress) {
        this.siAddress = siAddress;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address=" + siAddress +
                '}';
    }
}
