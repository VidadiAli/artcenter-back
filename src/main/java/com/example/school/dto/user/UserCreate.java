package com.example.school.dto.user;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserCreate {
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
