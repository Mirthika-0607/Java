package org.example.MAPPING.OneToMany.Example1;

import org.hibernate.annotations.Entity;

import javax.persistence.CascadeType;
import javax.persistence.Id;
import javax.persistence.OneToMany;


import java.util.ArrayList;
import java.util.List;

@Entity
public class Department {
    @Id
    private int id;
    private String name;
    @OneToMany(cascade = CascadeType.ALL)
//    @OneToMany(cascade = CascadeType.PERSIST)
//    @OneToMany(cascade = CascadeType.REMOVE)
    private List<Employee> employee = new ArrayList<>();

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

    public List<Employee> getEmployee() {
        return employee;
    }

    public void setEmployee(List<Employee> employee) {
        this.employee = employee;
    }

}