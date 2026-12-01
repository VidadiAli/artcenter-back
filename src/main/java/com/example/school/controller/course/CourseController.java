package com.example.school.controller.course;

import com.example.school.dto.course.CreateCourse;
import com.example.school.dto.course.CreatedResponse;
import com.example.school.service.course.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/course")
public class CourseController {
    private  final CourseService courseService;

    @PostMapping("/create")
    public ResponseEntity<CreatedResponse> createCourse(@Valid @RequestBody CreateCourse element){
        CreatedResponse result = courseService.createCourse(element);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
}