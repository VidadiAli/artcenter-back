package com.example.school.entity.course;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "course")
@Getter
@Setter
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Ad bos ola bilmez!")
    @Column(nullable = false)
    private String name;
    @NotBlank(message = "Paragraf bos ola bilmez!")
    @Column(nullable = false)
    private String paragraf;
    @Min(1)
    private double duration;
    private boolean odenish;
    @Min(1)
    private int qiymet;
}
