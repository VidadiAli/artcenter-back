package com.example.school.repository.course;

import com.example.school.entity.course.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface CourseRepository extends JpaRepository<Course, Long>  {
    @Transactional
    @Modifying
    @Query(value = "INSERT INTO course " +
            "(name, paragraf, duration, odenish, qiymet) " +
            "VALUES (:name, :paragraf, :duration, :odenish, :qiymet)", nativeQuery = true)
    int createCourse (
            @Param("name") String name,
            @Param("paragraf") String paragraf,
            @Param("duration") double duration,
            @Param("odenish") boolean odenish,
            @Param("qiymet") int qiymet
    );
}
