package com.Comparator;

public class Mobile {

    String brand;
    String iP;
    int rom;
    int ram;
    double price;

    public Mobile(String brand, String iP, int rom, int ram, double price) {
        this.brand = brand;
        this.iP = iP;
        this.rom = rom;
        this.ram = ram;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Mobile [brand=" + brand +
                ", iP=" + iP +
                ", rom=" + rom +
                ", ram=" + ram +
                ", price=" + price + "]";
    }
}