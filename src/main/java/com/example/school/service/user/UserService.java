package com.example.school.service.user;

import com.example.school.dto.user.*;
import com.example.school.repository.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public UserResponse createUser(UserCreate data){
        String name = data.getName().trim();
        String surname = data.getSurname().trim();
        String username = data.getUsername().trim();
        String password = data.getPassword().trim();
        String email = data.getEmail().trim();
        if (!email.contains("@")){
            throw new RuntimeException("Email formata uygun deyil");
        }
        if (password.length()<8){
            throw new RuntimeException("Parol min 8 olmalidir");
        }
        String hashedPassword = encoder.encode(password);
        int result =  userRepository.createUser(
                name,
                surname,
                username,
                hashedPassword,
                email
        );
        String message = "Uğurla yaradıldi";
        if (result== 1){
            return new UserResponse(
                    name,
                    message
            );
        }else{
            throw new RuntimeException("Xeta oldu");
        }
    }

    public List<AllUsers> getAllUsers(){
        List<AllUsers> users=userRepository.getUsers();
        return new ArrayList<>(users);
    }

    public MessageUser loginUser(UserLoginInfo data){
        String username=data.getUsername().trim();
        String password =data.getPassword().trim();

        if(username.length()==0){
            throw new RuntimeException("Username bos ola bilmez");
        }
        if(password.length()<8){
            throw new RuntimeException("Parol minimum 8 element olmalidir");
        }
        List<UserLogin> usersArray=userRepository.getLogin();

        List<UserLogin> user = usersArray.stream().filter(e->e.getUsername() == username).toList();

        if(usersArray.toArray().length == 0){
            throw new RuntimeException("Istifadeci tap;lmad;");
        }

        String message = "Ugurlu";
        return  new MessageUser(
                message
        );
    }

}
