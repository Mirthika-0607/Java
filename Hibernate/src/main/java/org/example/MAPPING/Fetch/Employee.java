package org.example.MAPPING.Fetch;


import javax.persistence.Entity;
import javax.persistence.Id;

@Entity(name = "FetchEmployee")
public class Employee {

    @Id
    private int id;
    private String name;
    private double salary;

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

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

}