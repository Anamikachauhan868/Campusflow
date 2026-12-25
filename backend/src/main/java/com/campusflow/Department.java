package com.campusflow;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
@Entity
public class Department {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    public String name;
    public Department() {}
    public Department(String name) { this.name = name; }
}
