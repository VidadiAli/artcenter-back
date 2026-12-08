package com.example.school.dto.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AllUsers {
    private Long id;
    private String name;
    private String surname;
    private String username;
    private String email;
}
