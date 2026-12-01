package com.example.school.repository.admin;

import com.example.school.entity.admin.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    @Transactional
    @Modifying
    @Query(value = "INSERT INTO admin (" +
            "name, surname, email, password)" +
            " VALUES(:name, :surname, :email, :password)", nativeQuery = true)
    int createAdmin(
            @Param("name") String name,
            @Param("surname") String surname,
            @Param("email") String email,
            @Param("password") String password
    );
}
