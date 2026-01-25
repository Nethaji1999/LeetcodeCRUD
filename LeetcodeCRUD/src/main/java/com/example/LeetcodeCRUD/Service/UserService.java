package com.example.LeetcodeCRUD.Service;


import com.example.LeetcodeCRUD.dto.UserRequestDTO;
import com.example.LeetcodeCRUD.entity.UserDB;
import com.example.LeetcodeCRUD.repository.UserDBRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

@Autowired
    private final UserDBRepository userDBRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserDBRepository userDBRepository,PasswordEncoder passwordEncoder){
        this.userDBRepository = userDBRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserDB createUser(UserRequestDTO userDTO){
        // check for duplicate username
        if(userDBRepository.findByUsername(userDTO.getUsername())!=null){
            throw new RuntimeException("User Already Exist");
        }
        UserDB userDB = new UserDB();
        userDB.setUsername(userDTO.getUsername());
        userDB.setEmail(userDTO.getEmail());
        userDB.setRole(userDTO.getRole());
        //Password Encoder
        userDB.setPassword(passwordEncoder.encode(userDTO.getPassword()));

        return userDBRepository.save(userDB);
    }

}
