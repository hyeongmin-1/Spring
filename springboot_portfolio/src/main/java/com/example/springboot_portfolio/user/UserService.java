package com.example.springboot_portfolio.user;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.springboot_portfolio.DataNotFoundException;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UseUser create(String username, String email, String password){
        UseUser user = new UseUser();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        this.userRepository.save(user);
        return user;
    }
    public UseUser getUser(String username){
        Optional<UseUser> useuser = this.userRepository.findByUsername(username);
        if(useuser.isPresent()){
            return useuser.get();
        }else{
            throw new DataNotFoundException("UseUser NOT FOUND");
        }
    }
}
