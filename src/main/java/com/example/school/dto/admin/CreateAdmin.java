package com.example.school.dto.admin;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateAdmin {
    @NotBlank(message = "Ad boş qala bilməz")
    private String name;
    @NotBlank(message = "Soyad boş qala bilməz")
    private String surname;

    @NotBlank(message = "Parol boş qala bilməz")
    @Size(min = 8, max=64)
    @Column(nullable = false)
    private String password;

    @NotBlank(message = "Gmail boş ola bilməz")
    private String email;
}
