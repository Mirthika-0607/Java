package com.springcore.springcore.constructorInjection.hasARelationship;

public class CIAddress {
    private int id;
    private String city;
    private String state;

    public CIAddress(){

    }
    public CIAddress(int id, String city, String state) {
        super();
        this.id = id;
        this.city = city;
        this.state = state;
    }


    @Override
    public String toString() {
        return "Address{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}
