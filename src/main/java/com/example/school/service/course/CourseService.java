package com.example.school.service.course;

import com.example.school.dto.course.CreateCourse;
import com.example.school.dto.course.CreatedResponse;
import com.example.school.repository.course.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public CreatedResponse createCourse(CreateCourse element){
        String name= element.getName().trim();
        String paragraf= element.getParagraf().trim();
        double duration= element.getDuration();
        boolean odenish= element.isOdenish();
        int qiymet= element.getQiymet();

        if(name.length()== 0){
            throw new RuntimeException("Ad bos ola bilmez ayga!");
        }
        if(paragraf.length() == 0){
            throw new RuntimeException("Melumat bos ola bilmez ayga!");
        }
        if(duration<1){
            throw  new RuntimeException("Muddet en azi 1 olmalidir!");
        }
        if(qiymet<1){
            throw  new RuntimeException("Qiymet en azi 1 olmalidir!");
        }
        int result = courseRepository.createCourse(name, paragraf, duration, odenish, qiymet);
        if(result == 1){
            return new CreatedResponse(name);
        }else {
            throw  new RuntimeException("Data alimadi!");
        }
    }
}
