package org.example.CRUD2;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Fruit {
    @Id
    private int id;
    private String taste;
    private String name;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTaste() {
        return taste;
    }
    public void setTaste(String taste) {
        this.taste = taste;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

}