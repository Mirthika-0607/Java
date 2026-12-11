package com.springcore.springcore.lifeCycleOfBean.XML;

public class LCOBXMLCricketer {
    private int id;
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void init(){
        System.out.println("Init is invoked by LCOBXMLCricketer");
    }

    public void destroy() { System.out.println("destroy is invoked by LCOBXMLCricketer");
    }

    @Override
    public String toString() {
        return "LCOBXMLCricketer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
