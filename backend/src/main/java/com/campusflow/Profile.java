package com.campusflow;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
@Entity
public class Profile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    public String phone;
    public String address;
}
