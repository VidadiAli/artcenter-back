package com.example.school.dto.course;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateCourse {
    private String name;
    private  String paragraf;
    private  double duration;
    private  boolean odenish;
    private  int qiymet;
}
