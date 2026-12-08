package com.example.school.repository.user;

import com.example.school.dto.user.AllUsers;
import com.example.school.dto.user.UserLogin;
import com.example.school.entity.user.User;
import org.springframework.boot.env.ConfigTreePropertySource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query(value = "INSERT INTO user (name,surname,username,password,email) " +
            "VALUES (:name,:surname,:username,:password,:email)",nativeQuery = true)
    int createUser(
            @Param("name") String name,
            @Param("surname") String surname,
            @Param("username") String username,
            @Param("password") String password,
            @Param("email") String email
    );

    @Query (value = "SELECT id, name,surname,username,email FROM user", nativeQuery = true)
    List<AllUsers> getUsers();

    @Query (value = "SELECT id, username, password FROM user", nativeQuery = true)
    List<UserLogin> getLogin();

}
