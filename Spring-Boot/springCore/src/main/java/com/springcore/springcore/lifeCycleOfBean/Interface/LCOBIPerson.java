package com.springcore.springcore.lifeCycleOfBean.Interface;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class LCOBIPerson implements InitializingBean, DisposableBean {

    private int id;
    private String name;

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

    @Override
    public void destroy() throws Exception {
        System.out.println("Destroy method is invoked by LCOBIPerson");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Init method is invoked by LCOBIPerson");
    }

    @Override
    public String toString() {
        return "LCOBIPerson{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
