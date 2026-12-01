package com.example.school.service.admin;

import com.example.school.dto.admin.CreateAdmin;
import com.example.school.dto.admin.CreateResponse;
import com.example.school.repository.admin.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final AdminRepository adminRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public CreateResponse createAdminInService(CreateAdmin dto){
        String name = dto.getName().trim();
        String surname = dto.getSurname().trim();
        String email = dto.getEmail().trim();
        String password = dto.getPassword().trim();
        if(name.length() == 0){
            throw new RuntimeException("Ad boş ola bilməz");
        }
        if(password.length() < 8){
            throw new RuntimeException("PAro min 8 olmalidsir");
        }
        String hashedPassword = passwordEncoder.encode(password);
        if(!email.contains("@")){
            throw new RuntimeException("Email fomata uyğun deyil");
        }

        int result = adminRepository.createAdmin(
                name,
                surname,
                email,
                hashedPassword
        );
        if(result == 1){
            return new CreateResponse(
                    name,
                    email
            );
        }else{
            throw new RuntimeException("Data problemi");
        }
    }
}
