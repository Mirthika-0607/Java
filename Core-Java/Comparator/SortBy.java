package com.Comparator;

import java.util.Comparator;

class SortByMobileBrand implements Comparator<Mobile> {

    @Override
    public int compare(Mobile m1, Mobile m2) {
        return m1.brand.compareTo(m2.brand);
    }
}

class SortByiP implements Comparator<Mobile> {

    @Override
    public int compare(Mobile m1, Mobile m2) {
        return m1.iP.compareTo(m2.iP);
    }
}

class SortByRomAsc implements Comparator<Mobile> {

    @Override
    public int compare(Mobile m1, Mobile m2) {
        return Integer.compare(m1.rom, m2.rom);
    }
}

class SortByRomDsc implements Comparator<Mobile> {

    @Override
    public int compare(Mobile m1, Mobile m2) {
        return Integer.compare(m2.rom, m1.rom);
    }
}

class SortByRamAsc implements Comparator<Mobile> {

    @Override
    public int compare(Mobile m1, Mobile m2) {
        return Integer.compare(m1.ram, m2.ram);
    }
}

class SortByRamDsc implements Comparator<Mobile> {

    @Override
    public int compare(Mobile m1, Mobile m2) {
        return Integer.compare(m2.ram, m1.ram);
    }
}

class SortByPriceAsc implements Comparator<Mobile> {

    @Override
    public int compare(Mobile m1, Mobile m2) {
        return Double.compare(m1.price, m2.price);
    }
}

class SortByPriceDsc implements Comparator<Mobile> {

    @Override
    public int compare(Mobile m1, Mobile m2) {
        return Double.compare(m2.price, m1.price);
    }
}