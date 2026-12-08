package com.example.school.entity.user;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Ad bos qala bilmez!")
    private String name;
    @NotBlank(message = "Soyad bos qala bilmez!")
    private String surname;
    @NotBlank(message = "Istifadeci adi bos qala bilmez!")
    @Column(unique = true)
    private String username;
    @NotBlank(message = "Sifre bos qala bilmez!")
    @Size(min = 8)
    private String password;
    @NotBlank(message = "Email bos qala bilmez!")
    @Column(unique = true)
    private String email;
}
