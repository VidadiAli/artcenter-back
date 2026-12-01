package com.example.school.entity.admin;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "admin")
@Getter
@Setter
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ad boş qala bilməz")
    private String name;

    @NotBlank(message = "Soyad boş qala bilməz")
    private String surname;

    @NotBlank(message = "Parol boş qala bilməz")
    @Size(min = 8, max = 64)
    @Column(nullable = false)
    private String password;

    @NotBlank(message = "Gmail boş ola bilməz")
    @Column(nullable = false, unique = true)
    private String email;
}