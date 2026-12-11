package org.example.MAPPING.Fetch;

import javax.persistence.*;


import java.util.ArrayList;
import java.util.List;

@Entity(name = "FetchDepartment")
public class Department {
    @Id
    private int id;
    private String name;
//    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
//    Default is Lazy change to eager -> fetch all the relative data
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