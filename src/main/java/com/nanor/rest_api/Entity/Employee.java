package com.nanor.rest_api.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String firstname;
    private String role;
    private int age;

    protected Employee() {}

    @Override
    public String toString() {
        return String.format(
                "Employee[id=%d, firstname='%s', role='%s'], age='%d'",
                id, firstname, role, age);
    }

    //Getters
    public Long getId() {
        return id;
    }
    public String getFirstname() {
        return firstname;
    }
    public String getRole() {
        return role;
    }
    public int getAge() {
        return age;
    }

    //Setters
    public void setId(Long id) {
        this.id = id;
    }
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public void setAge(int age) {this.age = age;}


}



