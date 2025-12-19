package com.example.onetomany.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    public Employee() {}

    // ✅ ADD THIS
    public void setName(String name) {
        this.name = name;
    }

    // ✅ ADD THIS
    public void setDepartment(Department department) {
        this.department = department;
    }
}
