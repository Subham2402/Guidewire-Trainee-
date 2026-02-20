package com.employee;

import java.io.Serializable;

public class emp implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    String name;
    double salary; // numeric salary

    public emp(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}