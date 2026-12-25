package com.campusflow;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
@Entity
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    @NotBlank @Column(unique = true) public String rollNo;
    @NotBlank public String name;
    @NotBlank @Email @Column(unique = true) public String email;
    @Valid @OneToOne(cascade = CascadeType.ALL) public Profile profile;
    @NotNull @ManyToOne public Department department;
}
