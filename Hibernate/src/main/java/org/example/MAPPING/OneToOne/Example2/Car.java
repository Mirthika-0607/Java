package org.example.MAPPING.OneToOne.Example2;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Car {
    @Id
    private int id;
    private String name;
    @OneToOne
    private Engine eid;

    public Engine getEid() {
        return eid;
    }

    public void setEid(Engine eid) {
        this.eid = eid;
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
}
