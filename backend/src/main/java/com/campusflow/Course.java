package com.campusflow;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
@Entity
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    @NotBlank @Column(unique = true) public String code;
    @NotBlank public String title;
}
