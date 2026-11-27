package org.example.quizzy.service;

import org.example.quizzy.model.User;
import org.example.quizzy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;



    public User addUser(User user){
        User newUser = userRepository.findByEmail(user.getEmail());
        if(newUser == null){
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            return userRepository.save(user);
        }

        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return null;
    }

//    public User updatePassword(String newPassword, String oldPassword){
//        if(passwordEncoder.matches(oldPassword,newPassword)){
//
//        }
//        return null;
//    }
}
